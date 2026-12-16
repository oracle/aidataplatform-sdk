// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Fetch an external A2A Agent Card using the configured URL and authentication, without invoking the agent.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=TestAgentToolDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonTypeInfo(use=com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME, include=com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY, property="toolType")

public final class TestAgentToolDetails extends TestToolDetails {
    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
    @com.fasterxml.jackson.annotation.JsonProperty("agentFlowId")
private String agentFlowId;

public Builder agentFlowId(String agentFlowId) {
    this.agentFlowId = agentFlowId;
    return this;
}
            /**
     * Agent test operation to execute.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("operation")
private Operation operation;

        /**
         * Agent test operation to execute.
         * @param operation the value to set
         * @return this builder
         **/
        

public Builder operation(Operation operation) {
    this.operation = operation;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("config")
private TestAgentToolConfiguration config;



public Builder config(TestAgentToolConfiguration config) {
    this.config = config;
    return this;
}


        public TestAgentToolDetails build() {
            TestAgentToolDetails model = new TestAgentToolDetails(this.agentFlowId
                , this.operation
                , this.config);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(TestAgentToolDetails model) {
                this.agentFlowId(model.getAgentFlowId());
    this.operation(model.getOperation());
    this.config(model.getConfig());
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
    public TestAgentToolDetails(String agentFlowId, Operation operation, TestAgentToolConfiguration config) {
    super(agentFlowId);
        this.operation = operation;
        this.config = config;
    }

    /**
     * Agent test operation to execute.
     **/
    public enum Operation implements com.oracle.bmc.http.internal.BmcEnum {
        GetAgentCard("GET_AGENT_CARD"),
        ;

        

        private final String value;
        private static java.util.Map<String, Operation> map;

        static {
            map = new java.util.HashMap<>();
            for (Operation v : Operation.values()) {
                    map.put(v.getValue(), v);
                
            }
        }

        Operation(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static Operation create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            throw new IllegalArgumentException("Invalid Operation: " + key);
        }
    };
        /**
     * Agent test operation to execute.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("operation")
    private final Operation operation;

        /**
     * Agent test operation to execute.
     * @return the value
     **/
    
    public Operation getOperation() {
        return operation;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("config")
    private final TestAgentToolConfiguration config;

    
    public TestAgentToolConfiguration getConfig() {
        return config;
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
        sb.append("TestAgentToolDetails(");
        sb.append("super=").append(super.toString(includeByteArrayContents));
        sb.append(", operation=").append(String.valueOf(this.operation));
        sb.append(", config=").append(String.valueOf(this.config));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestAgentToolDetails)) {
            return false;
        }

        TestAgentToolDetails other = (TestAgentToolDetails) o;
        return java.util.Objects.equals(this.operation, other.operation) &&
            java.util.Objects.equals(this.config, other.config) &&
            super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.operation == null ? 43 : this.operation.hashCode());
        result = (result * PRIME) + (this.config == null ? 43 : this.config.hashCode());
        return result;
    }


}
