// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Configuration for testing retrieval of an external A2A Agent Card.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=TestAgentToolConfiguration.Builder.class)

public final class TestAgentToolConfiguration  {
    @Deprecated
    @java.beans.ConstructorProperties({"agentCardUrl", "auth"})
    public TestAgentToolConfiguration(String agentCardUrl, Auth auth) {
        super();
        this.agentCardUrl = agentCardUrl;
        this.auth = auth;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * URL of the target agent's A2A Agent Card.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("agentCardUrl")
private String agentCardUrl;

        /**
         * URL of the target agent's A2A Agent Card.
         * @param agentCardUrl the value to set
         * @return this builder
         **/
        

public Builder agentCardUrl(String agentCardUrl) {
    this.agentCardUrl = agentCardUrl;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("auth")
private Auth auth;



public Builder auth(Auth auth) {
    this.auth = auth;
    return this;
}


        public TestAgentToolConfiguration build() {
            TestAgentToolConfiguration model = new TestAgentToolConfiguration(this.agentCardUrl
                , this.auth);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(TestAgentToolConfiguration model) {
                this.agentCardUrl(model.getAgentCardUrl());
    this.auth(model.getAuth());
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
     * URL of the target agent's A2A Agent Card.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("agentCardUrl")
    private final String agentCardUrl;

        /**
     * URL of the target agent's A2A Agent Card.
     * @return the value
     **/
    
    public String getAgentCardUrl() {
        return agentCardUrl;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("auth")
    private final Auth auth;

    
    public Auth getAuth() {
        return auth;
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
        sb.append("TestAgentToolConfiguration(");
        sb.append("agentCardUrl=").append(String.valueOf(this.agentCardUrl));
        sb.append(", auth=").append(String.valueOf(this.auth));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestAgentToolConfiguration)) {
            return false;
        }

        TestAgentToolConfiguration other = (TestAgentToolConfiguration) o;
        return java.util.Objects.equals(this.agentCardUrl, other.agentCardUrl) &&
            java.util.Objects.equals(this.auth, other.auth);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.agentCardUrl == null ? 43 : this.agentCardUrl.hashCode());
        result = (result * PRIME) + (this.auth == null ? 43 : this.auth.hashCode());
        return result;
    }


}
