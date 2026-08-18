/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.service;

import com.example.be.domain.entity.FieldType;
import com.example.be.domain.entity.TemplateField;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class FieldDataValidator {
    public void validate(List<TemplateField> schemaFields, Map<String, String> data) {
        block10: for (TemplateField field : schemaFields) {
            String value = data.get(field.getFieldKey());
            if (field.isRequired() && (value == null || value.trim().isEmpty())) {
                throw new IllegalArgumentException("Field " + field.getLabel() + " b\u1eaft bu\u1ed9c");
            }
            if (value == null || value.trim().isEmpty()) continue;
            switch (field.getFieldType()) {
                case TEXT: {
                    if (value.length() <= 1000) break;
                    throw new IllegalArgumentException("Field " + field.getLabel() + " qu\u00e1 d\u00e0i (t\u1ed1i \u0111a 1000 k\u00fd t\u1ef1)");
                }
                case PARAGRAPH: {
                    if (value.length() <= 10000) break;
                    throw new IllegalArgumentException("Field " + field.getLabel() + " qu\u00e1 d\u00e0i (t\u1ed1i \u0111a 10000 k\u00fd t\u1ef1)");
                }
                case NUMBER: 
                case MONEY: {
                    try {
                        BigDecimal val = new BigDecimal(value);
                        if (field.getFieldType() != FieldType.MONEY || val.compareTo(BigDecimal.ZERO) >= 0) continue block10;
                        throw new IllegalArgumentException("Field " + field.getLabel() + " ph\u1ea3i >= 0");
                    }
                    catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Field " + field.getLabel() + " ph\u1ea3i l\u00e0 s\u1ed1");
                    }
                }
                case DATE: {
                    try {
                        LocalDate.parse(value);
                        break;
                    }
                    catch (DateTimeParseException e) {
                        throw new IllegalArgumentException("Field " + field.getLabel() + " sai \u0111\u1ecbnh d\u1ea1ng ng\u00e0y (yyyy-MM-dd)");
                    }
                }
            }
        }
    }
}

