/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.lowagie.text.Font
 *  com.lowagie.text.pdf.BaseFont
 *  fr.opensagres.poi.xwpf.converter.core.Options
 *  fr.opensagres.poi.xwpf.converter.pdf.PdfConverter
 *  fr.opensagres.poi.xwpf.converter.pdf.PdfOptions
 *  fr.opensagres.xdocreport.itext.extension.font.IFontProvider
 *  lombok.Generated
 *  org.apache.poi.xwpf.usermodel.XWPFDocument
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.service;

import com.lowagie.text.Font;
import com.lowagie.text.pdf.BaseFont;
import fr.opensagres.poi.xwpf.converter.core.Options;
import fr.opensagres.poi.xwpf.converter.pdf.PdfConverter;
import fr.opensagres.poi.xwpf.converter.pdf.PdfOptions;
import fr.opensagres.xdocreport.itext.extension.font.IFontProvider;
import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DocxToPdfConverter {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(DocxToPdfConverter.class);

    public byte[] convertToPdf(byte[] docxBytes) throws Exception {
        try (ByteArrayInputStream is = new ByteArrayInputStream(docxBytes);){
            byte[] byArray;
            try (ByteArrayOutputStream os = new ByteArrayOutputStream();){
                XWPFDocument document = new XWPFDocument((InputStream)is);
                PdfOptions options = PdfOptions.create().fontEncoding("Identity-H").fontProvider((IFontProvider)new VietnameseFontProvider());
                PdfConverter.getInstance().convert(document, (OutputStream)os, (Options)options);
                byArray = os.toByteArray();
            }
            return byArray;
        }
    }

    private static final class VietnameseFontProvider
    implements IFontProvider {
        private final Map<Integer, BaseFont> cache = new ConcurrentHashMap<Integer, BaseFont>();

        private VietnameseFontProvider() {
        }

        public Font getFont(String family, String encoding, float size, int style, Color color) {
            BaseFont baseFont = this.cache.computeIfAbsent(style, VietnameseFontProvider::loadFont);
            return new Font(baseFont, size, style, color);
        }

        private static BaseFont loadFont(int style) {
            String[] candidates;
            String suffix = switch (style & 3) {
                case 3 -> "-BoldOblique";
                case 1 -> "-Bold";
                case 2 -> "-Oblique";
                default -> "";
            };
            for (String path : candidates = new String[]{"/usr/share/fonts/truetype/dejavu/DejaVuSans" + suffix + ".ttf", "/usr/share/fonts/truetype/liberation2/LiberationSans" + suffix + ".ttf", "/usr/share/fonts/truetype/noto/NotoSans" + suffix + ".ttf"}) {
                if (!new File(path).isFile()) continue;
                try {
                    return BaseFont.createFont((String)path, (String)"Identity-H", (boolean)true);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            try {
                return BaseFont.createFont((String)"Helvetica", (String)"Identity-H", (boolean)false);
            }
            catch (Exception e) {
                throw new IllegalStateException("Khong khoi tao duoc font PDF", e);
            }
        }
    }
}

