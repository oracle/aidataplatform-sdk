// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Response containing the external A2A Agent Card when toolType is AGENT.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=AgentTestToolResult.Builder.class)
@com.fasterxml.jackson.annotation.JsonTypeInfo(use=com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME, include=com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY, property="toolType")

public final class AgentTestToolResult extends TestToolResult {
    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * The Agent Card JSON object returned by the target agent, preserving its fields and extensions.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("result")
private Object result;

        /**
         * The Agent Card JSON object returned by the target agent, preserving its fields and extensions.
         * @param result the value to set
         * @return this builder
         **/
        

public Builder result(Object result) {
    this.result = result;
    return this;
}


        public AgentTestToolResult build() {
            AgentTestToolResult model = new AgentTestToolResult(this.result);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(AgentTestToolResult model) {
                this.result(model.getResult());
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
    public AgentTestToolResult(Object result) {
    super();
        this.result = result;
    }


        /**
     * The Agent Card JSON object returned by the target agent, preserving its fields and extensions.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("result")
    private final Object result;

        /**
     * The Agent Card JSON object returned by the target agent, preserving its fields and extensions.
     * @return the value
     **/
    
    public Object getResult() {
        return result;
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
        sb.append("AgentTestToolResult(");
        sb.append("super=").append(super.toString(includeByteArrayContents));
        sb.append(", result=").append(String.valueOf(this.result));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgentTestToolResult)) {
            return false;
        }

        AgentTestToolResult other = (AgentTestToolResult) o;
        return java.util.Objects.equals(this.result, other.result) &&
            super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.result == null ? 43 : this.result.hashCode());
        return result;
    }


}
