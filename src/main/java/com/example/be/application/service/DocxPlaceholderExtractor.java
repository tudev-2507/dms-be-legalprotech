/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.docx4j.TextUtils
 *  org.docx4j.XmlUtils
 *  org.docx4j.model.datastorage.migration.VariablePrepare
 *  org.docx4j.openpackaging.packages.WordprocessingMLPackage
 *  org.docx4j.wml.Document
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.service;

import com.example.be.application.dto.TemplateFieldDto;
import com.example.be.application.dto.TemplateMarkerDto;
import com.example.be.domain.entity.FieldType;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import org.docx4j.TextUtils;
import org.docx4j.XmlUtils;
import org.docx4j.model.datastorage.migration.VariablePrepare;
import org.docx4j.openpackaging.packages.WordprocessingMLPackage;
import org.docx4j.wml.Document;
import org.springframework.stereotype.Service;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

@Service
public class DocxPlaceholderExtractor {
    private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{\\{\\s*([^}]+)\\s*\\}\\}");
    private static final Pattern VALID_KEY_PATTERN = Pattern.compile("^[a-z_][a-z0-9_]*$");
    private static final String W_NS = "http://schemas.openxmlformats.org/wordprocessingml/2006/main";

    public ExtractedData extract(InputStream docxInputStream) throws Exception {
        WordprocessingMLPackage wordMLPackage = WordprocessingMLPackage.load((InputStream)docxInputStream);
        VariablePrepare.prepare((WordprocessingMLPackage)wordMLPackage);
        StringWriter writer = new StringWriter();
        TextUtils.extractText((Object)wordMLPackage.getMainDocumentPart().getJaxbElement(), (Writer)writer);
        String text = writer.toString();
        ArrayList<String> warnings = new ArrayList<String>();
        LinkedHashSet<String> uniqueKeys = new LinkedHashSet<String>();
        Matcher matcher = PLACEHOLDER_PATTERN.matcher(text);
        while (matcher.find()) {
            String key = matcher.group(1).replaceAll("\\s+", "");
            if (!VALID_KEY_PATTERN.matcher(key).matches()) {
                throw new IllegalArgumentException("Bi\u1ebfn kh\u00f4ng h\u1ee3p l\u1ec7: " + key + ". Vui l\u00f2ng tu\u00e2n th\u1ee7 quy \u01b0\u1edbc \u0111\u1eb7t t\u00ean (ch\u1ec9 d\u00f9ng ch\u1eef th\u01b0\u1eddng a-z, s\u1ed1, v\u00e0 d\u1ea5u g\u1ea1ch d\u01b0\u1edbi).");
            }
            if (!this.hasRecommendedPrefix(key)) {
                warnings.add("Bi\u1ebfn '" + key + "' kh\u00f4ng s\u1eed d\u1ee5ng prefix khuy\u1ebfn ngh\u1ecb (party_a_, contract_, ...)");
            }
            uniqueKeys.add(key);
        }
        ArrayList<TemplateFieldDto> fields = new ArrayList<TemplateFieldDto>();
        int order = 1;
        for (String key : uniqueKeys) {
            TemplateFieldDto field = TemplateFieldDto.builder().fieldKey(key).label(this.humanize(key)).fieldType(this.guessFieldType(key)).required(true).displayOrder(order++).build();
            fields.add(field);
        }
        return new ExtractedData(wordMLPackage, fields, warnings);
    }

    public void normalizeStrikethroughVariables(WordprocessingMLPackage wordMLPackage) throws Exception {
        if (wordMLPackage == null || wordMLPackage.getMainDocumentPart() == null) {
            return;
        }
        String xml = XmlUtils.marshaltoString((Object)wordMLPackage.getMainDocumentPart().getJaxbElement(), (boolean)true, (boolean)false);
        org.w3c.dom.Document document = DocxPlaceholderExtractor.secureDocumentBuilderFactory().newDocumentBuilder().parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
        NodeList runs = document.getElementsByTagNameNS(W_NS, "r");
        for (int i = 0; i < runs.getLength(); ++i) {
            NodeList textNodes;
            Element strike;
            Element run = (Element)runs.item(i);
            Element runProperties = DocxPlaceholderExtractor.directChild(run, "rPr");
            Element element = strike = runProperties == null ? null : DocxPlaceholderExtractor.directChild(runProperties, "strike");
            if (strike == null || !DocxPlaceholderExtractor.isEnabled(strike) || (textNodes = run.getElementsByTagNameNS(W_NS, "t")).getLength() == 0) continue;
            StringBuilder raw = new StringBuilder();
            for (int j = 0; j < textNodes.getLength(); ++j) {
                raw.append(textNodes.item(j).getTextContent());
            }
            String key = raw.toString().replaceAll("\\s+", "");
            if (!VALID_KEY_PATTERN.matcher(key).matches()) {
                throw new IllegalArgumentException("Bi\u1ebfn g\u1ea1ch ngang kh\u00f4ng h\u1ee3p l\u1ec7: " + String.valueOf(raw) + ". H\u00e3y d\u00f9ng t\u00ean snake_case nh\u01b0 party_a_name.");
            }
            Element firstText = (Element)textNodes.item(0);
            firstText.setTextContent("{{" + key + "}}");
            for (int j = textNodes.getLength() - 1; j > 0; --j) {
                Node textNode = textNodes.item(j);
                textNode.getParentNode().removeChild(textNode);
            }
            runProperties.removeChild(strike);
        }
        Object normalized = XmlUtils.unmarshalString((String)XmlUtils.w3CDomNodeToString((Node)document));
        wordMLPackage.getMainDocumentPart().setJaxbElement((Object)((Document)normalized));
    }

    private static Element directChild(Element parent, String localName) {
        NodeList children = parent.getChildNodes();
        for (int i = 0; i < children.getLength(); ++i) {
            Element element;
            Node child = children.item(i);
            if (!(child instanceof Element) || !W_NS.equals((element = (Element)child).getNamespaceURI()) || !localName.equals(element.getLocalName())) continue;
            return element;
        }
        return null;
    }

    private static boolean isEnabled(Element strike) {
        String value = strike.getAttributeNS(W_NS, "val");
        return value == null || value.isBlank() || !"false".equalsIgnoreCase(value) && !"0".equals(value) && !"off".equalsIgnoreCase(value);
    }

    public byte[] applyMarkedVariables(byte[] sourceDocx, List<TemplateMarkerDto> markers) throws Exception {
        if (markers == null || markers.isEmpty()) {
            return sourceDocx;
        }
        try (ByteArrayInputStream input = new ByteArrayInputStream(sourceDocx);){
            byte[] byArray;
            try (ByteArrayOutputStream output = new ByteArrayOutputStream();){
                WordprocessingMLPackage pkg = WordprocessingMLPackage.load((InputStream)input);
                org.w3c.dom.Document document = XmlUtils.marshaltoW3CDomDocument((Object)pkg.getMainDocumentPart().getJaxbElement());
                for (TemplateMarkerDto marker : markers) {
                    if (marker == null || marker.getSourceText() == null || marker.getFieldKey() == null) continue;
                    String source = marker.getSourceText().trim();
                    String key = marker.getFieldKey().trim();
                    if (source.isEmpty() || !VALID_KEY_PATTERN.matcher(key).matches()) {
                        throw new IllegalArgumentException("Marker khong hop le: " + key);
                    }
                    if (DocxPlaceholderExtractor.replaceTextAcrossRuns(document, source, "{{" + key + "}}")) continue;
                    throw new IllegalArgumentException("Khong tim thay noi dung duoc danh dau trong DOCX: " + source);
                }
                Object normalized = XmlUtils.unmarshalString((String)XmlUtils.w3CDomNodeToString((Node)document));
                pkg.getMainDocumentPart().setJaxbElement((Object)((Document)normalized));
                pkg.save((OutputStream)output);
                byArray = output.toByteArray();
            }
            return byArray;
        }
    }

    private static boolean replaceTextAcrossRuns(org.w3c.dom.Document document, String source, String replacement) {
        NodeList textNodes = document.getElementsByTagNameNS(W_NS, "t");
        StringBuilder allText = new StringBuilder();
        int[] starts = new int[textNodes.getLength()];
        for (int i = 0; i < textNodes.getLength(); ++i) {
            starts[i] = allText.length();
            allText.append(textNodes.item(i).getTextContent());
        }
        int matchStart = allText.indexOf(source);
        if (matchStart < 0) {
            return false;
        }
        int matchEnd = matchStart + source.length();
        int startIndex = -1;
        int endIndex = -1;
        for (int i = 0; i < starts.length; ++i) {
            int end = starts[i] + textNodes.item(i).getTextContent().length();
            if (startIndex < 0 && matchStart >= starts[i] && matchStart < end) {
                startIndex = i;
            }
            if (matchEnd <= starts[i] || matchEnd > end) continue;
            endIndex = i;
            break;
        }
        if (startIndex < 0 || endIndex < 0) {
            return false;
        }
        String startText = textNodes.item(startIndex).getTextContent();
        int startOffset = matchStart - starts[startIndex];
        String prefix = startText.substring(0, startOffset);
        if (startIndex == endIndex) {
            int endOffset = matchEnd - starts[endIndex];
            String suffix = startText.substring(endOffset);
            textNodes.item(startIndex).setTextContent(prefix + replacement + suffix);
            return true;
        }
        textNodes.item(startIndex).setTextContent(prefix + replacement);
        for (int i = startIndex + 1; i < endIndex; ++i) {
            textNodes.item(i).setTextContent("");
        }
        String endText = textNodes.item(endIndex).getTextContent();
        int endOffset = matchEnd - starts[endIndex];
        textNodes.item(endIndex).setTextContent(endText.substring(endOffset));
        return true;
    }

    private static DocumentBuilderFactory secureDocumentBuilderFactory() {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        try {
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        }
        catch (Exception exception) {
            // empty catch block
        }
        factory.setXIncludeAware(false);
        factory.setExpandEntityReferences(false);
        return factory;
    }

    private boolean hasRecommendedPrefix(String key) {
        String[] prefixes;
        for (String prefix : prefixes = new String[]{"party_", "contract_", "payment_", "case_", "signer_"}) {
            if (!key.startsWith(prefix)) continue;
            return true;
        }
        return false;
    }

    private String humanize(String key) {
        String[] words = key.split("_");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (word.length() <= 0) continue;
            sb.append(Character.toUpperCase(word.charAt(0)));
            if (word.length() > 1) {
                sb.append(word.substring(1));
            }
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    private FieldType guessFieldType(String key) {
        if (key.endsWith("_date")) {
            return FieldType.DATE;
        }
        if (key.endsWith("_value") || key.endsWith("_amount")) {
            return FieldType.MONEY;
        }
        if (key.endsWith("_percent") || key.endsWith("_rate")) {
            return FieldType.NUMBER;
        }
        if (key.endsWith("_text") || key.endsWith("_note") || key.endsWith("_description")) {
            return FieldType.PARAGRAPH;
        }
        return FieldType.TEXT;
    }

    public static class ExtractedData {
        public final WordprocessingMLPackage wordMLPackage;
        public final List<TemplateFieldDto> fields;
        public final List<String> warnings;

        public ExtractedData(WordprocessingMLPackage wordMLPackage, List<TemplateFieldDto> fields, List<String> warnings) {
            this.wordMLPackage = wordMLPackage;
            this.fields = fields;
            this.warnings = warnings;
        }
    }
}

