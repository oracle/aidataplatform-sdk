// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Manifest metadata and optional new bundle root path.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=UpdateBundleDetails.Builder.class)

public final class UpdateBundleDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"name", "description", "path"})
    public UpdateBundleDetails(String name, String description, String path) {
        super();
        this.name = name;
        this.description = description;
        this.path = path;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * New bundle metadata name; this does not rename its folder. Use letters, digits and underscores, up to 128 characters.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("name")
private String name;

        /**
         * New bundle metadata name; this does not rename its folder. Use letters, digits and underscores, up to 128 characters.
         * @param name the value to set
         * @return this builder
         **/
        

public Builder name(String name) {
    this.name = name;
    return this;
}
            /**
     * New bundle description.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("description")
private String description;

        /**
         * New bundle description.
         * @param description the value to set
         * @return this builder
         **/
        

public Builder description(String description) {
    this.description = description;
    return this;
}
            /**
     * Optional complete destination root path, such as /Workspace/shared/demo. The destination must be available; the bundle key stays unchanged.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("path")
private String path;

        /**
         * Optional complete destination root path, such as /Workspace/shared/demo. The destination must be available; the bundle key stays unchanged.
         * @param path the value to set
         * @return this builder
         **/
        

public Builder path(String path) {
    this.path = path;
    return this;
}


        public UpdateBundleDetails build() {
            UpdateBundleDetails model = new UpdateBundleDetails(this.name
                , this.description
                , this.path);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(UpdateBundleDetails model) {
                this.name(model.getName());
    this.description(model.getDescription());
    this.path(model.getPath());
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
     * New bundle metadata name; this does not rename its folder. Use letters, digits and underscores, up to 128 characters.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("name")
    private final String name;

        /**
     * New bundle metadata name; this does not rename its folder. Use letters, digits and underscores, up to 128 characters.
     * @return the value
     **/
    
    public String getName() {
        return name;
    }


        /**
     * New bundle description.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("description")
    private final String description;

        /**
     * New bundle description.
     * @return the value
     **/
    
    public String getDescription() {
        return description;
    }


        /**
     * Optional complete destination root path, such as /Workspace/shared/demo. The destination must be available; the bundle key stays unchanged.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("path")
    private final String path;

        /**
     * Optional complete destination root path, such as /Workspace/shared/demo. The destination must be available; the bundle key stays unchanged.
     * @return the value
     **/
    
    public String getPath() {
        return path;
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
        sb.append("UpdateBundleDetails(");
        sb.append("name=").append(String.valueOf(this.name));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(", path=").append(String.valueOf(this.path));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateBundleDetails)) {
            return false;
        }

        UpdateBundleDetails other = (UpdateBundleDetails) o;
        return java.util.Objects.equals(this.name, other.name) &&
            java.util.Objects.equals(this.description, other.description) &&
            java.util.Objects.equals(this.path, other.path);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.name == null ? 43 : this.name.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.path == null ? 43 : this.path.hashCode());
        return result;
    }


}
