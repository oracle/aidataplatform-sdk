// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * OAuth credential configuration. Only the AUTHORIZATION_CODE grant is currently supported. Creation is restricted to the DEFAULT namespace; an omitted namespace defaults to DEFAULT. Omitted provider fields preserve their stored values on update.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OAuthCredentialDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonTypeInfo(use=com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME, include=com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY, property="credentialType")

public final class OAuthCredentialDetails extends CredentialDetails {
    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
            
@com.fasterxml.jackson.annotation.JsonProperty("flowConfigDetails")
private OAuthFlowConfigDetails flowConfigDetails;



public Builder flowConfigDetails(OAuthFlowConfigDetails flowConfigDetails) {
    this.flowConfigDetails = flowConfigDetails;
    return this;
}


        public OAuthCredentialDetails build() {
            OAuthCredentialDetails model = new OAuthCredentialDetails(this.flowConfigDetails);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OAuthCredentialDetails model) {
                this.flowConfigDetails(model.getFlowConfigDetails());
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

    
    @Deprecated
    public OAuthCredentialDetails(OAuthFlowConfigDetails flowConfigDetails) {
    super();
        this.flowConfigDetails = flowConfigDetails;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("flowConfigDetails")
    private final OAuthFlowConfigDetails flowConfigDetails;

    
    public OAuthFlowConfigDetails getFlowConfigDetails() {
        return flowConfigDetails;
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
        sb.append("OAuthCredentialDetails(");
        sb.append("super=").append(super.toString(includeByteArrayContents));
        sb.append(", flowConfigDetails=").append(String.valueOf(this.flowConfigDetails));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OAuthCredentialDetails)) {
            return false;
        }

        OAuthCredentialDetails other = (OAuthCredentialDetails) o;
        return java.util.Objects.equals(this.flowConfigDetails, other.flowConfigDetails) &&
            super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.flowConfigDetails == null ? 43 : this.flowConfigDetails.hashCode());
        return result;
    }


}
