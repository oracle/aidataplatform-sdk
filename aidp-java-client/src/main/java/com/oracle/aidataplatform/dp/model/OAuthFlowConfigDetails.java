// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * OAuth provider and client configuration for one grant. Only AUTHORIZATION_CODE is currently supported. Client values are encrypted at rest and masked when sensitive reads are not authorized. User tokens and authorization-attempt material are not part of this model.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.annotation.JsonTypeInfo(use=com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME, include=com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY, property="grantType", defaultImpl=OAuthFlowConfigDetails.class)
@com.fasterxml.jackson.annotation.JsonSubTypes({
    @com.fasterxml.jackson.annotation.JsonSubTypes.Type(value = OAuthClientCredentialsFlowConfigDetails.class, name = "CLIENT_CREDENTIALS"),
    @com.fasterxml.jackson.annotation.JsonSubTypes.Type(value = OAuthAuthorizationCodeFlowConfigDetails.class, name = "AUTHORIZATION_CODE"),
    @com.fasterxml.jackson.annotation.JsonSubTypes.Type(value = OAuthDeviceCodeFlowConfigDetails.class, name = "DEVICE_CODE")
})

public class OAuthFlowConfigDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"issuer", "clientId", "clientSecret", "tokenUrl", "scopes"})
    protected OAuthFlowConfigDetails(String issuer, String clientId, String clientSecret, String tokenUrl, java.util.Map<String, String> scopes) {
        super();
        this.issuer = issuer;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.tokenUrl = tokenUrl;
        this.scopes = scopes;
    }




        /**
     * Absolute HTTPS authorization server issuer without userinfo, query, or fragment and with the default HTTPS port or 443, limited to 4000 UTF-8 bytes. For the currently supported authorization-code grant, the service fetches RFC 8414 metadata, verifies its issuer and authorization-code support, and stores the discovered authorization and token endpoints. Without issuer, the selected grant endpoints must be supplied on create.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("issuer")
    private final String issuer;

        /**
     * Absolute HTTPS authorization server issuer without userinfo, query, or fragment and with the default HTTPS port or 443, limited to 4000 UTF-8 bytes. For the currently supported authorization-code grant, the service fetches RFC 8414 metadata, verifies its issuer and authorization-code support, and stores the discovered authorization and token endpoints. Without issuer, the selected grant endpoints must be supplied on create.
     * @return the value
     **/
    
    public String getIssuer() {
        return issuer;
    }


        /**
     * OAuth client identifier, required on create and encrypted at rest. Its value is null in list responses. Get returns the decrypted client identifier for a DEFAULT credential when the resolved IAM user has credential USE. The sensitive-read allowlist controls clientSecret only. Omitted or null values preserve the stored identifier on update.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("clientId")
    private final String clientId;

        /**
     * OAuth client identifier, required on create and encrypted at rest. Its value is null in list responses. Get returns the decrypted client identifier for a DEFAULT credential when the resolved IAM user has credential USE. The sensitive-read allowlist controls clientSecret only. Omitted or null values preserve the stored identifier on update.
     * @return the value
     **/
    
    public String getClientId() {
        return clientId;
    }


        /**
     * OAuth client secret, encrypted at rest. Its value is null in list responses. Get returns the decrypted value only for a DEFAULT credential when the authenticated workload namespace is allowlisted for sensitive reads and the resolved user has credential USE. Get masks this field for other callers, including every caller when the allowlist is empty. Omitted or null values preserve the stored secret on update.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("clientSecret")
    private final String clientSecret;

        /**
     * OAuth client secret, encrypted at rest. Its value is null in list responses. Get returns the decrypted value only for a DEFAULT credential when the authenticated workload namespace is allowlisted for sensitive reads and the resolved user has credential USE. Get masks this field for other callers, including every caller when the allowlist is empty. Omitted or null values preserve the stored secret on update.
     * @return the value
     **/
    
    public String getClientSecret() {
        return clientSecret;
    }


        /**
     * Absolute HTTPS token endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes. Required on create only when issuer is omitted; if supplied with issuer, it must match discovery metadata.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("tokenUrl")
    private final String tokenUrl;

        /**
     * Absolute HTTPS token endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes. Required on create only when issuer is omitted; if supplied with issuer, it must match discovery metadata.
     * @return the value
     **/
    
    public String getTokenUrl() {
        return tokenUrl;
    }


        /**
     * Scope names mapped to descriptions. Scope names must not be blank.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("scopes")
    private final java.util.Map<String, String> scopes;

        /**
     * Scope names mapped to descriptions. Scope names must not be blank.
     * @return the value
     **/
    
    public java.util.Map<String, String> getScopes() {
        return scopes;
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
        sb.append("OAuthFlowConfigDetails(");
        sb.append("issuer=").append(String.valueOf(this.issuer));
        sb.append(", clientId=").append("<redacted>");
        sb.append(", clientSecret=").append("<redacted>");
        sb.append(", tokenUrl=").append(String.valueOf(this.tokenUrl));
        sb.append(", scopes=").append(String.valueOf(this.scopes));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OAuthFlowConfigDetails)) {
            return false;
        }

        OAuthFlowConfigDetails other = (OAuthFlowConfigDetails) o;
        return java.util.Objects.equals(this.issuer, other.issuer) &&
            java.util.Objects.equals(this.clientId, other.clientId) &&
            java.util.Objects.equals(this.clientSecret, other.clientSecret) &&
            java.util.Objects.equals(this.tokenUrl, other.tokenUrl) &&
            java.util.Objects.equals(this.scopes, other.scopes);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.issuer == null ? 43 : this.issuer.hashCode());
        result = (result * PRIME) + (this.clientId == null ? 43 : this.clientId.hashCode());
        result = (result * PRIME) + (this.clientSecret == null ? 43 : this.clientSecret.hashCode());
        result = (result * PRIME) + (this.tokenUrl == null ? 43 : this.tokenUrl.hashCode());
        result = (result * PRIME) + (this.scopes == null ? 43 : this.scopes.hashCode());
        return result;
    }


}
