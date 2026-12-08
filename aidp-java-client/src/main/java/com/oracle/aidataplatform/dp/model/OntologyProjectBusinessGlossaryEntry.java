// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * One configured business glossary entry.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyProjectBusinessGlossaryEntry.Builder.class)

public final class OntologyProjectBusinessGlossaryEntry  {
    @Deprecated
    @java.beans.ConstructorProperties({"kind", "config"})
    public OntologyProjectBusinessGlossaryEntry(OntologyProjectBusinessGlossaryKind kind, Object config) {
        super();
        this.kind = kind;
        this.config = config;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Type of business glossary entry.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("kind")
private OntologyProjectBusinessGlossaryKind kind;

        /**
         * Type of business glossary entry.
         * @param kind the value to set
         * @return this builder
         **/
        

public Builder kind(OntologyProjectBusinessGlossaryKind kind) {
    this.kind = kind;
    return this;
}
            /**
     * Kind-specific configuration. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// entries. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("config")
private Object config;

        /**
         * Kind-specific configuration. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// entries. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.
         * @param config the value to set
         * @return this builder
         **/
        

public Builder config(Object config) {
    this.config = config;
    return this;
}


        public OntologyProjectBusinessGlossaryEntry build() {
            OntologyProjectBusinessGlossaryEntry model = new OntologyProjectBusinessGlossaryEntry(this.kind
                , this.config);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyProjectBusinessGlossaryEntry model) {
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
     * Type of business glossary entry.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("kind")
    private final OntologyProjectBusinessGlossaryKind kind;

        /**
     * Type of business glossary entry.
     * @return the value
     **/
    
    public OntologyProjectBusinessGlossaryKind getKind() {
        return kind;
    }


        /**
     * Kind-specific configuration. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// entries. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("config")
    private final Object config;

        /**
     * Kind-specific configuration. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// entries. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.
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
        sb.append("OntologyProjectBusinessGlossaryEntry(");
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
        if (!(o instanceof OntologyProjectBusinessGlossaryEntry)) {
            return false;
        }

        OntologyProjectBusinessGlossaryEntry other = (OntologyProjectBusinessGlossaryEntry) o;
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
