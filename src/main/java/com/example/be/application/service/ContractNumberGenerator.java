/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.service;

import com.example.be.domain.repository.ContractRepository;
import java.text.Normalizer;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;
import org.springframework.stereotype.Service;

@Service
public class ContractNumberGenerator {
    private final ContractRepository contractRepository;

    public ContractNumberGenerator(ContractRepository contractRepository) {
        this.contractRepository = contractRepository;
    }

    public String generate(String templateCode, String creatorName) {
        String baseNo;
        String dateStr = LocalDate.now().format(DateTimeFormatter.ofPattern("ddMMyy"));
        String cleanName = this.sanitizeName(creatorName);
        String contractNo = baseNo = "HD_" + templateCode + "_" + dateStr + "_" + cleanName;
        int count = 2;
        while (this.contractRepository.existsByContractNo(contractNo)) {
            contractNo = baseNo + "_" + count;
            ++count;
        }
        return contractNo;
    }

    private String sanitizeName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Unknown";
        }
        String nfdNormalizedString = Normalizer.normalize(name, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        String sanitized = pattern.matcher(nfdNormalizedString).replaceAll("");
        sanitized = sanitized.replace('\u0111', 'd').replace('\u0110', 'D');
        sanitized = sanitized.replaceAll("\\s+", "_");
        sanitized = sanitized.replaceAll("[^a-zA-Z0-9_]", "");
        return sanitized;
    }
}

