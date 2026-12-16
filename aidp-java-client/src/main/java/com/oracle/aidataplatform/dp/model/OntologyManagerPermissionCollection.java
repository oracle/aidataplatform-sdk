// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Direct permission grants on an Ontology Manager scope.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyManagerPermissionCollection.Builder.class)

public final class OntologyManagerPermissionCollection  {
    @Deprecated
    @java.beans.ConstructorProperties({"effectivePermission", "permissions", "d"})
    public OntologyManagerPermissionCollection(EffectivePermission effectivePermission, OntologyManagerReadPermissions permissions, java.util.Map<String, String> d) {
        super();
        this.effectivePermission = effectivePermission;
        this.permissions = permissions;
        this.d = d;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Strongest effective permission for the authenticated caller on this scope, including group, role, inherited, and instance platform administrator access. Workspace administration alone does not grant ontology access. Returned by permission GET operations; omitted by older services. Clients must disable mutations when this value is absent.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("effectivePermission")
private EffectivePermission effectivePermission;

        /**
         * Strongest effective permission for the authenticated caller on this scope, including group, role, inherited, and instance platform administrator access. Workspace administration alone does not grant ontology access. Returned by permission GET operations; omitted by older services. Clients must disable mutations when this value is absent.
         * @param effectivePermission the value to set
         * @return this builder
         **/
        

public Builder effectivePermission(EffectivePermission effectivePermission) {
    this.effectivePermission = effectivePermission;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("permissions")
private OntologyManagerReadPermissions permissions;



public Builder permissions(OntologyManagerReadPermissions permissions) {
    this.permissions = permissions;
    return this;
}
            /**
     * One-based display-name map referenced by each grant's d field. Indices are deterministic only within this response.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("d")
private java.util.Map<String, String> d;

        /**
         * One-based display-name map referenced by each grant's d field. Indices are deterministic only within this response.
         * @param d the value to set
         * @return this builder
         **/
        

public Builder d(java.util.Map<String, String> d) {
    this.d = d;
    return this;
}


        public OntologyManagerPermissionCollection build() {
            OntologyManagerPermissionCollection model = new OntologyManagerPermissionCollection(this.effectivePermission
                , this.permissions
                , this.d);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyManagerPermissionCollection model) {
                this.effectivePermission(model.getEffectivePermission());
    this.permissions(model.getPermissions());
    this.d(model.getD());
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
     * Strongest effective permission for the authenticated caller on this scope, including group, role, inherited, and instance platform administrator access. Workspace administration alone does not grant ontology access. Returned by permission GET operations; omitted by older services. Clients must disable mutations when this value is absent.
     **/
    public enum EffectivePermission implements com.oracle.bmc.http.internal.BmcEnum {
        Read("READ"),
        Use("USE"),
        Manage("MANAGE"),
        Admin("ADMIN"),
        ;

        

        private final String value;
        private static java.util.Map<String, EffectivePermission> map;

        static {
            map = new java.util.HashMap<>();
            for (EffectivePermission v : EffectivePermission.values()) {
                    map.put(v.getValue(), v);
                
            }
        }

        EffectivePermission(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static EffectivePermission create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            throw new IllegalArgumentException("Invalid EffectivePermission: " + key);
        }
    };
        /**
     * Strongest effective permission for the authenticated caller on this scope, including group, role, inherited, and instance platform administrator access. Workspace administration alone does not grant ontology access. Returned by permission GET operations; omitted by older services. Clients must disable mutations when this value is absent.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("effectivePermission")
    private final EffectivePermission effectivePermission;

        /**
     * Strongest effective permission for the authenticated caller on this scope, including group, role, inherited, and instance platform administrator access. Workspace administration alone does not grant ontology access. Returned by permission GET operations; omitted by older services. Clients must disable mutations when this value is absent.
     * @return the value
     **/
    
    public EffectivePermission getEffectivePermission() {
        return effectivePermission;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("permissions")
    private final OntologyManagerReadPermissions permissions;

    
    public OntologyManagerReadPermissions getPermissions() {
        return permissions;
    }


        /**
     * One-based display-name map referenced by each grant's d field. Indices are deterministic only within this response.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("d")
    private final java.util.Map<String, String> d;

        /**
     * One-based display-name map referenced by each grant's d field. Indices are deterministic only within this response.
     * @return the value
     **/
    
    public java.util.Map<String, String> getD() {
        return d;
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
        sb.append("OntologyManagerPermissionCollection(");
        sb.append("effectivePermission=").append(String.valueOf(this.effectivePermission));
        sb.append(", permissions=").append(String.valueOf(this.permissions));
        sb.append(", d=").append(String.valueOf(this.d));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OntologyManagerPermissionCollection)) {
            return false;
        }

        OntologyManagerPermissionCollection other = (OntologyManagerPermissionCollection) o;
        return java.util.Objects.equals(this.effectivePermission, other.effectivePermission) &&
            java.util.Objects.equals(this.permissions, other.permissions) &&
            java.util.Objects.equals(this.d, other.d);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.effectivePermission == null ? 43 : this.effectivePermission.hashCode());
        result = (result * PRIME) + (this.permissions == null ? 43 : this.permissions.hashCode());
        result = (result * PRIME) + (this.d == null ? 43 : this.d.hashCode());
        return result;
    }


}
