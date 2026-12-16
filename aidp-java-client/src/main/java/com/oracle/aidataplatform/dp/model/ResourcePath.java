// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Represents the full hierarchical path of a resource, including its type, name, and any child resource. e.g.: {'resourceType': 'WORKSPACE', 'resourceName': 'workspace1', 'childPath': {'resourceType': 'CLUSTER', 'resourceName': 'cluster1', 'childPath': null}
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=ResourcePath.Builder.class)

public final class ResourcePath  {
    @Deprecated
    @java.beans.ConstructorProperties({"resourceType", "resourceName", "childPath"})
    public ResourcePath(ResourceType resourceType, String resourceName, ResourcePath childPath) {
        super();
        this.resourceType = resourceType;
        this.resourceName = resourceName;
        this.childPath = childPath;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * The type of the resource (e.g., WORKSPACE, CLUSTER, etc.).
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("resourceType")
private ResourceType resourceType;

        /**
         * The type of the resource (e.g., WORKSPACE, CLUSTER, etc.).
         * @param resourceType the value to set
         * @return this builder
         **/
        

public Builder resourceType(ResourceType resourceType) {
    this.resourceType = resourceType;
    return this;
}
            /**
     * The name of the resource (e.g., workspace1, cluster1).
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("resourceName")
private String resourceName;

        /**
         * The name of the resource (e.g., workspace1, cluster1).
         * @param resourceName the value to set
         * @return this builder
         **/
        

public Builder resourceName(String resourceName) {
    this.resourceName = resourceName;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("childPath")
private ResourcePath childPath;



public Builder childPath(ResourcePath childPath) {
    this.childPath = childPath;
    return this;
}


        public ResourcePath build() {
            ResourcePath model = new ResourcePath(this.resourceType
                , this.resourceName
                , this.childPath);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ResourcePath model) {
                this.resourceType(model.getResourceType());
    this.resourceName(model.getResourceName());
    this.childPath(model.getChildPath());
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
     * The type of the resource (e.g., WORKSPACE, CLUSTER, etc.).
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("resourceType")
    private final ResourceType resourceType;

        /**
     * The type of the resource (e.g., WORKSPACE, CLUSTER, etc.).
     * @return the value
     **/
    
    public ResourceType getResourceType() {
        return resourceType;
    }


        /**
     * The name of the resource (e.g., workspace1, cluster1).
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("resourceName")
    private final String resourceName;

        /**
     * The name of the resource (e.g., workspace1, cluster1).
     * @return the value
     **/
    
    public String getResourceName() {
        return resourceName;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("childPath")
    private final ResourcePath childPath;

    
    public ResourcePath getChildPath() {
        return childPath;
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
        sb.append("ResourcePath(");
        sb.append("resourceType=").append(String.valueOf(this.resourceType));
        sb.append(", resourceName=").append(String.valueOf(this.resourceName));
        sb.append(", childPath=").append(String.valueOf(this.childPath));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ResourcePath)) {
            return false;
        }

        ResourcePath other = (ResourcePath) o;
        return java.util.Objects.equals(this.resourceType, other.resourceType) &&
            java.util.Objects.equals(this.resourceName, other.resourceName) &&
            java.util.Objects.equals(this.childPath, other.childPath);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.resourceType == null ? 43 : this.resourceType.hashCode());
        result = (result * PRIME) + (this.resourceName == null ? 43 : this.resourceName.hashCode());
        result = (result * PRIME) + (this.childPath == null ? 43 : this.childPath.hashCode());
        return result;
    }


}
