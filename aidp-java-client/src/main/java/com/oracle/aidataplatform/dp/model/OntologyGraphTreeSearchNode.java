// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Lazy-loaded ontology tree node.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyGraphTreeSearchNode.Builder.class)

public final class OntologyGraphTreeSearchNode  {
    @Deprecated
    @java.beans.ConstructorProperties({"uid", "parentUid", "type", "name", "displayName", "target", "subtype", "hasChildren", "contextPath"})
    public OntologyGraphTreeSearchNode(String uid, String parentUid, String type, String name, String displayName, String target, String subtype, Boolean hasChildren, java.util.List<OntologyGraphTreeContextPathItem> contextPath) {
        super();
        this.uid = uid;
        this.parentUid = parentUid;
        this.type = type;
        this.name = name;
        this.displayName = displayName;
        this.target = target;
        this.subtype = subtype;
        this.hasChildren = hasChildren;
        this.contextPath = contextPath;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Stable node identifier used as parentUid on expansion requests. Restriction rows share the class and restriction identifier across distinct targets; combine uid and target to distinguish expanded rows.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("uid")
private String uid;

        /**
         * Stable node identifier used as parentUid on expansion requests. Restriction rows share the class and restriction identifier across distinct targets; combine uid and target to distinguish expanded rows.
         * @param uid the value to set
         * @return this builder
         **/
        

public Builder uid(String uid) {
    this.uid = uid;
    return this;
}
            /**
     * Parent node UID, or null for root ontology nodes.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("parentUid")
private String parentUid;

        /**
         * Parent node UID, or null for root ontology nodes.
         * @param parentUid the value to set
         * @return this builder
         **/
        

public Builder parentUid(String parentUid) {
    this.parentUid = parentUid;
    return this;
}
            /**
     * Node type. Supported values include ontology, class, subclass, relationship, property, constraint, and annotation.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("type")
private String type;

        /**
         * Node type. Supported values include ontology, class, subclass, relationship, property, constraint, and annotation.
         * @param type the value to set
         * @return this builder
         **/
        

public Builder type(String type) {
    this.type = type;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("name")
private String name;



public Builder name(String name) {
    this.name = name;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("displayName")
private String displayName;



public Builder displayName(String displayName) {
    this.displayName = displayName;
    return this;
}
            /**
     * Resolved target as a compact IRI, with full IRI fallback, or Turtle literal. Absent when unresolved.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("target")
private String target;

        /**
         * Resolved target as a compact IRI, with full IRI fallback, or Turtle literal. Absent when unresolved.
         * @param target the value to set
         * @return this builder
         **/
        

public Builder target(String target) {
    this.target = target;
    return this;
}
            /**
     * Restriction rows have subtype restriction; absent for other rows.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("subtype")
private String subtype;

        /**
         * Restriction rows have subtype restriction; absent for other rows.
         * @param subtype the value to set
         * @return this builder
         **/
        

public Builder subtype(String subtype) {
    this.subtype = subtype;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("hasChildren")
private Boolean hasChildren;



public Builder hasChildren(Boolean hasChildren) {
    this.hasChildren = hasChildren;
    return this;
}
            /**
     * Root-to-item context path for this tree node.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("contextPath")
private java.util.List<OntologyGraphTreeContextPathItem> contextPath;

        /**
         * Root-to-item context path for this tree node.
         * @param contextPath the value to set
         * @return this builder
         **/
        

public Builder contextPath(java.util.List<OntologyGraphTreeContextPathItem> contextPath) {
    this.contextPath = contextPath;
    return this;
}


        public OntologyGraphTreeSearchNode build() {
            OntologyGraphTreeSearchNode model = new OntologyGraphTreeSearchNode(this.uid
                , this.parentUid
                , this.type
                , this.name
                , this.displayName
                , this.target
                , this.subtype
                , this.hasChildren
                , this.contextPath);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyGraphTreeSearchNode model) {
                this.uid(model.getUid());
    this.parentUid(model.getParentUid());
    this.type(model.getType());
    this.name(model.getName());
    this.displayName(model.getDisplayName());
    this.target(model.getTarget());
    this.subtype(model.getSubtype());
    this.hasChildren(model.getHasChildren());
    this.contextPath(model.getContextPath());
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
     * Stable node identifier used as parentUid on expansion requests. Restriction rows share the class and restriction identifier across distinct targets; combine uid and target to distinguish expanded rows.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("uid")
    private final String uid;

        /**
     * Stable node identifier used as parentUid on expansion requests. Restriction rows share the class and restriction identifier across distinct targets; combine uid and target to distinguish expanded rows.
     * @return the value
     **/
    
    public String getUid() {
        return uid;
    }


        /**
     * Parent node UID, or null for root ontology nodes.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("parentUid")
    private final String parentUid;

        /**
     * Parent node UID, or null for root ontology nodes.
     * @return the value
     **/
    
    public String getParentUid() {
        return parentUid;
    }


        /**
     * Node type. Supported values include ontology, class, subclass, relationship, property, constraint, and annotation.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("type")
    private final String type;

        /**
     * Node type. Supported values include ontology, class, subclass, relationship, property, constraint, and annotation.
     * @return the value
     **/
    
    public String getType() {
        return type;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("name")
    private final String name;

    
    public String getName() {
        return name;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("displayName")
    private final String displayName;

    
    public String getDisplayName() {
        return displayName;
    }


        /**
     * Resolved target as a compact IRI, with full IRI fallback, or Turtle literal. Absent when unresolved.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("target")
    private final String target;

        /**
     * Resolved target as a compact IRI, with full IRI fallback, or Turtle literal. Absent when unresolved.
     * @return the value
     **/
    
    public String getTarget() {
        return target;
    }


        /**
     * Restriction rows have subtype restriction; absent for other rows.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("subtype")
    private final String subtype;

        /**
     * Restriction rows have subtype restriction; absent for other rows.
     * @return the value
     **/
    
    public String getSubtype() {
        return subtype;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("hasChildren")
    private final Boolean hasChildren;

    
    public Boolean getHasChildren() {
        return hasChildren;
    }


        /**
     * Root-to-item context path for this tree node.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("contextPath")
    private final java.util.List<OntologyGraphTreeContextPathItem> contextPath;

        /**
     * Root-to-item context path for this tree node.
     * @return the value
     **/
    
    public java.util.List<OntologyGraphTreeContextPathItem> getContextPath() {
        return contextPath;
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
        sb.append("OntologyGraphTreeSearchNode(");
        sb.append("uid=").append(String.valueOf(this.uid));
        sb.append(", parentUid=").append(String.valueOf(this.parentUid));
        sb.append(", type=").append(String.valueOf(this.type));
        sb.append(", name=").append(String.valueOf(this.name));
        sb.append(", displayName=").append(String.valueOf(this.displayName));
        sb.append(", target=").append(String.valueOf(this.target));
        sb.append(", subtype=").append(String.valueOf(this.subtype));
        sb.append(", hasChildren=").append(String.valueOf(this.hasChildren));
        sb.append(", contextPath=").append(String.valueOf(this.contextPath));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OntologyGraphTreeSearchNode)) {
            return false;
        }

        OntologyGraphTreeSearchNode other = (OntologyGraphTreeSearchNode) o;
        return java.util.Objects.equals(this.uid, other.uid) &&
            java.util.Objects.equals(this.parentUid, other.parentUid) &&
            java.util.Objects.equals(this.type, other.type) &&
            java.util.Objects.equals(this.name, other.name) &&
            java.util.Objects.equals(this.displayName, other.displayName) &&
            java.util.Objects.equals(this.target, other.target) &&
            java.util.Objects.equals(this.subtype, other.subtype) &&
            java.util.Objects.equals(this.hasChildren, other.hasChildren) &&
            java.util.Objects.equals(this.contextPath, other.contextPath);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.uid == null ? 43 : this.uid.hashCode());
        result = (result * PRIME) + (this.parentUid == null ? 43 : this.parentUid.hashCode());
        result = (result * PRIME) + (this.type == null ? 43 : this.type.hashCode());
        result = (result * PRIME) + (this.name == null ? 43 : this.name.hashCode());
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result = (result * PRIME) + (this.target == null ? 43 : this.target.hashCode());
        result = (result * PRIME) + (this.subtype == null ? 43 : this.subtype.hashCode());
        result = (result * PRIME) + (this.hasChildren == null ? 43 : this.hasChildren.hashCode());
        result = (result * PRIME) + (this.contextPath == null ? 43 : this.contextPath.hashCode());
        return result;
    }


}
