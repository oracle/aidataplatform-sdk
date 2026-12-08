// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * A bounded ontology read or scratch preview using the authenticated editor caller.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyAssistantToolCallDetails.Builder.class)

public final class OntologyAssistantToolCallDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"name", "arguments", "expectedRevision"})
    public OntologyAssistantToolCallDetails(Name name, Object arguments, String expectedRevision) {
        super();
        this.name = name;
        this.arguments = arguments;
        this.expectedRevision = expectedRevision;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Exact tool name from the OMS catalog.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("name")
private Name name;

        /**
         * Exact tool name from the OMS catalog.
         * @param name the value to set
         * @return this builder
         **/
        

public Builder name(Name name) {
    this.name = name;
    return this;
}
            /**
     * Tool arguments conforming to the catalog inputSchema. No identity or project overrides.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("arguments")
private Object arguments;

        /**
         * Tool arguments conforming to the catalog inputSchema. No identity or project overrides.
         * @param arguments the value to set
         * @return this builder
         **/
        

public Builder arguments(Object arguments) {
    this.arguments = arguments;
    return this;
}
            /**
     * Required except when starting context. Pinned by the editor outside model arguments.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("expectedRevision")
private String expectedRevision;

        /**
         * Required except when starting context. Pinned by the editor outside model arguments.
         * @param expectedRevision the value to set
         * @return this builder
         **/
        

public Builder expectedRevision(String expectedRevision) {
    this.expectedRevision = expectedRevision;
    return this;
}


        public OntologyAssistantToolCallDetails build() {
            OntologyAssistantToolCallDetails model = new OntologyAssistantToolCallDetails(this.name
                , this.arguments
                , this.expectedRevision);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyAssistantToolCallDetails model) {
                this.name(model.getName());
    this.arguments(model.getArguments());
    this.expectedRevision(model.getExpectedRevision());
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
     * Exact tool name from the OMS catalog.
     **/
    public enum Name implements com.oracle.bmc.http.internal.BmcEnum {
        GetOntologyContext("get_ontology_context"),
        SearchEntities("search_entities"),
        InspectEntity("inspect_entity"),
        QueryOntology("query_ontology"),
        AnalyzeOntology("analyze_ontology"),
        PrepareChanges("prepare_changes"),
        ;

        

        private final String value;
        private static java.util.Map<String, Name> map;

        static {
            map = new java.util.HashMap<>();
            for (Name v : Name.values()) {
                    map.put(v.getValue(), v);
                
            }
        }

        Name(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static Name create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            throw new IllegalArgumentException("Invalid Name: " + key);
        }
    };
        /**
     * Exact tool name from the OMS catalog.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("name")
    private final Name name;

        /**
     * Exact tool name from the OMS catalog.
     * @return the value
     **/
    
    public Name getName() {
        return name;
    }


        /**
     * Tool arguments conforming to the catalog inputSchema. No identity or project overrides.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("arguments")
    private final Object arguments;

        /**
     * Tool arguments conforming to the catalog inputSchema. No identity or project overrides.
     * @return the value
     **/
    
    public Object getArguments() {
        return arguments;
    }


        /**
     * Required except when starting context. Pinned by the editor outside model arguments.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("expectedRevision")
    private final String expectedRevision;

        /**
     * Required except when starting context. Pinned by the editor outside model arguments.
     * @return the value
     **/
    
    public String getExpectedRevision() {
        return expectedRevision;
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
        sb.append("OntologyAssistantToolCallDetails(");
        sb.append("name=").append(String.valueOf(this.name));
        sb.append(", arguments=").append(String.valueOf(this.arguments));
        sb.append(", expectedRevision=").append(String.valueOf(this.expectedRevision));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OntologyAssistantToolCallDetails)) {
            return false;
        }

        OntologyAssistantToolCallDetails other = (OntologyAssistantToolCallDetails) o;
        return java.util.Objects.equals(this.name, other.name) &&
            java.util.Objects.equals(this.arguments, other.arguments) &&
            java.util.Objects.equals(this.expectedRevision, other.expectedRevision);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.name == null ? 43 : this.name.hashCode());
        result = (result * PRIME) + (this.arguments == null ? 43 : this.arguments.hashCode());
        result = (result * PRIME) + (this.expectedRevision == null ? 43 : this.expectedRevision.hashCode());
        return result;
    }


}
