// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Reserved OAuth client-credentials configuration. This grant is not yet supported. Create and update requests using it are rejected with NotAllowed before discovery, encryption, or persistence.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OAuthClientCredentialsFlowConfigDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonTypeInfo(use=com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME, include=com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY, property="grantType")

public final class OAuthClientCredentialsFlowConfigDetails extends OAuthFlowConfigDetails {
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


        public OAuthClientCredentialsFlowConfigDetails build() {
            OAuthClientCredentialsFlowConfigDetails model = new OAuthClientCredentialsFlowConfigDetails(this.issuer
                , this.clientId
                , this.clientSecret
                , this.tokenUrl
                , this.scopes);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OAuthClientCredentialsFlowConfigDetails model) {
                this.issuer(model.getIssuer());
    this.clientId(model.getClientId());
    this.clientSecret(model.getClientSecret());
    this.tokenUrl(model.getTokenUrl());
    this.scopes(model.getScopes());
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
    public OAuthClientCredentialsFlowConfigDetails(String issuer, String clientId, String clientSecret, String tokenUrl, java.util.Map<String, String> scopes) {
    super(issuer, clientId, clientSecret, tokenUrl, scopes);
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
        sb.append("OAuthClientCredentialsFlowConfigDetails(");
        sb.append("super=").append(super.toString(includeByteArrayContents));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OAuthClientCredentialsFlowConfigDetails)) {
            return false;
        }

        OAuthClientCredentialsFlowConfigDetails other = (OAuthClientCredentialsFlowConfigDetails) o;
        return super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        return result;
    }


}
