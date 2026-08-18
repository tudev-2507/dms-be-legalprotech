/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.docx4j.Docx4J
 *  org.docx4j.XmlUtils
 *  org.docx4j.convert.out.HTMLSettings
 *  org.docx4j.openpackaging.packages.OpcPackage
 *  org.docx4j.openpackaging.packages.WordprocessingMLPackage
 *  org.docx4j.openpackaging.parts.WordprocessingML.MainDocumentPart
 *  org.docx4j.openpackaging.parts.WordprocessingML.StyleDefinitionsPart
 *  org.docx4j.wml.Document
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.service;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.Locale;
import org.docx4j.Docx4J;
import org.docx4j.XmlUtils;
import org.docx4j.convert.out.HTMLSettings;
import org.docx4j.openpackaging.packages.OpcPackage;
import org.docx4j.openpackaging.packages.WordprocessingMLPackage;
import org.docx4j.openpackaging.parts.WordprocessingML.MainDocumentPart;
import org.docx4j.openpackaging.parts.WordprocessingML.StyleDefinitionsPart;
import org.docx4j.wml.Document;
import org.springframework.stereotype.Service;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

@Service
public class DocxToHtmlConverter {
    private static final String W_NS = "http://schemas.openxmlformats.org/wordprocessingml/2006/main";

    public String convertToHtml(WordprocessingMLPackage wordMLPackage) throws Exception {
        this.ensureStylesPart(wordMLPackage);
        this.removeEmptyStyleReferences(wordMLPackage);
        HTMLSettings htmlSettings = Docx4J.createHTMLSettings();
        htmlSettings.setWmlPackage((OpcPackage)wordMLPackage);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        try {
            Docx4J.toHTML((HTMLSettings)htmlSettings, (OutputStream)os, (int)1);
        }
        catch (Exception xslFailure) {
            os.reset();
            try {
                Docx4J.toHTML((HTMLSettings)htmlSettings, (OutputStream)os, (int)2);
            }
            catch (Exception nonXslFailure) {
                return this.fallbackTextHtml(wordMLPackage);
            }
        }
        return this.addReadableTableSpacing(os.toString("UTF-8"));
    }

    private String addReadableTableSpacing(String html) {
        String css = "<style>table{border-collapse:separate !important;border-spacing:0 !important}td,th{padding-left:18px !important;padding-right:18px !important;vertical-align:top !important}p{margin-top:0;margin-bottom:8px}</style>";
        int headEnd = html.toLowerCase(Locale.ROOT).indexOf("</head>");
        return headEnd >= 0 ? html.substring(0, headEnd) + css + html.substring(headEnd) : html + css;
    }

    private String fallbackTextHtml(WordprocessingMLPackage wordMLPackage) throws Exception {
        org.w3c.dom.Document document = XmlUtils.marshaltoW3CDomDocument((Object)wordMLPackage.getMainDocumentPart().getJaxbElement());
        NodeList bodies = document.getElementsByTagNameNS(W_NS, "body");
        StringBuilder content = new StringBuilder();
        if (bodies.getLength() > 0) {
            this.appendBlocks(bodies.item(0), content);
        }
        return "<!doctype html><html><head><meta charset=\"UTF-8\"><style>*{box-sizing:border-box}body{width:794px;min-height:1123px;margin:0 auto;padding:72px 76px;background:#fff;color:#111;font-family:'Times New Roman',serif;font-size:16px;line-height:1.35}p{margin:0 0 8px;white-space:pre-wrap}table{width:100%;border-collapse:collapse;margin:8px 0}td{vertical-align:top;padding:4px}img{max-width:100%;height:auto}</style></head><body>" + String.valueOf(content) + "</body></html>";
    }

    private void appendBlocks(Node parent, StringBuilder html) {
        block8: for (Node child = parent.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (!(child instanceof Element)) continue;
            Element element = (Element)child;
            switch (element.getLocalName()) {
                case "p": {
                    this.appendParagraph(element, html);
                    continue block8;
                }
                case "tbl": {
                    this.appendTable(element, html);
                    continue block8;
                }
            }
        }
    }

    private void appendParagraph(Element paragraph, StringBuilder html) {
        String value;
        String alignment = "left";
        NodeList alignments = paragraph.getElementsByTagNameNS(W_NS, "jc");
        if (alignments.getLength() > 0 && ("center".equals(value = ((Element)alignments.item(0)).getAttributeNS(W_NS, "val")) || "right".equals(value) || "justify".equals(value))) {
            alignment = value;
        }
        html.append("<p style=\"text-align:").append(alignment).append("\">");
        int initialLength = html.length();
        this.appendInlineChildren(paragraph, html);
        if (html.length() == initialLength) {
            html.append("&nbsp;");
        }
        html.append("</p>");
    }

    private void appendInlineChildren(Node parent, StringBuilder html) {
        block10: for (Node child = parent.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (!(child instanceof Element)) continue;
            Element element = (Element)child;
            switch (element.getLocalName()) {
                case "r": {
                    this.appendRun(element, html);
                    continue block10;
                }
                case "hyperlink": 
                case "smartTag": 
                case "sdt": {
                    this.appendInlineChildren(element, html);
                    continue block10;
                }
            }
        }
    }

    private void appendRun(Element run, StringBuilder html) {
        StringBuilder style = new StringBuilder();
        NodeList properties = run.getElementsByTagNameNS(W_NS, "rPr");
        if (properties.getLength() > 0) {
            NodeList sizes;
            String value;
            NodeList underlines;
            Element rPr = (Element)properties.item(0);
            if (this.hasEnabledProperty(rPr, "b")) {
                style.append("font-weight:700;");
            }
            if (this.hasEnabledProperty(rPr, "i")) {
                style.append("font-style:italic;");
            }
            if (this.hasEnabledProperty(rPr, "strike")) {
                style.append("text-decoration:line-through;");
            }
            if ((underlines = rPr.getElementsByTagNameNS(W_NS, "u")).getLength() > 0 && !"none".equals(value = ((Element)underlines.item(0)).getAttributeNS(W_NS, "val"))) {
                style.append("text-decoration:underline;");
            }
            if ((sizes = rPr.getElementsByTagNameNS(W_NS, "sz")).getLength() > 0) {
                String value2 = ((Element)sizes.item(0)).getAttributeNS(W_NS, "val");
                try {
                    style.append("font-size:").append(Double.parseDouble(value2) / 2.0).append("pt;");
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
        html.append("<span");
        if (!style.isEmpty()) {
            html.append(" style=\"").append((CharSequence)style).append("\"");
        }
        html.append(">");
        block14: for (Node child = run.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (!(child instanceof Element)) continue;
            Element element = (Element)child;
            switch (element.getLocalName()) {
                case "t": 
                case "instrText": {
                    html.append(this.escapeHtml(element.getTextContent()));
                    continue block14;
                }
                case "tab": {
                    html.append("&emsp;");
                    continue block14;
                }
                case "br": 
                case "cr": {
                    html.append("<br>");
                    continue block14;
                }
            }
        }
        html.append("</span>");
    }

    private void appendTable(Element table, StringBuilder html) {
        html.append("<table>");
        for (Node row = table.getFirstChild(); row != null; row = row.getNextSibling()) {
            Element rowElement;
            if (!(row instanceof Element) || !"tr".equals((rowElement = (Element)row).getLocalName())) continue;
            html.append("<tr>");
            for (Node cell = row.getFirstChild(); cell != null; cell = cell.getNextSibling()) {
                Element cellElement;
                if (!(cell instanceof Element) || !"tc".equals((cellElement = (Element)cell).getLocalName())) continue;
                html.append("<td>");
                this.appendBlocks(cellElement, html);
                html.append("</td>");
            }
            html.append("</tr>");
        }
        html.append("</table>");
    }

    private boolean hasEnabledProperty(Element parent, String name) {
        NodeList nodes = parent.getElementsByTagNameNS(W_NS, name);
        if (nodes.getLength() == 0) {
            return false;
        }
        String value = ((Element)nodes.item(0)).getAttributeNS(W_NS, "val");
        return !"false".equals(value) && !"0".equals(value) && !"off".equals(value);
    }

    private String escapeHtml(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    private void removeEmptyStyleReferences(WordprocessingMLPackage wordMLPackage) throws Exception {
        String[] styleElements;
        org.w3c.dom.Document document = XmlUtils.marshaltoW3CDomDocument((Object)wordMLPackage.getMainDocumentPart().getJaxbElement());
        for (String localName : styleElements = new String[]{"pStyle", "rStyle", "tblStyle"}) {
            NodeList nodes = document.getElementsByTagNameNS(W_NS, localName);
            for (int i = nodes.getLength() - 1; i >= 0; --i) {
                Node parent;
                Element element = (Element)nodes.item(i);
                String value = element.getAttributeNS(W_NS, "val");
                if (value != null && !value.isBlank() || (parent = element.getParentNode()) == null) continue;
                parent.removeChild(element);
            }
        }
        Object cleaned = XmlUtils.unmarshalString((String)XmlUtils.w3CDomNodeToString((Node)document));
        wordMLPackage.getMainDocumentPart().setJaxbElement((Object)((Document)cleaned));
    }

    private void ensureStylesPart(WordprocessingMLPackage wordMLPackage) throws Exception {
        if (wordMLPackage == null || wordMLPackage.getMainDocumentPart() == null) {
            throw new IllegalArgumentException("DOCX khong co main document part hop le");
        }
        MainDocumentPart mainDocumentPart = wordMLPackage.getMainDocumentPart();
        StyleDefinitionsPart stylesPart = mainDocumentPart.getStyleDefinitionsPart(true);
        if (stylesPart == null) {
            throw new IllegalArgumentException("Khong the tao styles part mac dinh cho DOCX");
        }
        if (stylesPart.getJaxbElement() == null) {
            stylesPart.unmarshalDefaultStyles();
        }
        if (stylesPart.getJaxbElement() == null) {
            throw new IllegalArgumentException("DOCX co styles part rong va khong the khoi tao mac dinh");
        }
    }
}

