/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.application.util;

import com.example.be.application.util.LanguageContextHolder;

public class MessageUtils {
    public static String getMessage(String key, String defaultMessage) {
        String lan = LanguageContextHolder.getLanguage();
        if ("TW".equalsIgnoreCase(lan)) {
            return MessageUtils.getTwMessage(key, defaultMessage);
        }
        return defaultMessage;
    }

    private static String getTwMessage(String key, String defaultMessage) {
        switch (key) {
            case "SUCCESS": {
                return "\u6210\u529f";
            }
            case "ERROR": {
                return "\u932f\u8aa4";
            }
            case "FORBIDDEN": {
                return "\u60a8\u6c92\u6709\u6b0a\u9650\u5b58\u53d6\u6b64\u8cc7\u6e90";
            }
            case "NOT_FOUND": {
                return "\u627e\u4e0d\u5230\u8cc7\u6e90";
            }
            case "UNAUTHORIZED": {
                return "\u672a\u6388\u6b0a\u6216\u5bc6\u78bc\u4e0d\u6b63\u78ba";
            }
            case "VALIDATION_FAILED": {
                return "\u9a57\u8b49\u5931\u6557";
            }
            case "INTERNAL_ERROR": {
                return "\u5167\u90e8\u4f3a\u670d\u5668\u932f\u8aa4";
            }
            case "USER_ALREADY_EXISTS": {
                return "\u4f7f\u7528\u8005\u5df2\u5b58\u5728";
            }
            case "INVALID_ROLE": {
                return "\u7121\u6548\u7684\u89d2\u8272";
            }
            case "FIELD_TYPE_TEXT": {
                return "\u6587\u5b57";
            }
            case "FIELD_TYPE_NUMBER": {
                return "\u6578\u5b57";
            }
            case "FIELD_TYPE_DATE": {
                return "\u65e5\u671f";
            }
            case "FIELD_TYPE_MONEY": {
                return "\u8ca8\u5e63";
            }
            case "FIELD_TYPE_PARAGRAPH": {
                return "\u6bb5\u843d";
            }
            case "CONTRACT_STATUS_DRAFT": {
                return "\u8349\u7a3f";
            }
            case "CONTRACT_STATUS_FINALIZED": {
                return "\u5df2\u5b8c\u6210";
            }
            case "CONTRACT_STATUS_ARCHIVED": {
                return "\u5df2\u5c01\u5b58";
            }
        }
        if (defaultMessage.contains("kh\u00f4ng ch\u00ednh x\u00e1c")) {
            return "\u5e33\u865f\u6216\u5bc6\u78bc\u4e0d\u6b63\u78ba";
        }
        if (defaultMessage.contains("\u0111\u00e3 t\u1ed3n t\u1ea1i")) {
            return "\u8cc7\u6599\u5df2\u5b58\u5728";
        }
        return defaultMessage;
    }
}

