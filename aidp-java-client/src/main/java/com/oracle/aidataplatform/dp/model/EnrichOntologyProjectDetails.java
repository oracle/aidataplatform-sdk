// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Optional controls for project enrichment.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=EnrichOntologyProjectDetails.Builder.class)

public final class EnrichOntologyProjectDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"forceReEnrich"})
    public EnrichOntologyProjectDetails(Boolean forceReEnrich) {
        super();
        this.forceReEnrich = forceReEnrich;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Re-enrich already enriched tables when true.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("forceReEnrich")
private Boolean forceReEnrich;

        /**
         * Re-enrich already enriched tables when true.
         * @param forceReEnrich the value to set
         * @return this builder
         **/
        

public Builder forceReEnrich(Boolean forceReEnrich) {
    this.forceReEnrich = forceReEnrich;
    return this;
}


        public EnrichOntologyProjectDetails build() {
            EnrichOntologyProjectDetails model = new EnrichOntologyProjectDetails(this.forceReEnrich);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(EnrichOntologyProjectDetails model) {
                this.forceReEnrich(model.getForceReEnrich());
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
     * Re-enrich already enriched tables when true.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("forceReEnrich")
    private final Boolean forceReEnrich;

        /**
     * Re-enrich already enriched tables when true.
     * @return the value
     **/
    
    public Boolean getForceReEnrich() {
        return forceReEnrich;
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
        sb.append("EnrichOntologyProjectDetails(");
        sb.append("forceReEnrich=").append(String.valueOf(this.forceReEnrich));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EnrichOntologyProjectDetails)) {
            return false;
        }

        EnrichOntologyProjectDetails other = (EnrichOntologyProjectDetails) o;
        return java.util.Objects.equals(this.forceReEnrich, other.forceReEnrich);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.forceReEnrich == null ? 43 : this.forceReEnrich.hashCode());
        return result;
    }


}
