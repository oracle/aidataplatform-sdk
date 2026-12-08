// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Stored engine deployment for a publication, independent of the current engine publishing flag. Omitted from PublishedOntology when no successfully deployed runtime alias is available.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyEngineDeployment.Builder.class)

public final class OntologyEngineDeployment  {
    @Deprecated
    @java.beans.ConstructorProperties({"aliasEngineId"})
    public OntologyEngineDeployment(String aliasEngineId) {
        super();
        this.aliasEngineId = aliasEngineId;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Runtime alias engine ID returned by the successful engine deployment.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("aliasEngineId")
private String aliasEngineId;

        /**
         * Runtime alias engine ID returned by the successful engine deployment.
         * @param aliasEngineId the value to set
         * @return this builder
         **/
        

public Builder aliasEngineId(String aliasEngineId) {
    this.aliasEngineId = aliasEngineId;
    return this;
}


        public OntologyEngineDeployment build() {
            OntologyEngineDeployment model = new OntologyEngineDeployment(this.aliasEngineId);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyEngineDeployment model) {
                this.aliasEngineId(model.getAliasEngineId());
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
     * Runtime alias engine ID returned by the successful engine deployment.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("aliasEngineId")
    private final String aliasEngineId;

        /**
     * Runtime alias engine ID returned by the successful engine deployment.
     * @return the value
     **/
    
    public String getAliasEngineId() {
        return aliasEngineId;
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
        sb.append("OntologyEngineDeployment(");
        sb.append("aliasEngineId=").append(String.valueOf(this.aliasEngineId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OntologyEngineDeployment)) {
            return false;
        }

        OntologyEngineDeployment other = (OntologyEngineDeployment) o;
        return java.util.Objects.equals(this.aliasEngineId, other.aliasEngineId);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.aliasEngineId == null ? 43 : this.aliasEngineId.hashCode());
        return result;
    }


}
