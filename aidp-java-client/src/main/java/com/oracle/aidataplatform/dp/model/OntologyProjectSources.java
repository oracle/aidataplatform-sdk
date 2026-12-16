// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Sources configured for an ontology project.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyProjectSources.Builder.class)

public final class OntologyProjectSources  {
    @Deprecated
    @java.beans.ConstructorProperties({"sources"})
    public OntologyProjectSources(java.util.List<OntologyProjectSource> sources) {
        super();
        this.sources = sources;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Configured project sources.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("sources")
private java.util.List<OntologyProjectSource> sources;

        /**
         * Configured project sources.
         * @param sources the value to set
         * @return this builder
         **/
        

public Builder sources(java.util.List<OntologyProjectSource> sources) {
    this.sources = sources;
    return this;
}


        public OntologyProjectSources build() {
            OntologyProjectSources model = new OntologyProjectSources(this.sources);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyProjectSources model) {
                this.sources(model.getSources());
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
     * Configured project sources.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("sources")
    private final java.util.List<OntologyProjectSource> sources;

        /**
     * Configured project sources.
     * @return the value
     **/
    
    public java.util.List<OntologyProjectSource> getSources() {
        return sources;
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
        sb.append("OntologyProjectSources(");
        sb.append("sources=").append(String.valueOf(this.sources));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OntologyProjectSources)) {
            return false;
        }

        OntologyProjectSources other = (OntologyProjectSources) o;
        return java.util.Objects.equals(this.sources, other.sources);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.sources == null ? 43 : this.sources.hashCode());
        return result;
    }


}
