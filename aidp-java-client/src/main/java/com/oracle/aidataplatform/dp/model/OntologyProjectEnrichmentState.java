// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * DFL enrichment state for the ontology project's schema.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyProjectEnrichmentState.Builder.class)

public final class OntologyProjectEnrichmentState  {
    @Deprecated
    @java.beans.ConstructorProperties({"takenAtMs", "schemaId", "tablesCount", "columnsCount", "relationshipsCount", "termsCount", "contextsCount", "summariesCount", "examplesCount", "documentsCount", "docChunksCount", "watermarks", "catalogWatermark", "hasWarehouseSummary", "success", "error", "statusCode", "contentType"})
    public OntologyProjectEnrichmentState(Long takenAtMs, String schemaId, Long tablesCount, Long columnsCount, Long relationshipsCount, Long termsCount, Long contextsCount, Long summariesCount, Long examplesCount, Long documentsCount, Long docChunksCount, java.util.Map<String, Long> watermarks, java.util.Map<String, Boolean> catalogWatermark, Boolean hasWarehouseSummary, Boolean success, String error, Integer statusCode, String contentType) {
        super();
        this.takenAtMs = takenAtMs;
        this.schemaId = schemaId;
        this.tablesCount = tablesCount;
        this.columnsCount = columnsCount;
        this.relationshipsCount = relationshipsCount;
        this.termsCount = termsCount;
        this.contextsCount = contextsCount;
        this.summariesCount = summariesCount;
        this.examplesCount = examplesCount;
        this.documentsCount = documentsCount;
        this.docChunksCount = docChunksCount;
        this.watermarks = watermarks;
        this.catalogWatermark = catalogWatermark;
        this.hasWarehouseSummary = hasWarehouseSummary;
        this.success = success;
        this.error = error;
        this.statusCode = statusCode;
        this.contentType = contentType;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Timestamp when DFL captured this state, in epoch milliseconds.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("taken_at_ms")
private Long takenAtMs;

        /**
         * Timestamp when DFL captured this state, in epoch milliseconds.
         * @param takenAtMs the value to set
         * @return this builder
         **/
        

public Builder takenAtMs(Long takenAtMs) {
    this.takenAtMs = takenAtMs;
    return this;
}
            /**
     * DFL schema identifier.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("schema_id")
private String schemaId;

        /**
         * DFL schema identifier.
         * @param schemaId the value to set
         * @return this builder
         **/
        

public Builder schemaId(String schemaId) {
    this.schemaId = schemaId;
    return this;
}
            /**
     * Number of tables in the enriched schema.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("tables_count")
private Long tablesCount;

        /**
         * Number of tables in the enriched schema.
         * @param tablesCount the value to set
         * @return this builder
         **/
        

public Builder tablesCount(Long tablesCount) {
    this.tablesCount = tablesCount;
    return this;
}
            /**
     * Number of columns in the enriched schema.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("columns_count")
private Long columnsCount;

        /**
         * Number of columns in the enriched schema.
         * @param columnsCount the value to set
         * @return this builder
         **/
        

public Builder columnsCount(Long columnsCount) {
    this.columnsCount = columnsCount;
    return this;
}
            /**
     * Number of relationships in the enriched schema.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("relationships_count")
private Long relationshipsCount;

        /**
         * Number of relationships in the enriched schema.
         * @param relationshipsCount the value to set
         * @return this builder
         **/
        

public Builder relationshipsCount(Long relationshipsCount) {
    this.relationshipsCount = relationshipsCount;
    return this;
}
            /**
     * Number of terms in the enriched schema.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("terms_count")
private Long termsCount;

        /**
         * Number of terms in the enriched schema.
         * @param termsCount the value to set
         * @return this builder
         **/
        

public Builder termsCount(Long termsCount) {
    this.termsCount = termsCount;
    return this;
}
            /**
     * Number of contexts in the enriched schema.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("contexts_count")
private Long contextsCount;

        /**
         * Number of contexts in the enriched schema.
         * @param contextsCount the value to set
         * @return this builder
         **/
        

public Builder contextsCount(Long contextsCount) {
    this.contextsCount = contextsCount;
    return this;
}
            /**
     * Number of summaries in the enriched schema.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("summaries_count")
private Long summariesCount;

        /**
         * Number of summaries in the enriched schema.
         * @param summariesCount the value to set
         * @return this builder
         **/
        

public Builder summariesCount(Long summariesCount) {
    this.summariesCount = summariesCount;
    return this;
}
            /**
     * Number of examples in the enriched schema.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("examples_count")
private Long examplesCount;

        /**
         * Number of examples in the enriched schema.
         * @param examplesCount the value to set
         * @return this builder
         **/
        

public Builder examplesCount(Long examplesCount) {
    this.examplesCount = examplesCount;
    return this;
}
            /**
     * Number of documents in the enriched schema.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("documents_count")
private Long documentsCount;

        /**
         * Number of documents in the enriched schema.
         * @param documentsCount the value to set
         * @return this builder
         **/
        

public Builder documentsCount(Long documentsCount) {
    this.documentsCount = documentsCount;
    return this;
}
            /**
     * Number of document chunks in the enriched schema.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("doc_chunks_count")
private Long docChunksCount;

        /**
         * Number of document chunks in the enriched schema.
         * @param docChunksCount the value to set
         * @return this builder
         **/
        

public Builder docChunksCount(Long docChunksCount) {
    this.docChunksCount = docChunksCount;
    return this;
}
            /**
     * DFL pipeline watermark values keyed by pipeline phase.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("watermarks")
private java.util.Map<String, Long> watermarks;

        /**
         * DFL pipeline watermark values keyed by pipeline phase.
         * @param watermarks the value to set
         * @return this builder
         **/
        

public Builder watermarks(java.util.Map<String, Long> watermarks) {
    this.watermarks = watermarks;
    return this;
}
            /**
     * DFL catalog enrichment watermark values keyed by catalog phase.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("catalog_watermark")
private java.util.Map<String, Boolean> catalogWatermark;

        /**
         * DFL catalog enrichment watermark values keyed by catalog phase.
         * @param catalogWatermark the value to set
         * @return this builder
         **/
        

public Builder catalogWatermark(java.util.Map<String, Boolean> catalogWatermark) {
    this.catalogWatermark = catalogWatermark;
    return this;
}
            /**
     * Indicates whether a warehouse summary is available.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("has_warehouse_summary")
private Boolean hasWarehouseSummary;

        /**
         * Indicates whether a warehouse summary is available.
         * @param hasWarehouseSummary the value to set
         * @return this builder
         **/
        

public Builder hasWarehouseSummary(Boolean hasWarehouseSummary) {
    this.hasWarehouseSummary = hasWarehouseSummary;
    return this;
}
            /**
     * Indicates whether the downstream DFL call succeeded.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("success")
private Boolean success;

        /**
         * Indicates whether the downstream DFL call succeeded.
         * @param success the value to set
         * @return this builder
         **/
        

public Builder success(Boolean success) {
    this.success = success;
    return this;
}
            /**
     * Downstream error message when the call fails.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("error")
private String error;

        /**
         * Downstream error message when the call fails.
         * @param error the value to set
         * @return this builder
         **/
        

public Builder error(String error) {
    this.error = error;
    return this;
}
            /**
     * Downstream HTTP status code.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("status_code")
private Integer statusCode;

        /**
         * Downstream HTTP status code.
         * @param statusCode the value to set
         * @return this builder
         **/
        

public Builder statusCode(Integer statusCode) {
    this.statusCode = statusCode;
    return this;
}
            /**
     * Content type of the downstream response.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("content_type")
private String contentType;

        /**
         * Content type of the downstream response.
         * @param contentType the value to set
         * @return this builder
         **/
        

public Builder contentType(String contentType) {
    this.contentType = contentType;
    return this;
}


        public OntologyProjectEnrichmentState build() {
            OntologyProjectEnrichmentState model = new OntologyProjectEnrichmentState(this.takenAtMs
                , this.schemaId
                , this.tablesCount
                , this.columnsCount
                , this.relationshipsCount
                , this.termsCount
                , this.contextsCount
                , this.summariesCount
                , this.examplesCount
                , this.documentsCount
                , this.docChunksCount
                , this.watermarks
                , this.catalogWatermark
                , this.hasWarehouseSummary
                , this.success
                , this.error
                , this.statusCode
                , this.contentType);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyProjectEnrichmentState model) {
                this.takenAtMs(model.getTakenAtMs());
    this.schemaId(model.getSchemaId());
    this.tablesCount(model.getTablesCount());
    this.columnsCount(model.getColumnsCount());
    this.relationshipsCount(model.getRelationshipsCount());
    this.termsCount(model.getTermsCount());
    this.contextsCount(model.getContextsCount());
    this.summariesCount(model.getSummariesCount());
    this.examplesCount(model.getExamplesCount());
    this.documentsCount(model.getDocumentsCount());
    this.docChunksCount(model.getDocChunksCount());
    this.watermarks(model.getWatermarks());
    this.catalogWatermark(model.getCatalogWatermark());
    this.hasWarehouseSummary(model.getHasWarehouseSummary());
    this.success(model.getSuccess());
    this.error(model.getError());
    this.statusCode(model.getStatusCode());
    this.contentType(model.getContentType());
return this;
        }
    }

    /**
     * Create a new builder.
     */
    public static Builder builder() {
        return new Builder();
    }


    public Builder toBuilder() {
        return new Builder().copy(this);
    }

    


        /**
     * Timestamp when DFL captured this state, in epoch milliseconds.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("taken_at_ms")
    private final Long takenAtMs;

        /**
     * Timestamp when DFL captured this state, in epoch milliseconds.
     * @return the value
     **/
    
    public Long getTakenAtMs() {
        return takenAtMs;
    }


        /**
     * DFL schema identifier.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("schema_id")
    private final String schemaId;

        /**
     * DFL schema identifier.
     * @return the value
     **/
    
    public String getSchemaId() {
        return schemaId;
    }


        /**
     * Number of tables in the enriched schema.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("tables_count")
    private final Long tablesCount;

        /**
     * Number of tables in the enriched schema.
     * @return the value
     **/
    
    public Long getTablesCount() {
        return tablesCount;
    }


        /**
     * Number of columns in the enriched schema.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("columns_count")
    private final Long columnsCount;

        /**
     * Number of columns in the enriched schema.
     * @return the value
     **/
    
    public Long getColumnsCount() {
        return columnsCount;
    }


        /**
     * Number of relationships in the enriched schema.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("relationships_count")
    private final Long relationshipsCount;

        /**
     * Number of relationships in the enriched schema.
     * @return the value
     **/
    
    public Long getRelationshipsCount() {
        return relationshipsCount;
    }


        /**
     * Number of terms in the enriched schema.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("terms_count")
    private final Long termsCount;

        /**
     * Number of terms in the enriched schema.
     * @return the value
     **/
    
    public Long getTermsCount() {
        return termsCount;
    }


        /**
     * Number of contexts in the enriched schema.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("contexts_count")
    private final Long contextsCount;

        /**
     * Number of contexts in the enriched schema.
     * @return the value
     **/
    
    public Long getContextsCount() {
        return contextsCount;
    }


        /**
     * Number of summaries in the enriched schema.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("summaries_count")
    private final Long summariesCount;

        /**
     * Number of summaries in the enriched schema.
     * @return the value
     **/
    
    public Long getSummariesCount() {
        return summariesCount;
    }


        /**
     * Number of examples in the enriched schema.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("examples_count")
    private final Long examplesCount;

        /**
     * Number of examples in the enriched schema.
     * @return the value
     **/
    
    public Long getExamplesCount() {
        return examplesCount;
    }


        /**
     * Number of documents in the enriched schema.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("documents_count")
    private final Long documentsCount;

        /**
     * Number of documents in the enriched schema.
     * @return the value
     **/
    
    public Long getDocumentsCount() {
        return documentsCount;
    }


        /**
     * Number of document chunks in the enriched schema.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("doc_chunks_count")
    private final Long docChunksCount;

        /**
     * Number of document chunks in the enriched schema.
     * @return the value
     **/
    
    public Long getDocChunksCount() {
        return docChunksCount;
    }


        /**
     * DFL pipeline watermark values keyed by pipeline phase.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("watermarks")
    private final java.util.Map<String, Long> watermarks;

        /**
     * DFL pipeline watermark values keyed by pipeline phase.
     * @return the value
     **/
    
    public java.util.Map<String, Long> getWatermarks() {
        return watermarks;
    }


        /**
     * DFL catalog enrichment watermark values keyed by catalog phase.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("catalog_watermark")
    private final java.util.Map<String, Boolean> catalogWatermark;

        /**
     * DFL catalog enrichment watermark values keyed by catalog phase.
     * @return the value
     **/
    
    public java.util.Map<String, Boolean> getCatalogWatermark() {
        return catalogWatermark;
    }


        /**
     * Indicates whether a warehouse summary is available.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("has_warehouse_summary")
    private final Boolean hasWarehouseSummary;

        /**
     * Indicates whether a warehouse summary is available.
     * @return the value
     **/
    
    public Boolean getHasWarehouseSummary() {
        return hasWarehouseSummary;
    }


        /**
     * Indicates whether the downstream DFL call succeeded.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("success")
    private final Boolean success;

        /**
     * Indicates whether the downstream DFL call succeeded.
     * @return the value
     **/
    
    public Boolean getSuccess() {
        return success;
    }


        /**
     * Downstream error message when the call fails.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("error")
    private final String error;

        /**
     * Downstream error message when the call fails.
     * @return the value
     **/
    
    public String getError() {
        return error;
    }


        /**
     * Downstream HTTP status code.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("status_code")
    private final Integer statusCode;

        /**
     * Downstream HTTP status code.
     * @return the value
     **/
    
    public Integer getStatusCode() {
        return statusCode;
    }


        /**
     * Content type of the downstream response.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("content_type")
    private final String contentType;

        /**
     * Content type of the downstream response.
     * @return the value
     **/
    
    public String getContentType() {
        return contentType;
    }

    @Override
    public String toString() {
        return this.toString(true);
    }

    /**
     * Return a string representation of the object.
     * @param includeByteArrayContents true to include the full contents of byte arrays
     * @return string representation
     */
    public String toString(boolean includeByteArrayContents) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("OntologyProjectEnrichmentState(");
        sb.append("takenAtMs=").append(String.valueOf(this.takenAtMs));
        sb.append(", schemaId=").append(String.valueOf(this.schemaId));
        sb.append(", tablesCount=").append(String.valueOf(this.tablesCount));
        sb.append(", columnsCount=").append(String.valueOf(this.columnsCount));
        sb.append(", relationshipsCount=").append(String.valueOf(this.relationshipsCount));
        sb.append(", termsCount=").append(String.valueOf(this.termsCount));
        sb.append(", contextsCount=").append(String.valueOf(this.contextsCount));
        sb.append(", summariesCount=").append(String.valueOf(this.summariesCount));
        sb.append(", examplesCount=").append(String.valueOf(this.examplesCount));
        sb.append(", documentsCount=").append(String.valueOf(this.documentsCount));
        sb.append(", docChunksCount=").append(String.valueOf(this.docChunksCount));
        sb.append(", watermarks=").append(String.valueOf(this.watermarks));
        sb.append(", catalogWatermark=").append(String.valueOf(this.catalogWatermark));
        sb.append(", hasWarehouseSummary=").append(String.valueOf(this.hasWarehouseSummary));
        sb.append(", success=").append(String.valueOf(this.success));
        sb.append(", error=").append(String.valueOf(this.error));
        sb.append(", statusCode=").append(String.valueOf(this.statusCode));
        sb.append(", contentType=").append(String.valueOf(this.contentType));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OntologyProjectEnrichmentState)) {
            return false;
        }

        OntologyProjectEnrichmentState other = (OntologyProjectEnrichmentState) o;
        return java.util.Objects.equals(this.takenAtMs, other.takenAtMs) &&
            java.util.Objects.equals(this.schemaId, other.schemaId) &&
            java.util.Objects.equals(this.tablesCount, other.tablesCount) &&
            java.util.Objects.equals(this.columnsCount, other.columnsCount) &&
            java.util.Objects.equals(this.relationshipsCount, other.relationshipsCount) &&
            java.util.Objects.equals(this.termsCount, other.termsCount) &&
            java.util.Objects.equals(this.contextsCount, other.contextsCount) &&
            java.util.Objects.equals(this.summariesCount, other.summariesCount) &&
            java.util.Objects.equals(this.examplesCount, other.examplesCount) &&
            java.util.Objects.equals(this.documentsCount, other.documentsCount) &&
            java.util.Objects.equals(this.docChunksCount, other.docChunksCount) &&
            java.util.Objects.equals(this.watermarks, other.watermarks) &&
            java.util.Objects.equals(this.catalogWatermark, other.catalogWatermark) &&
            java.util.Objects.equals(this.hasWarehouseSummary, other.hasWarehouseSummary) &&
            java.util.Objects.equals(this.success, other.success) &&
            java.util.Objects.equals(this.error, other.error) &&
            java.util.Objects.equals(this.statusCode, other.statusCode) &&
            java.util.Objects.equals(this.contentType, other.contentType);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.takenAtMs == null ? 43 : this.takenAtMs.hashCode());
        result = (result * PRIME) + (this.schemaId == null ? 43 : this.schemaId.hashCode());
        result = (result * PRIME) + (this.tablesCount == null ? 43 : this.tablesCount.hashCode());
        result = (result * PRIME) + (this.columnsCount == null ? 43 : this.columnsCount.hashCode());
        result = (result * PRIME) + (this.relationshipsCount == null ? 43 : this.relationshipsCount.hashCode());
        result = (result * PRIME) + (this.termsCount == null ? 43 : this.termsCount.hashCode());
        result = (result * PRIME) + (this.contextsCount == null ? 43 : this.contextsCount.hashCode());
        result = (result * PRIME) + (this.summariesCount == null ? 43 : this.summariesCount.hashCode());
        result = (result * PRIME) + (this.examplesCount == null ? 43 : this.examplesCount.hashCode());
        result = (result * PRIME) + (this.documentsCount == null ? 43 : this.documentsCount.hashCode());
        result = (result * PRIME) + (this.docChunksCount == null ? 43 : this.docChunksCount.hashCode());
        result = (result * PRIME) + (this.watermarks == null ? 43 : this.watermarks.hashCode());
        result = (result * PRIME) + (this.catalogWatermark == null ? 43 : this.catalogWatermark.hashCode());
        result = (result * PRIME) + (this.hasWarehouseSummary == null ? 43 : this.hasWarehouseSummary.hashCode());
        result = (result * PRIME) + (this.success == null ? 43 : this.success.hashCode());
        result = (result * PRIME) + (this.error == null ? 43 : this.error.hashCode());
        result = (result * PRIME) + (this.statusCode == null ? 43 : this.statusCode.hashCode());
        result = (result * PRIME) + (this.contentType == null ? 43 : this.contentType.hashCode());
        return result;
    }


}
