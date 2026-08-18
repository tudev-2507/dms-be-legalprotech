/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.docx4j.XmlUtils
 *  org.docx4j.model.datastorage.migration.VariablePrepare
 *  org.docx4j.openpackaging.packages.WordprocessingMLPackage
 *  org.docx4j.wml.Document
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.docx4j.XmlUtils;
import org.docx4j.model.datastorage.migration.VariablePrepare;
import org.docx4j.openpackaging.packages.WordprocessingMLPackage;
import org.docx4j.wml.Document;
import org.springframework.stereotype.Service;

@Service
public class DocxMergeService {
    public byte[] merge(byte[] templateDocx, Map<String, String> data) throws Exception {
        try (ByteArrayInputStream is = new ByteArrayInputStream(templateDocx);){
            byte[] byArray;
            try (ByteArrayOutputStream os = new ByteArrayOutputStream();){
                WordprocessingMLPackage wordMLPackage = WordprocessingMLPackage.load((InputStream)is);
                VariablePrepare.prepare((WordprocessingMLPackage)wordMLPackage);
                String xml = XmlUtils.marshaltoString((Object)wordMLPackage.getMainDocumentPart().getJaxbElement(), (boolean)true, (boolean)false);
                Pattern pattern = Pattern.compile("\\{\\{(.*?)\\}\\}");
                Matcher matcher = pattern.matcher(xml);
                StringBuffer sb = new StringBuffer();
                while (matcher.find()) {
                    String matched = matcher.group(0);
                    String keyWithoutTags = matched.replaceAll("<[^>]+>", "");
                    String variableName = keyWithoutTags.substring(2, keyWithoutTags.length() - 2).trim();
                    if (data.containsKey(variableName)) {
                        String safeValue = this.escapeXml(data.get(variableName));
                        matcher.appendReplacement(sb, Matcher.quoteReplacement(safeValue));
                        continue;
                    }
                    matcher.appendReplacement(sb, Matcher.quoteReplacement(matched));
                }
                matcher.appendTail(sb);
                Object obj = XmlUtils.unmarshalString((String)sb.toString());
                wordMLPackage.getMainDocumentPart().setJaxbElement((Object)((Document)obj));
                wordMLPackage.save((OutputStream)os);
                byArray = os.toByteArray();
            }
            return byArray;
        }
    }

    private String escapeXml(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&apos;");
    }
}

