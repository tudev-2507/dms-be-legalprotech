/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  lombok.Generated
 */
package com.example.be.application.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Generated;

public class PipelineResult {
    private String sha256;
    @JsonProperty(value="doc_id")
    private String docId;
    private String filename;
    @JsonProperty(value="masked_text")
    private String maskedText;
    private List<String> flags;

    @Generated
    public PipelineResult() {
    }

    @Generated
    public String getSha256() {
        return this.sha256;
    }

    @Generated
    public String getDocId() {
        return this.docId;
    }

    @Generated
    public String getFilename() {
        return this.filename;
    }

    @Generated
    public String getMaskedText() {
        return this.maskedText;
    }

    @Generated
    public List<String> getFlags() {
        return this.flags;
    }

    @Generated
    public void setSha256(String sha256) {
        this.sha256 = sha256;
    }

    @Generated
    public void setDocId(String docId) {
        this.docId = docId;
    }

    @Generated
    public void setFilename(String filename) {
        this.filename = filename;
    }

    @Generated
    public void setMaskedText(String maskedText) {
        this.maskedText = maskedText;
    }

    @Generated
    public void setFlags(List<String> flags) {
        this.flags = flags;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PipelineResult)) {
            return false;
        }
        PipelineResult other = (PipelineResult)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$sha256 = this.getSha256();
        String other$sha256 = other.getSha256();
        if (this$sha256 == null ? other$sha256 != null : !this$sha256.equals(other$sha256)) {
            return false;
        }
        String this$docId = this.getDocId();
        String other$docId = other.getDocId();
        if (this$docId == null ? other$docId != null : !this$docId.equals(other$docId)) {
            return false;
        }
        String this$filename = this.getFilename();
        String other$filename = other.getFilename();
        if (this$filename == null ? other$filename != null : !this$filename.equals(other$filename)) {
            return false;
        }
        String this$maskedText = this.getMaskedText();
        String other$maskedText = other.getMaskedText();
        if (this$maskedText == null ? other$maskedText != null : !this$maskedText.equals(other$maskedText)) {
            return false;
        }
        List<String> this$flags = this.getFlags();
        List<String> other$flags = other.getFlags();
        return !(this$flags == null ? other$flags != null : !((Object)this$flags).equals(other$flags));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof PipelineResult;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $sha256 = this.getSha256();
        result = result * 59 + ($sha256 == null ? 43 : $sha256.hashCode());
        String $docId = this.getDocId();
        result = result * 59 + ($docId == null ? 43 : $docId.hashCode());
        String $filename = this.getFilename();
        result = result * 59 + ($filename == null ? 43 : $filename.hashCode());
        String $maskedText = this.getMaskedText();
        result = result * 59 + ($maskedText == null ? 43 : $maskedText.hashCode());
        List<String> $flags = this.getFlags();
        result = result * 59 + ($flags == null ? 43 : ((Object)$flags).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "PipelineResult(sha256=" + this.getSha256() + ", docId=" + this.getDocId() + ", filename=" + this.getFilename() + ", maskedText=" + this.getMaskedText() + ", flags=" + String.valueOf(this.getFlags()) + ")";
    }
}

