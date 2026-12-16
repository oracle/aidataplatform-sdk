// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * OAuth authorization-code provider configuration. With issuer, authorization and token endpoints are discovered; otherwise both are required on create. Redirect URLs and client ID are required on create. Omitted or null configuration fields preserve stored values on update.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OAuthAuthorizationCodeFlowConfigDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonTypeInfo(use=com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME, include=com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY, property="grantType")

public final class OAuthAuthorizationCodeFlowConfigDetails extends OAuthFlowConfigDetails {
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
     * Absolute HTTPS authorization endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes. Required on create only when issuer is omitted; if supplied with issuer, it must match discovery metadata.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("authorizationUrl")
private String authorizationUrl;

        /**
         * Absolute HTTPS authorization endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes. Required on create only when issuer is omitted; if supplied with issuer, it must match discovery metadata.
         * @param authorizationUrl the value to set
         * @return this builder
         **/
        

public Builder authorizationUrl(String authorizationUrl) {
    this.authorizationUrl = authorizationUrl;
    return this;
}
            /**
     * Optional absolute HTTPS refresh endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("refreshUrl")
private String refreshUrl;

        /**
         * Optional absolute HTTPS refresh endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes.
         * @param refreshUrl the value to set
         * @return this builder
         **/
        

public Builder refreshUrl(String refreshUrl) {
    this.refreshUrl = refreshUrl;
    return this;
}
            /**
     * Absolute redirect URLs for the authorization-code flow. HTTPS is required except HTTP is allowed for localhost, 127.0.0.1, or IPv6 loopback callbacks. Userinfo and fragments are not allowed. At least one is required on create; omission on update preserves the stored list.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("redirectUrls")
private java.util.List<String> redirectUrls;

        /**
         * Absolute redirect URLs for the authorization-code flow. HTTPS is required except HTTP is allowed for localhost, 127.0.0.1, or IPv6 loopback callbacks. Userinfo and fragments are not allowed. At least one is required on create; omission on update preserves the stored list.
         * @param redirectUrls the value to set
         * @return this builder
         **/
        

public Builder redirectUrls(java.util.List<String> redirectUrls) {
    this.redirectUrls = redirectUrls;
    return this;
}
            /**
     * Whether authorization-code requests require S256 PKCE. Must be true when clientSecret is absent or blank in the effective configuration. Defaults to false when omitted on create with a nonblank clientSecret; omission on update preserves the stored value.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("isPkceRequired")
private Boolean isPkceRequired;

        /**
         * Whether authorization-code requests require S256 PKCE. Must be true when clientSecret is absent or blank in the effective configuration. Defaults to false when omitted on create with a nonblank clientSecret; omission on update preserves the stored value.
         * @param isPkceRequired the value to set
         * @return this builder
         **/
        

public Builder isPkceRequired(Boolean isPkceRequired) {
    this.isPkceRequired = isPkceRequired;
    return this;
}


        public OAuthAuthorizationCodeFlowConfigDetails build() {
            OAuthAuthorizationCodeFlowConfigDetails model = new OAuthAuthorizationCodeFlowConfigDetails(this.issuer
                , this.clientId
                , this.clientSecret
                , this.tokenUrl
                , this.scopes
                , this.authorizationUrl
                , this.refreshUrl
                , this.redirectUrls
                , this.isPkceRequired);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OAuthAuthorizationCodeFlowConfigDetails model) {
                this.issuer(model.getIssuer());
    this.clientId(model.getClientId());
    this.clientSecret(model.getClientSecret());
    this.tokenUrl(model.getTokenUrl());
    this.scopes(model.getScopes());
    this.authorizationUrl(model.getAuthorizationUrl());
    this.refreshUrl(model.getRefreshUrl());
    this.redirectUrls(model.getRedirectUrls());
    this.isPkceRequired(model.getIsPkceRequired());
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
    public OAuthAuthorizationCodeFlowConfigDetails(String issuer, String clientId, String clientSecret, String tokenUrl, java.util.Map<String, String> scopes, String authorizationUrl, String refreshUrl, java.util.List<String> redirectUrls, Boolean isPkceRequired) {
    super(issuer, clientId, clientSecret, tokenUrl, scopes);
        this.authorizationUrl = authorizationUrl;
        this.refreshUrl = refreshUrl;
        this.redirectUrls = redirectUrls;
        this.isPkceRequired = isPkceRequired;
    }


        /**
     * Absolute HTTPS authorization endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes. Required on create only when issuer is omitted; if supplied with issuer, it must match discovery metadata.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("authorizationUrl")
    private final String authorizationUrl;

        /**
     * Absolute HTTPS authorization endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes. Required on create only when issuer is omitted; if supplied with issuer, it must match discovery metadata.
     * @return the value
     **/
    
    public String getAuthorizationUrl() {
        return authorizationUrl;
    }


        /**
     * Optional absolute HTTPS refresh endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("refreshUrl")
    private final String refreshUrl;

        /**
     * Optional absolute HTTPS refresh endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes.
     * @return the value
     **/
    
    public String getRefreshUrl() {
        return refreshUrl;
    }


        /**
     * Absolute redirect URLs for the authorization-code flow. HTTPS is required except HTTP is allowed for localhost, 127.0.0.1, or IPv6 loopback callbacks. Userinfo and fragments are not allowed. At least one is required on create; omission on update preserves the stored list.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("redirectUrls")
    private final java.util.List<String> redirectUrls;

        /**
     * Absolute redirect URLs for the authorization-code flow. HTTPS is required except HTTP is allowed for localhost, 127.0.0.1, or IPv6 loopback callbacks. Userinfo and fragments are not allowed. At least one is required on create; omission on update preserves the stored list.
     * @return the value
     **/
    
    public java.util.List<String> getRedirectUrls() {
        return redirectUrls;
    }


        /**
     * Whether authorization-code requests require S256 PKCE. Must be true when clientSecret is absent or blank in the effective configuration. Defaults to false when omitted on create with a nonblank clientSecret; omission on update preserves the stored value.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("isPkceRequired")
    private final Boolean isPkceRequired;

        /**
     * Whether authorization-code requests require S256 PKCE. Must be true when clientSecret is absent or blank in the effective configuration. Defaults to false when omitted on create with a nonblank clientSecret; omission on update preserves the stored value.
     * @return the value
     **/
    
    public Boolean getIsPkceRequired() {
        return isPkceRequired;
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
        sb.append("OAuthAuthorizationCodeFlowConfigDetails(");
        sb.append("super=").append(super.toString(includeByteArrayContents));
        sb.append(", authorizationUrl=").append(String.valueOf(this.authorizationUrl));
        sb.append(", refreshUrl=").append(String.valueOf(this.refreshUrl));
        sb.append(", redirectUrls=").append(String.valueOf(this.redirectUrls));
        sb.append(", isPkceRequired=").append(String.valueOf(this.isPkceRequired));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OAuthAuthorizationCodeFlowConfigDetails)) {
            return false;
        }

        OAuthAuthorizationCodeFlowConfigDetails other = (OAuthAuthorizationCodeFlowConfigDetails) o;
        return java.util.Objects.equals(this.authorizationUrl, other.authorizationUrl) &&
            java.util.Objects.equals(this.refreshUrl, other.refreshUrl) &&
            java.util.Objects.equals(this.redirectUrls, other.redirectUrls) &&
            java.util.Objects.equals(this.isPkceRequired, other.isPkceRequired) &&
            super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.authorizationUrl == null ? 43 : this.authorizationUrl.hashCode());
        result = (result * PRIME) + (this.refreshUrl == null ? 43 : this.refreshUrl.hashCode());
        result = (result * PRIME) + (this.redirectUrls == null ? 43 : this.redirectUrls.hashCode());
        result = (result * PRIME) + (this.isPkceRequired == null ? 43 : this.isPkceRequired.hashCode());
        return result;
    }


}
