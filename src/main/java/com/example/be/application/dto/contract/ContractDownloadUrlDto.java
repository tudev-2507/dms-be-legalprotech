/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto.contract;

import lombok.Generated;

public class ContractDownloadUrlDto {
    private String docx;
    private String pdf;

    @Generated
    ContractDownloadUrlDto(String docx, String pdf) {
        this.docx = docx;
        this.pdf = pdf;
    }

    @Generated
    public static ContractDownloadUrlDtoBuilder builder() {
        return new ContractDownloadUrlDtoBuilder();
    }

    @Generated
    public String getDocx() {
        return this.docx;
    }

    @Generated
    public String getPdf() {
        return this.pdf;
    }

    @Generated
    public void setDocx(String docx) {
        this.docx = docx;
    }

    @Generated
    public void setPdf(String pdf) {
        this.pdf = pdf;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ContractDownloadUrlDto)) {
            return false;
        }
        ContractDownloadUrlDto other = (ContractDownloadUrlDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$docx = this.getDocx();
        String other$docx = other.getDocx();
        if (this$docx == null ? other$docx != null : !this$docx.equals(other$docx)) {
            return false;
        }
        String this$pdf = this.getPdf();
        String other$pdf = other.getPdf();
        return !(this$pdf == null ? other$pdf != null : !this$pdf.equals(other$pdf));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ContractDownloadUrlDto;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $docx = this.getDocx();
        result = result * 59 + ($docx == null ? 43 : $docx.hashCode());
        String $pdf = this.getPdf();
        result = result * 59 + ($pdf == null ? 43 : $pdf.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ContractDownloadUrlDto(docx=" + this.getDocx() + ", pdf=" + this.getPdf() + ")";
    }

    @Generated
    public static class ContractDownloadUrlDtoBuilder {
        @Generated
        private String docx;
        @Generated
        private String pdf;

        @Generated
        ContractDownloadUrlDtoBuilder() {
        }

        @Generated
        public ContractDownloadUrlDtoBuilder docx(String docx) {
            this.docx = docx;
            return this;
        }

        @Generated
        public ContractDownloadUrlDtoBuilder pdf(String pdf) {
            this.pdf = pdf;
            return this;
        }

        @Generated
        public ContractDownloadUrlDto build() {
            return new ContractDownloadUrlDto(this.docx, this.pdf);
        }

        @Generated
        public String toString() {
            return "ContractDownloadUrlDto.ContractDownloadUrlDtoBuilder(docx=" + this.docx + ", pdf=" + this.pdf + ")";
        }
    }
}

