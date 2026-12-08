// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * One configured ontology project source.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyProjectSource.Builder.class)

public final class OntologyProjectSource  {
    @Deprecated
    @java.beans.ConstructorProperties({"kind", "config"})
    public OntologyProjectSource(OntologyProjectSourceKind kind, Object config) {
        super();
        this.kind = kind;
        this.config = config;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Type of project source.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("kind")
private OntologyProjectSourceKind kind;

        /**
         * Type of project source.
         * @param kind the value to set
         * @return this builder
         **/
        

public Builder kind(OntologyProjectSourceKind kind) {
    this.kind = kind;
    return this;
}
            /**
     * Kind-specific configuration. KB_AI_ENRICHMENT configures project-wide KB AI processing; it is not a data source. When KNOWLEDGE_BASE sources are present, initial and repeat enrichment apply its credential before KB registration and submission. Compartment and staging settings are applied together only when both are supplied, using vision, document, media and speech services. Failed settings calls stop enrichment. Saving the source document does not call DFL. At most one entry is allowed per project. config.key is a required nonblank AI credential reference (plain or credstore:-qualified, with a nonempty key); compartmentOcid and stagingBucketUri are optional nonblank strings. Other config fields are rejected. It does not count as a usable enrichment or discovery source. SPARK_COMPUTE sets the Spark cluster used for enrichment; config.key is the cluster id. It is not a data source. CATALOG_TABLE requires key (the DFL catalog) and a nonempty selection.include array with schema.table or schema.* entries; each entry becomes one DFL enrichment table, with * passed as the table wildcard. For enrichment, selection.exclude, selection.limit, profiling, and catalogType are ignored. CATALOG_VOLUME requires key (a volume key); optional mode is BUILD_FROM_SCRATCH (default), ENRICH, or DISCOVER, and optional selection.include and selection.exclude contain volume-relative paths or globs. Saving this source does not start discovery or enrichment. OAC_CATALOG requires key and a nonempty selection.include array with subjectArea.table or subjectArea.* entries. OMS uses the agent id as the DFL enrichment catalog and ignores key, selection.exclude, and selection.limit for enrichment. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// sources. OMS registers the source with DFL using a 300 second polling interval and passes its source id to enrichment. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("config")
private Object config;

        /**
         * Kind-specific configuration. KB_AI_ENRICHMENT configures project-wide KB AI processing; it is not a data source. When KNOWLEDGE_BASE sources are present, initial and repeat enrichment apply its credential before KB registration and submission. Compartment and staging settings are applied together only when both are supplied, using vision, document, media and speech services. Failed settings calls stop enrichment. Saving the source document does not call DFL. At most one entry is allowed per project. config.key is a required nonblank AI credential reference (plain or credstore:-qualified, with a nonempty key); compartmentOcid and stagingBucketUri are optional nonblank strings. Other config fields are rejected. It does not count as a usable enrichment or discovery source. SPARK_COMPUTE sets the Spark cluster used for enrichment; config.key is the cluster id. It is not a data source. CATALOG_TABLE requires key (the DFL catalog) and a nonempty selection.include array with schema.table or schema.* entries; each entry becomes one DFL enrichment table, with * passed as the table wildcard. For enrichment, selection.exclude, selection.limit, profiling, and catalogType are ignored. CATALOG_VOLUME requires key (a volume key); optional mode is BUILD_FROM_SCRATCH (default), ENRICH, or DISCOVER, and optional selection.include and selection.exclude contain volume-relative paths or globs. Saving this source does not start discovery or enrichment. OAC_CATALOG requires key and a nonempty selection.include array with subjectArea.table or subjectArea.* entries. OMS uses the agent id as the DFL enrichment catalog and ignores key, selection.exclude, and selection.limit for enrichment. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// sources. OMS registers the source with DFL using a 300 second polling interval and passes its source id to enrichment. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.
         * @param config the value to set
         * @return this builder
         **/
        

public Builder config(Object config) {
    this.config = config;
    return this;
}


        public OntologyProjectSource build() {
            OntologyProjectSource model = new OntologyProjectSource(this.kind
                , this.config);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyProjectSource model) {
                this.kind(model.getKind());
    this.config(model.getConfig());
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
     * Type of project source.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("kind")
    private final OntologyProjectSourceKind kind;

        /**
     * Type of project source.
     * @return the value
     **/
    
    public OntologyProjectSourceKind getKind() {
        return kind;
    }


        /**
     * Kind-specific configuration. KB_AI_ENRICHMENT configures project-wide KB AI processing; it is not a data source. When KNOWLEDGE_BASE sources are present, initial and repeat enrichment apply its credential before KB registration and submission. Compartment and staging settings are applied together only when both are supplied, using vision, document, media and speech services. Failed settings calls stop enrichment. Saving the source document does not call DFL. At most one entry is allowed per project. config.key is a required nonblank AI credential reference (plain or credstore:-qualified, with a nonempty key); compartmentOcid and stagingBucketUri are optional nonblank strings. Other config fields are rejected. It does not count as a usable enrichment or discovery source. SPARK_COMPUTE sets the Spark cluster used for enrichment; config.key is the cluster id. It is not a data source. CATALOG_TABLE requires key (the DFL catalog) and a nonempty selection.include array with schema.table or schema.* entries; each entry becomes one DFL enrichment table, with * passed as the table wildcard. For enrichment, selection.exclude, selection.limit, profiling, and catalogType are ignored. CATALOG_VOLUME requires key (a volume key); optional mode is BUILD_FROM_SCRATCH (default), ENRICH, or DISCOVER, and optional selection.include and selection.exclude contain volume-relative paths or globs. Saving this source does not start discovery or enrichment. OAC_CATALOG requires key and a nonempty selection.include array with subjectArea.table or subjectArea.* entries. OMS uses the agent id as the DFL enrichment catalog and ignores key, selection.exclude, and selection.limit for enrichment. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// sources. OMS registers the source with DFL using a 300 second polling interval and passes its source id to enrichment. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("config")
    private final Object config;

        /**
     * Kind-specific configuration. KB_AI_ENRICHMENT configures project-wide KB AI processing; it is not a data source. When KNOWLEDGE_BASE sources are present, initial and repeat enrichment apply its credential before KB registration and submission. Compartment and staging settings are applied together only when both are supplied, using vision, document, media and speech services. Failed settings calls stop enrichment. Saving the source document does not call DFL. At most one entry is allowed per project. config.key is a required nonblank AI credential reference (plain or credstore:-qualified, with a nonempty key); compartmentOcid and stagingBucketUri are optional nonblank strings. Other config fields are rejected. It does not count as a usable enrichment or discovery source. SPARK_COMPUTE sets the Spark cluster used for enrichment; config.key is the cluster id. It is not a data source. CATALOG_TABLE requires key (the DFL catalog) and a nonempty selection.include array with schema.table or schema.* entries; each entry becomes one DFL enrichment table, with * passed as the table wildcard. For enrichment, selection.exclude, selection.limit, profiling, and catalogType are ignored. CATALOG_VOLUME requires key (a volume key); optional mode is BUILD_FROM_SCRATCH (default), ENRICH, or DISCOVER, and optional selection.include and selection.exclude contain volume-relative paths or globs. Saving this source does not start discovery or enrichment. OAC_CATALOG requires key and a nonempty selection.include array with subjectArea.table or subjectArea.* entries. OMS uses the agent id as the DFL enrichment catalog and ignores key, selection.exclude, and selection.limit for enrichment. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// sources. OMS registers the source with DFL using a 300 second polling interval and passes its source id to enrichment. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.
     * @return the value
     **/
    
    public Object getConfig() {
        return config;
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
        sb.append("OntologyProjectSource(");
        sb.append("kind=").append(String.valueOf(this.kind));
        sb.append(", config=").append(String.valueOf(this.config));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OntologyProjectSource)) {
            return false;
        }

        OntologyProjectSource other = (OntologyProjectSource) o;
        return java.util.Objects.equals(this.kind, other.kind) &&
            java.util.Objects.equals(this.config, other.config);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.kind == null ? 43 : this.kind.hashCode());
        result = (result * PRIME) + (this.config == null ? 43 : this.config.hashCode());
        return result;
    }


}
