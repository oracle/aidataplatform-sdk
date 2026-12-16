// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Roles and identity-provider groups whose members may receive the original value.
* Between 1 and 100 entries are required across both lists combined. Roles must be
* visible to the author. ADMIN permission does not implicitly grant unmask access.
* Membership does not grant table access; the caller must independently have SELECT permission.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=ColumnMaskAuthorizationCondition.Builder.class)

public final class ColumnMaskAuthorizationCondition  {
    @Deprecated
    @java.beans.ConstructorProperties({"allowedRoles", "allowedGroups"})
    public ColumnMaskAuthorizationCondition(java.util.List<String> allowedRoles, java.util.List<String> allowedGroups) {
        super();
        this.allowedRoles = allowedRoles;
        this.allowedGroups = allowedGroups;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * AIDP role keys whose members may receive the original value. Use the key returned
* by the Role APIs, not the displayName label. Each role must be visible to the author.
* 
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("allowedRoles")
private java.util.List<String> allowedRoles;

        /**
         * AIDP role keys whose members may receive the original value. Use the key returned
* by the Role APIs, not the displayName label. Each role must be visible to the author.
* 
         * @param allowedRoles the value to set
         * @return this builder
         **/
        

public Builder allowedRoles(java.util.List<String> allowedRoles) {
    this.allowedRoles = allowedRoles;
    return this;
}
            /**
     * Identity-provider group identifiers whose members may receive the original value.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("allowedGroups")
private java.util.List<String> allowedGroups;

        /**
         * Identity-provider group identifiers whose members may receive the original value.
         * @param allowedGroups the value to set
         * @return this builder
         **/
        

public Builder allowedGroups(java.util.List<String> allowedGroups) {
    this.allowedGroups = allowedGroups;
    return this;
}


        public ColumnMaskAuthorizationCondition build() {
            ColumnMaskAuthorizationCondition model = new ColumnMaskAuthorizationCondition(this.allowedRoles
                , this.allowedGroups);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ColumnMaskAuthorizationCondition model) {
                this.allowedRoles(model.getAllowedRoles());
    this.allowedGroups(model.getAllowedGroups());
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
     * AIDP role keys whose members may receive the original value. Use the key returned
* by the Role APIs, not the displayName label. Each role must be visible to the author.
* 
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("allowedRoles")
    private final java.util.List<String> allowedRoles;

        /**
     * AIDP role keys whose members may receive the original value. Use the key returned
* by the Role APIs, not the displayName label. Each role must be visible to the author.
* 
     * @return the value
     **/
    
    public java.util.List<String> getAllowedRoles() {
        return allowedRoles;
    }


        /**
     * Identity-provider group identifiers whose members may receive the original value.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("allowedGroups")
    private final java.util.List<String> allowedGroups;

        /**
     * Identity-provider group identifiers whose members may receive the original value.
     * @return the value
     **/
    
    public java.util.List<String> getAllowedGroups() {
        return allowedGroups;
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
        sb.append("ColumnMaskAuthorizationCondition(");
        sb.append("allowedRoles=").append(String.valueOf(this.allowedRoles));
        sb.append(", allowedGroups=").append(String.valueOf(this.allowedGroups));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ColumnMaskAuthorizationCondition)) {
            return false;
        }

        ColumnMaskAuthorizationCondition other = (ColumnMaskAuthorizationCondition) o;
        return java.util.Objects.equals(this.allowedRoles, other.allowedRoles) &&
            java.util.Objects.equals(this.allowedGroups, other.allowedGroups);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.allowedRoles == null ? 43 : this.allowedRoles.hashCode());
        result = (result * PRIME) + (this.allowedGroups == null ? 43 : this.allowedGroups.hashCode());
        return result;
    }


}
