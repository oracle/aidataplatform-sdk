// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Selects a resource by stable identifier. Selectors are combined with OR.
* Supported parent resource types are WORKSPACE, CATALOG and PRIVATE_NETWORK_PROFILE. LINEAGE_IMPORT selects all
* lineage import/deletion notifications addressed to the rule owner within this AIDP.
* LINEAGE_IMPORT requires a USER RESOURCE rule, must be the only selector, and forbids
* workspaceKey, resourceKey, subresource fields and duration thresholds. Its triggers
* are IMPORT_LINEAGE and DELETE_LINEAGE_IMPORT. For WORKSPACE and CATALOG, resourceKey is required,
* except that a WORKSPACE selector may omit it when the rule has workspaceKey; it then
* selects that workspace. A USER RESOURCE rule for CREATE_WORKSPACE or CREATE_CATALOG may omit
* the parent key to select the owner's creation events, including future resources. This
* requires workspace CREATE or catalog CREATECATALOG permission respectively, and no workspace,
* child selectors or duration threshold. PRIVATE_NETWORK_PROFILE requires instance-admin access
* and a RESOURCE rule without workspace, child selectors or duration threshold. Its key may be
* omitted only for USER rules whose triggers are all CREATE_PRIVATE_NETWORK_PROFILE;
* DELETE_PRIVATE_NETWORK_PROFILE requires an explicit profile key.
* AGENT_FLOW, JOB (or WORKFLOW_JOB), CLUSTER and FOLDER are selected as subresource types
* under WORKSPACE. SCHEMA, TABLE and VOLUME are selected under CATALOG. FOLDER also selects
* folders inside catalog volumes. Workspace FOLDER keys use relative paths such as
* Shared/example1. Catalog FOLDER keys use schema.volume.relative/path, with resourceKey
* identifying the catalog. Only the first two dots separate schema and volume; remaining
* dots belong to the folder path. Folder selections include descendants at slash boundaries and
* reject absolute paths and traversal segments. A CATALOG VOLUME selection may use
* schema.volume to distinguish volumes in different schemas and includes folder operations
* within that volume. These children cannot be selected as parent resource types.
* Names are not identifiers.
* Subresource fields restrict the match to children of the selected resource.
* subResourceKeys requires subResourceType and resourceKey; subResourceType alone
* selects all children of that type under resourceKey.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=NotificationRuleResourceSelector.Builder.class)

public final class NotificationRuleResourceSelector  {
    @Deprecated
    @java.beans.ConstructorProperties({"resourceType", "resourceKey", "resourceName", "subResourceType", "subResourceKeys"})
    public NotificationRuleResourceSelector(String resourceType, String resourceKey, String resourceName, String subResourceType, java.util.List<String> subResourceKeys) {
        super();
        this.resourceType = resourceType;
        this.resourceKey = resourceKey;
        this.resourceName = resourceName;
        this.subResourceType = subResourceType;
        this.subResourceKeys = subResourceKeys;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Parent resource category: WORKSPACE, CATALOG or PRIVATE_NETWORK_PROFILE. WORKSPACE and CATALOG support child filters. LINEAGE_IMPORT retains its owner-scoped instance selection described above.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("resourceType")
private String resourceType;

        /**
         * Parent resource category: WORKSPACE, CATALOG or PRIVATE_NETWORK_PROFILE. WORKSPACE and CATALOG support child filters. LINEAGE_IMPORT retains its owner-scoped instance selection described above.
         * @param resourceType the value to set
         * @return this builder
         **/
        

public Builder resourceType(String resourceType) {
    this.resourceType = resourceType;
    return this;
}
            /**
     * Stable parent resource identifier in the authorized data lake. A WORKSPACE selector may omit this key to use the rule workspaceKey; an explicit key must match it. Keyless USER RESOURCE creation rules follow this selector's permission and scope requirements. Must be absent for LINEAGE_IMPORT.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("resourceKey")
private String resourceKey;

        /**
         * Stable parent resource identifier in the authorized data lake. A WORKSPACE selector may omit this key to use the rule workspaceKey; an explicit key must match it. Keyless USER RESOURCE creation rules follow this selector's permission and scope requirements. Must be absent for LINEAGE_IMPORT.
         * @param resourceKey the value to set
         * @return this builder
         **/
        

public Builder resourceKey(String resourceKey) {
    this.resourceKey = resourceKey;
    return this;
}
            /**
     * Current name of the selected workspace or catalog resolved by the server for responses. Null or omitted when deleted, inaccessible, or unavailable. Not required on create or update, never persisted, and not used for matching. Names of resources selected through subresource filters are not returned.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("resourceName")
private String resourceName;

        /**
         * Current name of the selected workspace or catalog resolved by the server for responses. Null or omitted when deleted, inaccessible, or unavailable. Not required on create or update, never persisted, and not used for matching. Names of resources selected through subresource filters are not returned.
         * @param resourceName the value to set
         * @return this builder
         **/
        

public Builder resourceName(String resourceName) {
    this.resourceName = resourceName;
    return this;
}
            /**
     * Child resource category, such as AGENT_FLOW, JOB, CLUSTER or FOLDER under WORKSPACE, or SCHEMA, TABLE, VOLUME or FOLDER under CATALOG. Requires resourceKey. Catalog folders are scoped through the schema and volume in subResourceKeys.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("subResourceType")
private String subResourceType;

        /**
         * Child resource category, such as AGENT_FLOW, JOB, CLUSTER or FOLDER under WORKSPACE, or SCHEMA, TABLE, VOLUME or FOLDER under CATALOG. Requires resourceKey. Catalog folders are scoped through the schema and volume in subResourceKeys.
         * @param subResourceType the value to set
         * @return this builder
         **/
        

public Builder subResourceType(String subResourceType) {
    this.subResourceType = subResourceType;
    return this;
}
            /**
     * Stable identifiers of selected sub-resources, such as job keys, cluster keys, or table keys;
* names are not identifiers. Workspace folders use relative/path. Catalog folders use
* schema.volume.relative/path; catalog volumes may use schema.volume. Compute SYSTEM rules require explicitly selected CLUSTER keys
* under WORKSPACE. Enabled Compute SYSTEM rules support at most 10 distinct clusters across all selectors. Other rules may omit this list to match all children of subResourceType,
* including children created later.
* 
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("subResourceKeys")
private java.util.List<String> subResourceKeys;

        /**
         * Stable identifiers of selected sub-resources, such as job keys, cluster keys, or table keys;
* names are not identifiers. Workspace folders use relative/path. Catalog folders use
* schema.volume.relative/path; catalog volumes may use schema.volume. Compute SYSTEM rules require explicitly selected CLUSTER keys
* under WORKSPACE. Enabled Compute SYSTEM rules support at most 10 distinct clusters across all selectors. Other rules may omit this list to match all children of subResourceType,
* including children created later.
* 
         * @param subResourceKeys the value to set
         * @return this builder
         **/
        

public Builder subResourceKeys(java.util.List<String> subResourceKeys) {
    this.subResourceKeys = subResourceKeys;
    return this;
}


        public NotificationRuleResourceSelector build() {
            NotificationRuleResourceSelector model = new NotificationRuleResourceSelector(this.resourceType
                , this.resourceKey
                , this.resourceName
                , this.subResourceType
                , this.subResourceKeys);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NotificationRuleResourceSelector model) {
                this.resourceType(model.getResourceType());
    this.resourceKey(model.getResourceKey());
    this.resourceName(model.getResourceName());
    this.subResourceType(model.getSubResourceType());
    this.subResourceKeys(model.getSubResourceKeys());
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
     * Parent resource category: WORKSPACE, CATALOG or PRIVATE_NETWORK_PROFILE. WORKSPACE and CATALOG support child filters. LINEAGE_IMPORT retains its owner-scoped instance selection described above.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("resourceType")
    private final String resourceType;

        /**
     * Parent resource category: WORKSPACE, CATALOG or PRIVATE_NETWORK_PROFILE. WORKSPACE and CATALOG support child filters. LINEAGE_IMPORT retains its owner-scoped instance selection described above.
     * @return the value
     **/
    
    public String getResourceType() {
        return resourceType;
    }


        /**
     * Stable parent resource identifier in the authorized data lake. A WORKSPACE selector may omit this key to use the rule workspaceKey; an explicit key must match it. Keyless USER RESOURCE creation rules follow this selector's permission and scope requirements. Must be absent for LINEAGE_IMPORT.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("resourceKey")
    private final String resourceKey;

        /**
     * Stable parent resource identifier in the authorized data lake. A WORKSPACE selector may omit this key to use the rule workspaceKey; an explicit key must match it. Keyless USER RESOURCE creation rules follow this selector's permission and scope requirements. Must be absent for LINEAGE_IMPORT.
     * @return the value
     **/
    
    public String getResourceKey() {
        return resourceKey;
    }


        /**
     * Current name of the selected workspace or catalog resolved by the server for responses. Null or omitted when deleted, inaccessible, or unavailable. Not required on create or update, never persisted, and not used for matching. Names of resources selected through subresource filters are not returned.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("resourceName")
    private final String resourceName;

        /**
     * Current name of the selected workspace or catalog resolved by the server for responses. Null or omitted when deleted, inaccessible, or unavailable. Not required on create or update, never persisted, and not used for matching. Names of resources selected through subresource filters are not returned.
     * @return the value
     **/
    
    public String getResourceName() {
        return resourceName;
    }


        /**
     * Child resource category, such as AGENT_FLOW, JOB, CLUSTER or FOLDER under WORKSPACE, or SCHEMA, TABLE, VOLUME or FOLDER under CATALOG. Requires resourceKey. Catalog folders are scoped through the schema and volume in subResourceKeys.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("subResourceType")
    private final String subResourceType;

        /**
     * Child resource category, such as AGENT_FLOW, JOB, CLUSTER or FOLDER under WORKSPACE, or SCHEMA, TABLE, VOLUME or FOLDER under CATALOG. Requires resourceKey. Catalog folders are scoped through the schema and volume in subResourceKeys.
     * @return the value
     **/
    
    public String getSubResourceType() {
        return subResourceType;
    }


        /**
     * Stable identifiers of selected sub-resources, such as job keys, cluster keys, or table keys;
* names are not identifiers. Workspace folders use relative/path. Catalog folders use
* schema.volume.relative/path; catalog volumes may use schema.volume. Compute SYSTEM rules require explicitly selected CLUSTER keys
* under WORKSPACE. Enabled Compute SYSTEM rules support at most 10 distinct clusters across all selectors. Other rules may omit this list to match all children of subResourceType,
* including children created later.
* 
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("subResourceKeys")
    private final java.util.List<String> subResourceKeys;

        /**
     * Stable identifiers of selected sub-resources, such as job keys, cluster keys, or table keys;
* names are not identifiers. Workspace folders use relative/path. Catalog folders use
* schema.volume.relative/path; catalog volumes may use schema.volume. Compute SYSTEM rules require explicitly selected CLUSTER keys
* under WORKSPACE. Enabled Compute SYSTEM rules support at most 10 distinct clusters across all selectors. Other rules may omit this list to match all children of subResourceType,
* including children created later.
* 
     * @return the value
     **/
    
    public java.util.List<String> getSubResourceKeys() {
        return subResourceKeys;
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
        sb.append("NotificationRuleResourceSelector(");
        sb.append("resourceType=").append(String.valueOf(this.resourceType));
        sb.append(", resourceKey=").append(String.valueOf(this.resourceKey));
        sb.append(", resourceName=").append(String.valueOf(this.resourceName));
        sb.append(", subResourceType=").append(String.valueOf(this.subResourceType));
        sb.append(", subResourceKeys=").append(String.valueOf(this.subResourceKeys));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationRuleResourceSelector)) {
            return false;
        }

        NotificationRuleResourceSelector other = (NotificationRuleResourceSelector) o;
        return java.util.Objects.equals(this.resourceType, other.resourceType) &&
            java.util.Objects.equals(this.resourceKey, other.resourceKey) &&
            java.util.Objects.equals(this.resourceName, other.resourceName) &&
            java.util.Objects.equals(this.subResourceType, other.subResourceType) &&
            java.util.Objects.equals(this.subResourceKeys, other.subResourceKeys);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.resourceType == null ? 43 : this.resourceType.hashCode());
        result = (result * PRIME) + (this.resourceKey == null ? 43 : this.resourceKey.hashCode());
        result = (result * PRIME) + (this.resourceName == null ? 43 : this.resourceName.hashCode());
        result = (result * PRIME) + (this.subResourceType == null ? 43 : this.subResourceType.hashCode());
        result = (result * PRIME) + (this.subResourceKeys == null ? 43 : this.subResourceKeys.hashCode());
        return result;
    }


}
