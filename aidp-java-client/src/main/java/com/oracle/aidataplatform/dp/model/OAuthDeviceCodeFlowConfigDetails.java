// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Reserved OAuth device-code configuration. This grant is not yet supported. Create and update requests using it are rejected with NotAllowed before discovery, encryption, or persistence.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OAuthDeviceCodeFlowConfigDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonTypeInfo(use=com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME, include=com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY, property="grantType")

public final class OAuthDeviceCodeFlowConfigDetails extends OAuthFlowConfigDetails {
    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
    @com.fasterxml.jackson.annotation.JsonProperty("issuer")
private String issuer;

public Builder issuer(String issuer) {
    this.issuer = issuer;
    return this;
}
@com.fasterxml.jackson.annotation.JsonProperty("clientId")
private String clientId;

public Builder clientId(String clientId) {
    this.clientId = clientId;
    return this;
}
@com.fasterxml.jackson.annotation.JsonProperty("clientSecret")
private String clientSecret;

public Builder clientSecret(String clientSecret) {
    this.clientSecret = clientSecret;
    return this;
}
@com.fasterxml.jackson.annotation.JsonProperty("tokenUrl")
private String tokenUrl;

public Builder tokenUrl(String tokenUrl) {
    this.tokenUrl = tokenUrl;
    return this;
}
@com.fasterxml.jackson.annotation.JsonProperty("scopes")
private java.util.Map<String, String> scopes;

public Builder scopes(java.util.Map<String, String> scopes) {
    this.scopes = scopes;
    return this;
}
            /**
     * Device authorization endpoint. Reserved for future support.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("deviceAuthorizationUrl")
private String deviceAuthorizationUrl;

        /**
         * Device authorization endpoint. Reserved for future support.
         * @param deviceAuthorizationUrl the value to set
         * @return this builder
         **/
        

public Builder deviceAuthorizationUrl(String deviceAuthorizationUrl) {
    this.deviceAuthorizationUrl = deviceAuthorizationUrl;
    return this;
}
            /**
     * Optional refresh endpoint. Reserved for future support.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("refreshUrl")
private String refreshUrl;

        /**
         * Optional refresh endpoint. Reserved for future support.
         * @param refreshUrl the value to set
         * @return this builder
         **/
        

public Builder refreshUrl(String refreshUrl) {
    this.refreshUrl = refreshUrl;
    return this;
}


        public OAuthDeviceCodeFlowConfigDetails build() {
            OAuthDeviceCodeFlowConfigDetails model = new OAuthDeviceCodeFlowConfigDetails(this.issuer
                , this.clientId
                , this.clientSecret
                , this.tokenUrl
                , this.scopes
                , this.deviceAuthorizationUrl
                , this.refreshUrl);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OAuthDeviceCodeFlowConfigDetails model) {
                this.issuer(model.getIssuer());
    this.clientId(model.getClientId());
    this.clientSecret(model.getClientSecret());
    this.tokenUrl(model.getTokenUrl());
    this.scopes(model.getScopes());
    this.deviceAuthorizationUrl(model.getDeviceAuthorizationUrl());
    this.refreshUrl(model.getRefreshUrl());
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
    public OAuthDeviceCodeFlowConfigDetails(String issuer, String clientId, String clientSecret, String tokenUrl, java.util.Map<String, String> scopes, String deviceAuthorizationUrl, String refreshUrl) {
    super(issuer, clientId, clientSecret, tokenUrl, scopes);
        this.deviceAuthorizationUrl = deviceAuthorizationUrl;
        this.refreshUrl = refreshUrl;
    }


        /**
     * Device authorization endpoint. Reserved for future support.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("deviceAuthorizationUrl")
    private final String deviceAuthorizationUrl;

        /**
     * Device authorization endpoint. Reserved for future support.
     * @return the value
     **/
    
    public String getDeviceAuthorizationUrl() {
        return deviceAuthorizationUrl;
    }


        /**
     * Optional refresh endpoint. Reserved for future support.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("refreshUrl")
    private final String refreshUrl;

        /**
     * Optional refresh endpoint. Reserved for future support.
     * @return the value
     **/
    
    public String getRefreshUrl() {
        return refreshUrl;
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
        sb.append("OAuthDeviceCodeFlowConfigDetails(");
        sb.append("super=").append(super.toString(includeByteArrayContents));
        sb.append(", deviceAuthorizationUrl=").append(String.valueOf(this.deviceAuthorizationUrl));
        sb.append(", refreshUrl=").append(String.valueOf(this.refreshUrl));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OAuthDeviceCodeFlowConfigDetails)) {
            return false;
        }

        OAuthDeviceCodeFlowConfigDetails other = (OAuthDeviceCodeFlowConfigDetails) o;
        return java.util.Objects.equals(this.deviceAuthorizationUrl, other.deviceAuthorizationUrl) &&
            java.util.Objects.equals(this.refreshUrl, other.refreshUrl) &&
            super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.deviceAuthorizationUrl == null ? 43 : this.deviceAuthorizationUrl.hashCode());
        result = (result * PRIME) + (this.refreshUrl == null ? 43 : this.refreshUrl.hashCode());
        return result;
    }


}
