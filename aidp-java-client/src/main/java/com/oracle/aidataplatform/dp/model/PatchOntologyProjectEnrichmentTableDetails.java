// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Partial table enrichment update. All fields are optional. Empty objects are accepted; unknown fields and null values are ignored before forwarding to DFL.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=PatchOntologyProjectEnrichmentTableDetails.Builder.class)

public final class PatchOntologyProjectEnrichmentTableDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"description", "compactDescription", "businessContext", "useCases", "tags", "category", "relationships"})
    public PatchOntologyProjectEnrichmentTableDetails(String description, String compactDescription, String businessContext, java.util.List<String> useCases, java.util.List<String> tags, String category, java.util.List<Object> relationships) {
        super();
        this.description = description;
        this.compactDescription = compactDescription;
        this.businessContext = businessContext;
        this.useCases = useCases;
        this.tags = tags;
        this.category = category;
        this.relationships = relationships;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Table description.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("description")
private String description;

        /**
         * Table description.
         * @param description the value to set
         * @return this builder
         **/
        

public Builder description(String description) {
    this.description = description;
    return this;
}
            /**
     * Short table description.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("compact_description")
private String compactDescription;

        /**
         * Short table description.
         * @param compactDescription the value to set
         * @return this builder
         **/
        

public Builder compactDescription(String compactDescription) {
    this.compactDescription = compactDescription;
    return this;
}
            /**
     * Business context for the table.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("business_context")
private String businessContext;

        /**
         * Business context for the table.
         * @param businessContext the value to set
         * @return this builder
         **/
        

public Builder businessContext(String businessContext) {
    this.businessContext = businessContext;
    return this;
}
            /**
     * Table use cases.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("use_cases")
private java.util.List<String> useCases;

        /**
         * Table use cases.
         * @param useCases the value to set
         * @return this builder
         **/
        

public Builder useCases(java.util.List<String> useCases) {
    this.useCases = useCases;
    return this;
}
            /**
     * Table tags.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("tags")
private java.util.List<String> tags;

        /**
         * Table tags.
         * @param tags the value to set
         * @return this builder
         **/
        

public Builder tags(java.util.List<String> tags) {
    this.tags = tags;
    return this;
}
            /**
     * Table category.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("category")
private String category;

        /**
         * Table category.
         * @param category the value to set
         * @return this builder
         **/
        

public Builder category(String category) {
    this.category = category;
    return this;
}
            /**
     * Structured table relationships owned by DFL. Each object allows at most 20 top-level keys, nesting depth 8, and 200 total object entries and array elements, counting the root object as depth 1.
* 
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("relationships")
private java.util.List<Object> relationships;

        /**
         * Structured table relationships owned by DFL. Each object allows at most 20 top-level keys, nesting depth 8, and 200 total object entries and array elements, counting the root object as depth 1.
* 
         * @param relationships the value to set
         * @return this builder
         **/
        

public Builder relationships(java.util.List<Object> relationships) {
    this.relationships = relationships;
    return this;
}


        public PatchOntologyProjectEnrichmentTableDetails build() {
            PatchOntologyProjectEnrichmentTableDetails model = new PatchOntologyProjectEnrichmentTableDetails(this.description
                , this.compactDescription
                , this.businessContext
                , this.useCases
                , this.tags
                , this.category
                , this.relationships);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(PatchOntologyProjectEnrichmentTableDetails model) {
                this.description(model.getDescription());
    this.compactDescription(model.getCompactDescription());
    this.businessContext(model.getBusinessContext());
    this.useCases(model.getUseCases());
    this.tags(model.getTags());
    this.category(model.getCategory());
    this.relationships(model.getRelationships());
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
     * Table description.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("description")
    private final String description;

        /**
     * Table description.
     * @return the value
     **/
    
    public String getDescription() {
        return description;
    }


        /**
     * Short table description.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("compact_description")
    private final String compactDescription;

        /**
     * Short table description.
     * @return the value
     **/
    
    public String getCompactDescription() {
        return compactDescription;
    }


        /**
     * Business context for the table.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("business_context")
    private final String businessContext;

        /**
     * Business context for the table.
     * @return the value
     **/
    
    public String getBusinessContext() {
        return businessContext;
    }


        /**
     * Table use cases.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("use_cases")
    private final java.util.List<String> useCases;

        /**
     * Table use cases.
     * @return the value
     **/
    
    public java.util.List<String> getUseCases() {
        return useCases;
    }


        /**
     * Table tags.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("tags")
    private final java.util.List<String> tags;

        /**
     * Table tags.
     * @return the value
     **/
    
    public java.util.List<String> getTags() {
        return tags;
    }


        /**
     * Table category.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("category")
    private final String category;

        /**
     * Table category.
     * @return the value
     **/
    
    public String getCategory() {
        return category;
    }


        /**
     * Structured table relationships owned by DFL. Each object allows at most 20 top-level keys, nesting depth 8, and 200 total object entries and array elements, counting the root object as depth 1.
* 
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("relationships")
    private final java.util.List<Object> relationships;

        /**
     * Structured table relationships owned by DFL. Each object allows at most 20 top-level keys, nesting depth 8, and 200 total object entries and array elements, counting the root object as depth 1.
* 
     * @return the value
     **/
    
    public java.util.List<Object> getRelationships() {
        return relationships;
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
        sb.append("PatchOntologyProjectEnrichmentTableDetails(");
        sb.append("description=").append(String.valueOf(this.description));
        sb.append(", compactDescription=").append(String.valueOf(this.compactDescription));
        sb.append(", businessContext=").append(String.valueOf(this.businessContext));
        sb.append(", useCases=").append(String.valueOf(this.useCases));
        sb.append(", tags=").append(String.valueOf(this.tags));
        sb.append(", category=").append(String.valueOf(this.category));
        sb.append(", relationships=").append(String.valueOf(this.relationships));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PatchOntologyProjectEnrichmentTableDetails)) {
            return false;
        }

        PatchOntologyProjectEnrichmentTableDetails other = (PatchOntologyProjectEnrichmentTableDetails) o;
        return java.util.Objects.equals(this.description, other.description) &&
            java.util.Objects.equals(this.compactDescription, other.compactDescription) &&
            java.util.Objects.equals(this.businessContext, other.businessContext) &&
            java.util.Objects.equals(this.useCases, other.useCases) &&
            java.util.Objects.equals(this.tags, other.tags) &&
            java.util.Objects.equals(this.category, other.category) &&
            java.util.Objects.equals(this.relationships, other.relationships);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.compactDescription == null ? 43 : this.compactDescription.hashCode());
        result = (result * PRIME) + (this.businessContext == null ? 43 : this.businessContext.hashCode());
        result = (result * PRIME) + (this.useCases == null ? 43 : this.useCases.hashCode());
        result = (result * PRIME) + (this.tags == null ? 43 : this.tags.hashCode());
        result = (result * PRIME) + (this.category == null ? 43 : this.category.hashCode());
        result = (result * PRIME) + (this.relationships == null ? 43 : this.relationships.hashCode());
        return result;
    }


}
