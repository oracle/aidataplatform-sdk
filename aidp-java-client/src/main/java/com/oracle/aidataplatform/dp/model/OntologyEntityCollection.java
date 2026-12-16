// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * A page of structured glossary terms and its source revision.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyEntityCollection.Builder.class)

public final class OntologyEntityCollection  {
    @Deprecated
    @java.beans.ConstructorProperties({"nextPage", "context", "revision", "items"})
    public OntologyEntityCollection(String nextPage, Object context, String revision, java.util.List<OntologyEntity> items) {
        super();
        this.nextPage = nextPage;
        this.context = context;
        this.revision = revision;
        this.items = items;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Opaque continuation token. Absent on the final page. Never infer completion from item count.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("nextPage")
private String nextPage;

        /**
         * Opaque continuation token. Absent on the final page. Never infer completion from item count.
         * @param nextPage the value to set
         * @return this builder
         **/
        

public Builder nextPage(String nextPage) {
    this.nextPage = nextPage;
    return this;
}
            /**
     * Glossary authoring context. Contains prefixes (prefix-to-namespace map) and schemes (array of iri, label, namespaces and languages). Empty or multiple namespace/language candidates require explicit authoring choices; namespace is never derived by stripping the scheme identifier.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("context")
private Object context;

        /**
         * Glossary authoring context. Contains prefixes (prefix-to-namespace map) and schemes (array of iri, label, namespaces and languages). Empty or multiple namespace/language candidates require explicit authoring choices; namespace is never derived by stripping the scheme identifier.
         * @param context the value to set
         * @return this builder
         **/
        

public Builder context(Object context) {
    this.context = context;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("revision")
private String revision;



public Builder revision(String revision) {
    this.revision = revision;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("items")
private java.util.List<OntologyEntity> items;



public Builder items(java.util.List<OntologyEntity> items) {
    this.items = items;
    return this;
}


        public OntologyEntityCollection build() {
            OntologyEntityCollection model = new OntologyEntityCollection(this.nextPage
                , this.context
                , this.revision
                , this.items);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyEntityCollection model) {
                this.nextPage(model.getNextPage());
    this.context(model.getContext());
    this.revision(model.getRevision());
    this.items(model.getItems());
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
     * Opaque continuation token. Absent on the final page. Never infer completion from item count.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("nextPage")
    private final String nextPage;

        /**
     * Opaque continuation token. Absent on the final page. Never infer completion from item count.
     * @return the value
     **/
    
    public String getNextPage() {
        return nextPage;
    }


        /**
     * Glossary authoring context. Contains prefixes (prefix-to-namespace map) and schemes (array of iri, label, namespaces and languages). Empty or multiple namespace/language candidates require explicit authoring choices; namespace is never derived by stripping the scheme identifier.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("context")
    private final Object context;

        /**
     * Glossary authoring context. Contains prefixes (prefix-to-namespace map) and schemes (array of iri, label, namespaces and languages). Empty or multiple namespace/language candidates require explicit authoring choices; namespace is never derived by stripping the scheme identifier.
     * @return the value
     **/
    
    public Object getContext() {
        return context;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("revision")
    private final String revision;

    
    public String getRevision() {
        return revision;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("items")
    private final java.util.List<OntologyEntity> items;

    
    public java.util.List<OntologyEntity> getItems() {
        return items;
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
        sb.append("OntologyEntityCollection(");
        sb.append("nextPage=").append(String.valueOf(this.nextPage));
        sb.append(", context=").append(String.valueOf(this.context));
        sb.append(", revision=").append(String.valueOf(this.revision));
        sb.append(", items=").append(String.valueOf(this.items));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OntologyEntityCollection)) {
            return false;
        }

        OntologyEntityCollection other = (OntologyEntityCollection) o;
        return java.util.Objects.equals(this.nextPage, other.nextPage) &&
            java.util.Objects.equals(this.context, other.context) &&
            java.util.Objects.equals(this.revision, other.revision) &&
            java.util.Objects.equals(this.items, other.items);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.nextPage == null ? 43 : this.nextPage.hashCode());
        result = (result * PRIME) + (this.context == null ? 43 : this.context.hashCode());
        result = (result * PRIME) + (this.revision == null ? 43 : this.revision.hashCode());
        result = (result * PRIME) + (this.items == null ? 43 : this.items.hashCode());
        return result;
    }


}
