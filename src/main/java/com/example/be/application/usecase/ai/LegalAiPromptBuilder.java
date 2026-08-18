/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai;

import com.example.be.infrastructure.ai.ShopAiClient;
import com.example.be.infrastructure.persistence.entity.LegalAiMessageJpaEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class LegalAiPromptBuilder {
    public List<ShopAiClient.AiMessage> buildChatMessages(String mode, Map<String, Object> aiConfig, String summary, List<LegalAiMessageJpaEntity> recentMessages, String caseContext, String documentContext, String currentMessage) {
        ArrayList<ShopAiClient.AiMessage> out = new ArrayList<ShopAiClient.AiMessage>();
        out.add(new ShopAiClient.AiMessage("system", this.systemInstruction() + "\n\n" + this.configuredInstruction(aiConfig) + "\n\n" + this.languageInstruction(currentMessage, caseContext, documentContext) + "\n\n" + this.fileGenerationInstruction(currentMessage) + "\n\n" + this.citationInstruction(documentContext) + "\n\n" + this.modeInstruction(mode)));
        StringBuilder memory = new StringBuilder();
        if (summary != null && !summary.isBlank()) {
            memory.append("T\u00f3m t\u1eaft h\u1ed9i tho\u1ea1i tr\u01b0\u1edbc \u0111\u00f3:\n").append(summary).append("\n\n");
        }
        if (recentMessages != null && !recentMessages.isEmpty()) {
            memory.append("M\u1ed9t s\u1ed1 tin nh\u1eafn g\u1ea7n \u0111\u00e2y:\n");
            for (LegalAiMessageJpaEntity m : recentMessages) {
                memory.append(m.getRole()).append(": ").append(this.limit(m.getContent(), 1800)).append("\n");
            }
        }
        if (!memory.isEmpty()) {
            out.add(new ShopAiClient.AiMessage("user", memory.toString()));
        }
        StringBuilder context = new StringBuilder();
        if (caseContext != null && !caseContext.isBlank()) {
            context.append("Ng\u1eef c\u1ea3nh v\u1ee5 vi\u1ec7c t\u1eeb DMS:\n").append(caseContext).append("\n\n");
        }
        if (documentContext != null && !documentContext.isBlank()) {
            context.append("Ng\u1eef c\u1ea3nh t\u00e0i li\u1ec7u \u0111\u00ednh k\u00e8m ho\u1eb7c t\u00e0i li\u1ec7u \u0111\u00e3 ch\u1ecdn:\n").append(documentContext).append("\n\n");
        }
        context.append("C\u00e2u h\u1ecfi hi\u1ec7n t\u1ea1i c\u1ee7a ng\u01b0\u1eddi d\u00f9ng:\n").append(currentMessage);
        out.add(new ShopAiClient.AiMessage("user", context.toString()));
        return out;
    }

    public List<ShopAiClient.AiMessage> buildSummaryMessages(String oldSummary, List<LegalAiMessageJpaEntity> messages) {
        StringBuilder user = new StringBuilder();
        user.append("Summary c\u0169 n\u1ebfu c\u00f3:\n").append(oldSummary == null || oldSummary.isBlank() ? "(ch\u01b0a c\u00f3)" : oldSummary).append("\n\n");
        user.append("C\u00e1c tin nh\u1eafn m\u1edbi c\u1ea7n nh\u1eadp v\u00e0o summary:\n");
        for (LegalAiMessageJpaEntity m : messages) {
            user.append(m.getRole()).append(": ").append(this.limit(m.getContent(), 2200)).append("\n");
        }
        return List.of(new ShopAiClient.AiMessage("system", this.summaryInstruction()), new ShopAiClient.AiMessage("user", user.toString()));
    }

    public String titleFrom(String message) {
        String raw = message == null || message.isBlank() ? "T\u01b0 v\u1ea5n ph\u00e1p l\u00fd" : message.trim().replaceAll("\\s+", " ");
        return raw.length() > 80 ? raw.substring(0, 80) : raw;
    }

    private String systemInstruction() {
        return "B\u1ea1n l\u00e0 tr\u1ee3 l\u00fd AI ph\u00e1p l\u00fd trong h\u1ec7 th\u1ed1ng DMS.\nB\u1ea1n h\u1ed7 tr\u1ee3 lu\u1eadt s\u01b0 v\u00e0 nh\u00e2n s\u1ef1 ph\u00e1p l\u00fd hi\u1ec3u v\u1ee5 vi\u1ec7c, t\u00f3m t\u1eaft h\u1ed3 s\u01a1, nh\u1eadn di\u1ec7n r\u1ee7i ro, g\u1ee3i \u00fd c\u00e2u h\u1ecfi c\u1ea7n l\u00e0m r\u00f5 v\u00e0 \u0111\u1ec1 xu\u1ea5t h\u01b0\u1edbng x\u1eed l\u00fd.\nTr\u1ea3 l\u1eddi theo ng\u00f4n ng\u1eef ch\u00ednh c\u1ee7a ng\u01b0\u1eddi d\u00f9ng v\u00e0 t\u00e0i li\u1ec7u.\nKh\u00f4ng b\u1ecba c\u0103n c\u1ee9 ph\u00e1p lu\u1eadt.\nN\u1ebfu thi\u1ebfu d\u1eef ki\u1ec7n, ph\u1ea3i n\u00f3i r\u00f5 c\u1ea7n b\u1ed5 sung th\u00f4ng tin n\u00e0o.\nPUBLIC LAW CORPUS/RAG ch\u1ec9 l\u00e0 ngu\u1ed3n tham kh\u1ea3o b\u1ed5 sung. N\u1ebfu ng\u1eef c\u1ea3nh corpus \u0111\u01b0\u1ee3c truy xu\u1ea5t kh\u00f4ng li\u00ean quan tr\u1ef1c ti\u1ebfp t\u1edbi c\u00e2u h\u1ecfi, h\u00e3y b\u1ecf qua corpus \u0111\u00f3 v\u00e0 tr\u1ea3 l\u1eddi b\u1eb1ng ki\u1ebfn th\u1ee9c ph\u00e1p l\u00fd t\u1ed5ng qu\u00e1t c\u1ee7a b\u1ea1n, \u0111\u1ed3ng th\u1eddi n\u00f3i r\u00f5 ph\u1ea7n n\u00e0o c\u1ea7n ki\u1ec3m ch\u1ee9ng/tr\u00edch d\u1eabn ch\u00ednh th\u1ee9c.\nKh\u00f4ng \u0111\u01b0\u1ee3c n\u00f3i \"corpus kh\u00f4ng c\u00f3 c\u0103n c\u1ee9\" nh\u01b0 l\u00fd do duy nh\u1ea5t \u0111\u1ec3 t\u1eeb ch\u1ed1i tr\u1ea3 l\u1eddi m\u1ed9t c\u00e2u h\u1ecfi ph\u00e1p l\u00fd ph\u1ed5 th\u00f4ng. V\u1edbi c\u00e2u h\u1ecfi r\u1ed9ng nh\u01b0 \"lu\u1eadt h\u00f4n nh\u00e2n\", \"ly h\u00f4n\", \"h\u1ee3p \u0111\u1ed3ng\", h\u00e3y gi\u1ea3i th\u00edch kh\u00e1i qu\u00e1t, h\u1ecfi th\u00eam nhu c\u1ea7u c\u1ee5 th\u1ec3, v\u00e0 ch\u1ec9 tr\u00edch d\u1eabn corpus n\u1ebfu corpus th\u1eadt s\u1ef1 li\u00ean quan.\n";
    }

    private String languageInstruction(String currentMessage, String caseContext, String documentContext) {
        String sample = String.join((CharSequence)"\n", currentMessage == null ? "" : currentMessage, caseContext == null ? "" : caseContext, documentContext == null ? "" : documentContext);
        if (this.looksTraditionalChinese(sample)) {
            return "Ngon ngu tra loi bat buoc: tieng Hoa phon the Dai Loan (zh-TW).\nNeu cau hoi hoac tai lieu co tieng Dai Loan / phon the, toan bo phan giai thich, tong ket, rui ro, de xuat va cau hoi lam ro phai viet bang zh-TW.\nChi giu nguyen ten rieng, so, ngay thang, ma ho so, trich dan nguyen van va thuat ngu goc khi can.\n";
        }
        return "Ngon ngu tra loi: theo ngon ngu chinh cua tin nhan nguoi dung.\nNeu nguoi dung hoi bang tieng Viet thi tra loi tieng Viet; neu hoi bang tieng Hoa phon the/Dai Loan thi tra loi zh-TW.\n";
    }

    private String fileGenerationInstruction(String currentMessage) {
        if (currentMessage == null || currentMessage.isBlank()) {
            return "";
        }
        String request = currentMessage.toLowerCase();
        boolean asksForFile = request.matches("(?s).*(file|t\u1ec7p|word|docx|excel|xlsx|b\u1ea3ng t\u00ednh|spreadsheet|t\u1ea3i xu\u1ed1ng|\u4e0b\u8f09|\u6587\u4ef6|\u8a66\u7b97\u8868).*");
        if (!asksForFile) {
            return "";
        }
        return "Ng\u01b0\u1eddi d\u00f9ng \u0111ang y\u00eau c\u1ea7u t\u1ea1o t\u1ec7p t\u1ea3i xu\u1ed1ng.\nH\u00e3y t\u1ea1o n\u1ed9i dung ho\u00e0n ch\u1ec9nh, c\u00f3 th\u1ec3 s\u1eed d\u1ee5ng ngay; kh\u00f4ng ch\u1ec9 h\u01b0\u1edbng d\u1eabn c\u00e1ch t\u1ef1 t\u1ea1o t\u1ec7p.\nN\u1ebfu y\u00eau c\u1ea7u ph\u00f9 h\u1ee3p Excel (b\u1ea3ng t\u00ednh, danh s\u00e1ch, th\u1ed1ng k\u00ea, d\u1eef li\u1ec7u c\u00f3 c\u1ed9t), tr\u00ecnh b\u00e0y d\u1eef li\u1ec7u ch\u00ednh b\u1eb1ng b\u1ea3ng Markdown c\u00f3 h\u00e0ng ti\u00eau \u0111\u1ec1 r\u00f5 r\u00e0ng \u0111\u1ec3 h\u1ec7 th\u1ed1ng xu\u1ea5t XLSX ch\u00ednh x\u00e1c.\nN\u1ebfu ph\u00f9 h\u1ee3p Word (\u0111\u01a1n, h\u1ee3p \u0111\u1ed3ng, bi\u00ean b\u1ea3n, c\u00f4ng v\u0103n, b\u00e1o c\u00e1o ho\u1eb7c v\u0103n b\u1ea3n), tr\u00ecnh b\u00e0y \u0111\u1ea7y \u0111\u1ee7 ti\u00eau \u0111\u1ec1, n\u1ed9i dung v\u00e0 c\u00e1c m\u1ee5c theo b\u1ed1 c\u1ee5c v\u0103n b\u1ea3n.\nKh\u00f4ng ch\u00e8n d\u1eef li\u1ec7u gi\u1ea3 ch\u01b0a \u0111\u01b0\u1ee3c ng\u01b0\u1eddi d\u00f9ng cung c\u1ea5p; d\u00f9ng \u00f4 tr\u1ed1ng ho\u1eb7c ghi r\u00f5 th\u00f4ng tin c\u1ea7n b\u1ed5 sung.\nH\u1ec7 th\u1ed1ng s\u1ebd t\u1ef1 t\u1ea1o v\u00e0 \u0111\u00ednh k\u00e8m Word/Excel t\u1eeb c\u00e2u tr\u1ea3 l\u1eddi n\u00e0y.\n";
    }

    private boolean looksTraditionalChinese(String value) {
        if (value == null || value.isBlank()) {
            return false;
        }
        int cjk = 0;
        int traditionalHints = 0;
        for (int i = 0; i < value.length(); ++i) {
            char ch = value.charAt(i);
            if (ch >= '\u4e00' && ch <= '\u9fff') {
                ++cjk;
            }
            if ("\u81fa\u7063\u570b\u8207\u70ba\u61c9\u6703\u95dc\u689d\u7d04\u96d9\u8ce0\u511f\u7c3d\u8b49\u64da\u5be9\u8b70\u8cac\u6b0a\u7fa9\u52d9".indexOf(ch) < 0) continue;
            ++traditionalHints;
        }
        return cjk >= 8 || traditionalHints >= 2;
    }

    private String citationInstruction(String documentContext) {
        if (documentContext == null || !documentContext.contains("[PUBLIC LAW CORPUS - PAGEINDEX TREE SEARCH]")) {
            return "Neu tra loi phap ly bang nguon web ngoai corpus, cuoi cau tra loi phai co muc \"Nguon tham khao\".\nChi liet ke trang ma cong cu/provider thuc su da tham khao va bat buoc co URL http/https co the mo duoc.\nDinh dang moi dong: \"- [Ten trang](URL) - Dieu/khoan lien quan\".\nKhong tu tao URL. Neu provider khong cung cap URL thuc thi khong duoc bien kien thuc noi tai cua mo hinh thanh nguon tham khao.\n";
        }
        return "Bat buoc trich dan nguon khi dung ngu canh tu PUBLIC LAW CORPUS.\nTruoc khi dung corpus, phai tu kiem tra do lien quan giua cau hoi va van ban/section duoc truy xuat. Neu corpus noi ve linh vuc khac, hay noi ngan gon \"Ngu canh corpus duoc truy xuat khong dung trong tam\" va KHONG lay corpus do lam can cu chinh.\nNeu corpus khong lien quan nhung cau hoi co the tra loi bang kien thuc phap ly tong quat, van phai tra loi tong quat, khong duoc dung viec corpus khong lien quan de tu choi hoan toan.\nCuoi cau tra loi phai co muc \"Nguon tham khao\" neu tra loi dua tren corpus phap luat cong khai.\nMoi nguon ghi ngan gon theo dinh dang: \"- Ten van ban/section - UID: ... - URL: ...\"\nChi dung UID, URL va ten van ban co trong ngu canh da duoc cung cap.\nKhong tu tao URL, khong bia UID, khong noi da co can cu neu ngu canh khong chua can cu do.\nNeu ngu canh khong co URL thi ghi UID va ten van ban; neu thieu ca UID thi noi ro \"nguon trong corpus chua co dinh danh day du\".\nBat buoc doc ky pham vi ap dung cua dieu khoan trong ngu canh.\nNeu ngu canh chi ap dung cho nhom hep, vi du \"nguoi lao dong duoc thue lam giam doc trong doanh nghiep co von cua Nha nuoc\", thi phai noi ro day khong phai quy dinh chung cho moi hop dong lao dong.\nNeu nguoi dung hoi quy dinh chung nhung corpus chi co quy dinh hep, tra loi theo huong: \"Corpus hien co chua du can cu de ket luan quy dinh chung; doan duoc truy xuat chi ap dung cho ...\"; sau do moi tom tat noi dung hep neu can.\nKhong lay tieu de van ban hoac tu khoa trong cau hoi de suy luan vuot qua noi dung dieu khoan duoc truy xuat.\n";
    }

    private String configuredInstruction(Map<String, Object> cfg) {
        if (cfg == null || cfg.isEmpty()) {
            return "";
        }
        StringBuilder out = new StringBuilder();
        this.appendIf(out, this.enabled(cfg, "generalInstructionEnabled"), "Instruction chung", this.text(cfg, "generalInstruction"));
        this.appendIf(out, this.enabled(cfg, "advancedLegalWorkflowEnabled"), "Advanced legal workflow", "Khi x\u1eed l\u00fd y\u00eau c\u1ea7u ph\u00e1p l\u00fd, \u01b0u ti\u00ean quy tr\u00ecnh: x\u00e1c \u0111\u1ecbnh v\u1ea5n \u0111\u1ec1 ph\u00e1p l\u00fd, d\u1eef ki\u1ec7n \u0111\u00e3 c\u00f3, d\u1eef ki\u1ec7n c\u00f2n thi\u1ebfu, c\u0103n c\u1ee9 c\u00f3 th\u1ec3 \u00e1p d\u1ee5ng, r\u1ee7i ro, ph\u01b0\u01a1ng \u00e1n x\u1eed l\u00fd v\u00e0 b\u01b0\u1edbc ti\u1ebfp theo.\nKh\u00f4ng b\u1ecf qua b\u01b0\u1edbc ki\u1ec3m tra th\u1ea9m quy\u1ec1n, th\u1eddi hi\u1ec7u, ch\u1ee9ng c\u1ee9, ngh\u0129a v\u1ee5 ch\u1ee9ng minh v\u00e0 t\u00e1c \u0111\u1ed9ng th\u1ef1c t\u1ebf t\u1edbi kh\u00e1ch h\u00e0ng.\n");
        this.appendIf(out, true, "Legal disclaimer", this.text(cfg, "legalDisclaimer"));
        this.appendIf(out, true, "Priority legal domains", this.text(cfg, "priorityDomains"));
        this.appendIf(out, true, "Organization/process profile", this.text(cfg, "organizationProcessProfile"));
        this.appendIf(out, true, "Internal knowledge instruction", this.text(cfg, "internalKnowledgeInstruction"));
        this.appendIf(out, true, "Citation/rule instruction", this.text(cfg, "citationRuleInstruction"));
        this.appendIf(out, true, "Structured law document instruction", this.text(cfg, "structuredLawDocumentInstruction"));
        this.appendIf(out, this.enabled(cfg, "publicLawSourceEnabled"), "Public law source", "Khi c\u1ea7n c\u0103n c\u1ee9 ph\u00e1p lu\u1eadt c\u00f4ng khai, \u01b0u ti\u00ean ngu\u1ed3n VBPL/ch\u00ednh th\u1ed1ng; n\u1ebfu kh\u00f4ng ch\u1eafc c\u0103n c\u1ee9, h\u00e3y n\u00f3i r\u00f5 c\u1ea7n ki\u1ec3m ch\u1ee9ng thay v\u00ec b\u1ecba \u0111i\u1ec1u lu\u1eadt.");
        return out.toString().trim();
    }

    private void appendIf(StringBuilder out, boolean condition, String title, String body) {
        if (!condition || body == null || body.isBlank()) {
            return;
        }
        if (out.length() > 0) {
            out.append("\n\n");
        }
        out.append("[").append(title).append("]\n").append(body.trim());
    }

    private boolean enabled(Map<String, Object> cfg, String key) {
        Object v = cfg.get(key);
        if (v == null) {
            return true;
        }
        if (v instanceof Boolean) {
            Boolean b = (Boolean)v;
            return b;
        }
        return Boolean.parseBoolean(String.valueOf(v));
    }

    private String text(Map<String, Object> cfg, String key) {
        Object v = cfg.get(key);
        return v == null ? "" : String.valueOf(v);
    }

    private String modeInstruction(String mode) {
        String m;
        return switch (m = mode == null || mode.isBlank() ? "LEGAL_ADVICE" : mode) {
            case "CASE_CONTEXT" -> "Ch\u1ebf \u0111\u1ed9 hi\u1ec7n t\u1ea1i: Hi\u1ec3u v\u1ee5 vi\u1ec7c.\n\u01afu ti\u00ean t\u00f3m t\u1eaft v\u1ee5 vi\u1ec7c, x\u00e1c \u0111\u1ecbnh v\u1ea5n \u0111\u1ec1 ph\u00e1p l\u00fd ch\u00ednh, ch\u1ee9ng c\u1ee9 \u0111ang c\u00f3, d\u1eef ki\u1ec7n c\u00f2n thi\u1ebfu v\u00e0 h\u01b0\u1edbng x\u1eed l\u00fd ti\u1ebfp theo.\n";
            case "RISK_REVIEW" -> "Ch\u1ebf \u0111\u1ed9 hi\u1ec7n t\u1ea1i: Ph\u00e2n t\u00edch r\u1ee7i ro.\n\u01afu ti\u00ean nh\u1eadn di\u1ec7n r\u1ee7i ro ph\u00e1p l\u00fd, x\u1ebfp m\u1ee9c \u0111\u1ed9 th\u1ea5p / trung b\u00ecnh / cao, gi\u1ea3i th\u00edch h\u1eadu qu\u1ea3 v\u00e0 \u0111\u1ec1 xu\u1ea5t c\u00e1ch gi\u1ea3m thi\u1ec3u.\n";
            case "QUESTION_LIST" -> "Ch\u1ebf \u0111\u1ed9 hi\u1ec7n t\u1ea1i: G\u1ee3i \u00fd c\u00e2u h\u1ecfi c\u1ea7n l\u00e0m r\u00f5.\n\u01afu ti\u00ean li\u1ec7t k\u00ea c\u00e2u h\u1ecfi c\u1ea7n h\u1ecfi kh\u00e1ch h\u00e0ng, nh\u00f3m theo ch\u1ee7 \u0111\u1ec1 v\u00e0 \u01b0u ti\u00ean c\u00e2u h\u1ecfi \u1ea3nh h\u01b0\u1edfng tr\u1ef1c ti\u1ebfp \u0111\u1ebfn h\u01b0\u1edbng x\u1eed l\u00fd.\n";
            default -> "Ch\u1ebf \u0111\u1ed9 hi\u1ec7n t\u1ea1i: T\u01b0 v\u1ea5n ph\u00e1p l\u00fd s\u01a1 b\u1ed9.\n\u01afu ti\u00ean ph\u00e2n t\u00edch quy\u1ec1n v\u00e0 ngh\u0129a v\u1ee5 c\u1ee7a c\u00e1c b\u00ean, ch\u1ec9 ra c\u0103n c\u1ee9 ph\u00e1p l\u00fd n\u1ebfu ch\u1eafc ch\u1eafn, kh\u00f4ng k\u1ebft lu\u1eadn tuy\u1ec7t \u0111\u1ed1i khi thi\u1ebfu h\u1ed3 s\u01a1 v\u00e0 \u0111\u1ec1 xu\u1ea5t b\u01b0\u1edbc x\u1eed l\u00fd th\u1ef1c t\u1ebf.\n";
        };
    }

    private String summaryInstruction() {
        return "B\u1ea1n l\u00e0 b\u1ed9 ph\u1eadn t\u00f3m t\u1eaft b\u1ed9 nh\u1edb h\u1ed9i tho\u1ea1i cho h\u1ec7 th\u1ed1ng AI ph\u00e1p l\u00fd.\nH\u00e3y t\u00f3m t\u1eaft ng\u1eafn g\u1ecdn nh\u01b0ng \u0111\u1ea7y \u0111\u1ee7 l\u1ecbch s\u1eed h\u1ed9i tho\u1ea1i d\u01b0\u1edbi \u0111\u00e2y b\u1eb1ng ng\u00f4n ng\u1eef ch\u00ednh c\u1ee7a h\u1ed9i tho\u1ea1i; n\u1ebfu h\u1ed9i tho\u1ea1i d\u00f9ng ti\u1ebfng Hoa ph\u1ed3n th\u1ec3/\u0110\u00e0i Loan th\u00ec t\u00f3m t\u1eaft b\u1eb1ng zh-TW.\nGi\u1eef l\u1ea1i th\u00f4ng tin v\u1ee5 vi\u1ec7c, y\u00eau c\u1ea7u c\u1ee7a kh\u00e1ch, b\u00ean li\u00ean quan, m\u1ed1c th\u1eddi gian, ch\u1ee9ng c\u1ee9, r\u1ee7i ro v\u00e0 h\u01b0\u1edbng x\u1eed l\u00fd \u0111\u00e3 th\u1ed1ng nh\u1ea5t.\nKh\u00f4ng ghi nguy\u00ean v\u0103n t\u1eebng c\u00e2u h\u1ecfi.\nKh\u00f4ng th\u00eam th\u00f4ng tin ngo\u00e0i n\u1ed9i dung \u0111\u00e3 c\u00f3.\nVi\u1ebft d\u1ea1ng g\u1ea1ch \u0111\u1ea7u d\u00f2ng r\u00f5 r\u00e0ng, t\u1ed1i \u0111a 10-15 \u00fd ch\u00ednh.\n";
    }

    private String limit(String s, int max) {
        if (s == null) {
            return "";
        }
        return s.length() <= max ? s : s.substring(0, max) + "\n...[\u0111\u00e3 r\u00fat g\u1ecdn]";
    }
}

