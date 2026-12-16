// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Partial column enrichment update. All fields are optional. Empty objects are accepted; unknown fields and null values are ignored before forwarding to DFL.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=PatchOntologyProjectEnrichmentColumnDetails.Builder.class)

public final class PatchOntologyProjectEnrichmentColumnDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"description", "tags", "category"})
    public PatchOntologyProjectEnrichmentColumnDetails(String description, java.util.List<String> tags, String category) {
        super();
        this.description = description;
        this.tags = tags;
        this.category = category;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Column description.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("description")
private String description;

        /**
         * Column description.
         * @param description the value to set
         * @return this builder
         **/
        

public Builder description(String description) {
    this.description = description;
    return this;
}
            /**
     * Column tags.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("tags")
private java.util.List<String> tags;

        /**
         * Column tags.
         * @param tags the value to set
         * @return this builder
         **/
        

public Builder tags(java.util.List<String> tags) {
    this.tags = tags;
    return this;
}
            /**
     * Column category.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("category")
private String category;

        /**
         * Column category.
         * @param category the value to set
         * @return this builder
         **/
        

public Builder category(String category) {
    this.category = category;
    return this;
}


        public PatchOntologyProjectEnrichmentColumnDetails build() {
            PatchOntologyProjectEnrichmentColumnDetails model = new PatchOntologyProjectEnrichmentColumnDetails(this.description
                , this.tags
                , this.category);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(PatchOntologyProjectEnrichmentColumnDetails model) {
                this.description(model.getDescription());
    this.tags(model.getTags());
    this.category(model.getCategory());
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
     * Column description.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("description")
    private final String description;

        /**
     * Column description.
     * @return the value
     **/
    
    public String getDescription() {
        return description;
    }


        /**
     * Column tags.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("tags")
    private final java.util.List<String> tags;

        /**
     * Column tags.
     * @return the value
     **/
    
    public java.util.List<String> getTags() {
        return tags;
    }


        /**
     * Column category.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("category")
    private final String category;

        /**
     * Column category.
     * @return the value
     **/
    
    public String getCategory() {
        return category;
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
        sb.append("PatchOntologyProjectEnrichmentColumnDetails(");
        sb.append("description=").append(String.valueOf(this.description));
        sb.append(", tags=").append(String.valueOf(this.tags));
        sb.append(", category=").append(String.valueOf(this.category));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PatchOntologyProjectEnrichmentColumnDetails)) {
            return false;
        }

        PatchOntologyProjectEnrichmentColumnDetails other = (PatchOntologyProjectEnrichmentColumnDetails) o;
        return java.util.Objects.equals(this.description, other.description) &&
            java.util.Objects.equals(this.tags, other.tags) &&
            java.util.Objects.equals(this.category, other.category);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.tags == null ? 43 : this.tags.hashCode());
        result = (result * PRIME) + (this.category == null ? 43 : this.category.hashCode());
        return result;
    }


}
