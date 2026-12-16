// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Business glossary entries configured for an ontology project.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyProjectBusinessGlossary.Builder.class)

public final class OntologyProjectBusinessGlossary  {
    @Deprecated
    @java.beans.ConstructorProperties({"businessGlossary"})
    public OntologyProjectBusinessGlossary(java.util.List<OntologyProjectBusinessGlossaryEntry> businessGlossary) {
        super();
        this.businessGlossary = businessGlossary;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Configured business glossary entries.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("businessGlossary")
private java.util.List<OntologyProjectBusinessGlossaryEntry> businessGlossary;

        /**
         * Configured business glossary entries.
         * @param businessGlossary the value to set
         * @return this builder
         **/
        

public Builder businessGlossary(java.util.List<OntologyProjectBusinessGlossaryEntry> businessGlossary) {
    this.businessGlossary = businessGlossary;
    return this;
}


        public OntologyProjectBusinessGlossary build() {
            OntologyProjectBusinessGlossary model = new OntologyProjectBusinessGlossary(this.businessGlossary);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyProjectBusinessGlossary model) {
                this.businessGlossary(model.getBusinessGlossary());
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
     * Configured business glossary entries.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("businessGlossary")
    private final java.util.List<OntologyProjectBusinessGlossaryEntry> businessGlossary;

        /**
     * Configured business glossary entries.
     * @return the value
     **/
    
    public java.util.List<OntologyProjectBusinessGlossaryEntry> getBusinessGlossary() {
        return businessGlossary;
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
        sb.append("OntologyProjectBusinessGlossary(");
        sb.append("businessGlossary=").append(String.valueOf(this.businessGlossary));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OntologyProjectBusinessGlossary)) {
            return false;
        }

        OntologyProjectBusinessGlossary other = (OntologyProjectBusinessGlossary) o;
        return java.util.Objects.equals(this.businessGlossary, other.businessGlossary);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.businessGlossary == null ? 43 : this.businessGlossary.hashCode());
        return result;
    }


}
