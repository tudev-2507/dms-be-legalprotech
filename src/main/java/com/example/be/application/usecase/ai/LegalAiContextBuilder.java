/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai;

import com.example.be.application.usecase.ai.AiPermissionGuard;
import com.example.be.application.usecase.ai.LegalAiLawCorpusRetriever;
import com.example.be.application.usecase.ai.LegalAiPageIndexRetriever;
import com.example.be.domain.entity.User;
import com.example.be.domain.exception.ResourceNotFoundException;
import com.example.be.infrastructure.persistence.entity.ContractDocumentJpaEntity;
import com.example.be.infrastructure.persistence.entity.LegalCaseJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataContractDocumentRepository;
import com.example.be.infrastructure.persistence.repository.SpringDataLegalCaseRepository;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class LegalAiContextBuilder {
    private static final int MAX_CASE_CONTEXT_CHARS = 12000;
    private static final int MAX_DOCUMENT_CONTEXT_CHARS = 12000;
    private final SpringDataLegalCaseRepository caseRepository;
    private final SpringDataContractDocumentRepository documentRepository;
    private final LegalAiPageIndexRetriever pageIndexRetriever;
    private final LegalAiLawCorpusRetriever lawCorpusRetriever;
    private final AiPermissionGuard permissionGuard;

    public LegalAiContextBuilder(SpringDataLegalCaseRepository caseRepository, SpringDataContractDocumentRepository documentRepository, LegalAiPageIndexRetriever pageIndexRetriever, LegalAiLawCorpusRetriever lawCorpusRetriever, AiPermissionGuard permissionGuard) {
        this.caseRepository = caseRepository;
        this.documentRepository = documentRepository;
        this.pageIndexRetriever = pageIndexRetriever;
        this.lawCorpusRetriever = lawCorpusRetriever;
        this.permissionGuard = permissionGuard;
    }

    public String buildCaseContext(Long caseId, User currentUser) {
        if (caseId == null) {
            return "";
        }
        this.permissionGuard.resolveCaseId(null, caseId, currentUser);
        return this.caseRepository.findById(caseId).map(this::formatCase).orElse("");
    }

    public String buildDocumentContext(List<Long> documentIds, String question, Long scopedCaseId, User currentUser) {
        String lawContext;
        StringBuilder sb = new StringBuilder();
        if (documentIds != null && !documentIds.isEmpty()) {
            for (Long id : documentIds) {
                ContractDocumentJpaEntity document = (ContractDocumentJpaEntity)this.documentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Kh\u00f4ng t\u00ecm th\u1ea5y t\u00e0i li\u1ec7u #" + id));
                this.permissionGuard.requireDocumentAccess(document, scopedCaseId, currentUser);
                this.appendDoc(sb, document, question);
                if (sb.length() <= 12000) continue;
                break;
            }
        }
        if (!(lawContext = this.lawCorpusRetriever.retrieve(question)).isBlank()) {
            sb.append("\n").append(lawContext);
        }
        return this.limit(sb.toString(), 12000);
    }

    private String formatCase(LegalCaseJpaEntity c) {
        StringBuilder sb = new StringBuilder();
        sb.append("[TH\u00d4NG TIN V\u1ee4 VI\u1ec6C]\n");
        sb.append("- ID: ").append(c.getId()).append("\n");
        sb.append("- Ti\u00eau \u0111\u1ec1: ").append(this.nvl(c.getTitle())).append("\n");
        sb.append("- M\u00e3 / t\u00ean h\u1ec7 th\u1ed1ng: ").append(this.nvl(c.getGeneratedTitle())).append("\n");
        sb.append("- Kh\u00e1ch h\u00e0ng: ").append(this.nvl(c.getCustomerName())).append("\n");
        sb.append("- Ng\u01b0\u1eddi gi\u1edbi thi\u1ec7u: ").append(this.nvl(c.getReferrerName())).append("\n");
        sb.append("- Lo\u1ea1i v\u1ee5 vi\u1ec7c: ").append(c.getCategory() == null ? "" : c.getCategory()).append("\n");
        sb.append("- Tr\u1ea1ng th\u00e1i: ").append(c.getStatus() == null ? "" : c.getStatus()).append("\n");
        sb.append("- Thanh to\u00e1n: ").append(c.getPaymentStatus() == null ? "" : c.getPaymentStatus()).append("\n");
        sb.append("- N\u1ed9i dung y\u00eau c\u1ea7u: ").append(this.nvl(c.getDescription())).append("\n\n");
        sb.append("[PH\u00c2N C\u00d4NG]\n");
        sb.append("- Lu\u1eadt s\u01b0 ph\u1ee5 tr\u00e1ch: ").append(c.getAssignedLawyer() == null ? "" : this.nvl(c.getAssignedLawyer().getFullName())).append("\n");
        sb.append("- Partner: ").append(this.nvl(c.getPartnerName())).append("\n");
        sb.append("- Lu\u1eadt s\u01b0 th\u1ef1c t\u1eadp: ").append(this.nvl(c.getInternLawyerName())).append("\n");
        sb.append("- Th\u1ef1c t\u1eadp sinh: ").append(this.nvl(c.getTraineeName())).append("\n");
        return this.limit(sb.toString(), 12000);
    }

    private void appendDoc(StringBuilder sb, ContractDocumentJpaEntity d, String question) {
        sb.append("[T\u00c0I LI\u1ec6U]\n");
        sb.append("- ID: ").append(d.getId()).append("\n");
        sb.append("- T\u00ean file: ").append(this.nvl(d.getFileName())).append("\n");
        sb.append("- Lo\u1ea1i file: ").append(this.nvl(d.getContentType())).append("\n");
        if (d.getMaskedText() != null && !d.getMaskedText().isBlank()) {
            sb.append("- PageIndex context:\n").append(this.pageIndexRetriever.retrieve(d.getFileName(), d.getContentType(), d.getMaskedText(), question, d.getPageIndexDocId())).append("\n");
        }
        if (d.getAnalysisJson() != null && !d.getAnalysisJson().isBlank()) {
            sb.append("- K\u1ebft qu\u1ea3 ph\u00e2n t\u00edch \u0111\u00e3 c\u00f3:\n").append(this.limit(d.getAnalysisJson(), 2000)).append("\n");
        }
        sb.append("\n");
    }

    private String nvl(String value) {
        return value == null ? "" : value;
    }

    private String limit(String s, int max) {
        if (s == null) {
            return "";
        }
        return s.length() <= max ? s : s.substring(0, max) + "\n...[\u0111\u00e3 r\u00fat g\u1ecdn]";
    }
}

