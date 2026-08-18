/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.TemplateField;
import java.util.List;

public interface TemplateFieldRepository {
    public List<TemplateField> findByTemplateId(Long var1);

    public TemplateField save(TemplateField var1);

    public void saveAll(List<TemplateField> var1);

    public void deleteByTemplateId(Long var1);
}

