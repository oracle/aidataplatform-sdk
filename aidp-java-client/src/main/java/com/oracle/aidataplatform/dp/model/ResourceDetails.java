// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Details of the resource associated with the notification.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=ResourceDetails.Builder.class)

public final class ResourceDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"fullPathKey", "resourceType", "resourceName", "fullPath"})
    public ResourceDetails(String fullPathKey, ResourceType resourceType, String resourceName, ResourcePath fullPath) {
        super();
        this.fullPathKey = fullPathKey;
        this.resourceType = resourceType;
        this.resourceName = resourceName;
        this.fullPath = fullPath;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Resource key (e.g. for cluster: <workspaceKey>.<clusterKey>).
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("fullPathKey")
private String fullPathKey;

        /**
         * Resource key (e.g. for cluster: <workspaceKey>.<clusterKey>).
         * @param fullPathKey the value to set
         * @return this builder
         **/
        

public Builder fullPathKey(String fullPathKey) {
    this.fullPathKey = fullPathKey;
    return this;
}
            /**
     * The type of resource (e.g., CLUSTER, WORKSPACE, CATALOG).
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("resourceType")
private ResourceType resourceType;

        /**
         * The type of resource (e.g., CLUSTER, WORKSPACE, CATALOG).
         * @param resourceType the value to set
         * @return this builder
         **/
        

public Builder resourceType(ResourceType resourceType) {
    this.resourceType = resourceType;
    return this;
}
            /**
     * Human-readable name of the resource.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("resourceName")
private String resourceName;

        /**
         * Human-readable name of the resource.
         * @param resourceName the value to set
         * @return this builder
         **/
        

public Builder resourceName(String resourceName) {
    this.resourceName = resourceName;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("fullPath")
private ResourcePath fullPath;



public Builder fullPath(ResourcePath fullPath) {
    this.fullPath = fullPath;
    return this;
}


        public ResourceDetails build() {
            ResourceDetails model = new ResourceDetails(this.fullPathKey
                , this.resourceType
                , this.resourceName
                , this.fullPath);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ResourceDetails model) {
                this.fullPathKey(model.getFullPathKey());
    this.resourceType(model.getResourceType());
    this.resourceName(model.getResourceName());
    this.fullPath(model.getFullPath());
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
     * Resource key (e.g. for cluster: <workspaceKey>.<clusterKey>).
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("fullPathKey")
    private final String fullPathKey;

        /**
     * Resource key (e.g. for cluster: <workspaceKey>.<clusterKey>).
     * @return the value
     **/
    
    public String getFullPathKey() {
        return fullPathKey;
    }

    
        /**
     * The type of resource (e.g., CLUSTER, WORKSPACE, CATALOG).
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("resourceType")
    private final ResourceType resourceType;

        /**
     * The type of resource (e.g., CLUSTER, WORKSPACE, CATALOG).
     * @return the value
     **/
    
    public ResourceType getResourceType() {
        return resourceType;
    }


        /**
     * Human-readable name of the resource.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("resourceName")
    private final String resourceName;

        /**
     * Human-readable name of the resource.
     * @return the value
     **/
    
    public String getResourceName() {
        return resourceName;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("fullPath")
    private final ResourcePath fullPath;

    
    public ResourcePath getFullPath() {
        return fullPath;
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
        sb.append("ResourceDetails(");
        sb.append("fullPathKey=").append(String.valueOf(this.fullPathKey));
        sb.append(", resourceType=").append(String.valueOf(this.resourceType));
        sb.append(", resourceName=").append(String.valueOf(this.resourceName));
        sb.append(", fullPath=").append(String.valueOf(this.fullPath));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ResourceDetails)) {
            return false;
        }

        ResourceDetails other = (ResourceDetails) o;
        return java.util.Objects.equals(this.fullPathKey, other.fullPathKey) &&
            java.util.Objects.equals(this.resourceType, other.resourceType) &&
            java.util.Objects.equals(this.resourceName, other.resourceName) &&
            java.util.Objects.equals(this.fullPath, other.fullPath);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.fullPathKey == null ? 43 : this.fullPathKey.hashCode());
        result = (result * PRIME) + (this.resourceType == null ? 43 : this.resourceType.hashCode());
        result = (result * PRIME) + (this.resourceName == null ? 43 : this.resourceName.hashCode());
        result = (result * PRIME) + (this.fullPath == null ? 43 : this.fullPath.hashCode());
        return result;
    }


}
