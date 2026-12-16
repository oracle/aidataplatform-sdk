// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Text content for an ontology project source file.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyProjectFileContent.Builder.class)

public final class OntologyProjectFileContent  {
    @Deprecated
    @java.beans.ConstructorProperties({"path", "content", "contentType", "etag"})
    public OntologyProjectFileContent(String path, String content, String contentType, String etag) {
        super();
        this.path = path;
        this.content = content;
        this.contentType = contentType;
        this.etag = etag;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
            
@com.fasterxml.jackson.annotation.JsonProperty("path")
private String path;



public Builder path(String path) {
    this.path = path;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("content")
private String content;



public Builder content(String content) {
    this.content = content;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("contentType")
private String contentType;



public Builder contentType(String contentType) {
    this.contentType = contentType;
    return this;
}
            /**
     * Entity tag to send back in If-Match on a conditional write.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("etag")
private String etag;

        /**
         * Entity tag to send back in If-Match on a conditional write.
         * @param etag the value to set
         * @return this builder
         **/
        

public Builder etag(String etag) {
    this.etag = etag;
    return this;
}


        public OntologyProjectFileContent build() {
            OntologyProjectFileContent model = new OntologyProjectFileContent(this.path
                , this.content
                , this.contentType
                , this.etag);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyProjectFileContent model) {
                this.path(model.getPath());
    this.content(model.getContent());
    this.contentType(model.getContentType());
    this.etag(model.getEtag());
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

    


    
    @com.fasterxml.jackson.annotation.JsonProperty("path")
    private final String path;

    
    public String getPath() {
        return path;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("content")
    private final String content;

    
    public String getContent() {
        return content;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("contentType")
    private final String contentType;

    
    public String getContentType() {
        return contentType;
    }


        /**
     * Entity tag to send back in If-Match on a conditional write.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("etag")
    private final String etag;

        /**
     * Entity tag to send back in If-Match on a conditional write.
     * @return the value
     **/
    
    public String getEtag() {
        return etag;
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
        sb.append("OntologyProjectFileContent(");
        sb.append("path=").append(String.valueOf(this.path));
        sb.append(", content=").append(String.valueOf(this.content));
        sb.append(", contentType=").append(String.valueOf(this.contentType));
        sb.append(", etag=").append(String.valueOf(this.etag));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OntologyProjectFileContent)) {
            return false;
        }

        OntologyProjectFileContent other = (OntologyProjectFileContent) o;
        return java.util.Objects.equals(this.path, other.path) &&
            java.util.Objects.equals(this.content, other.content) &&
            java.util.Objects.equals(this.contentType, other.contentType) &&
            java.util.Objects.equals(this.etag, other.etag);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.path == null ? 43 : this.path.hashCode());
        result = (result * PRIME) + (this.content == null ? 43 : this.content.hashCode());
        result = (result * PRIME) + (this.contentType == null ? 43 : this.contentType.hashCode());
        result = (result * PRIME) + (this.etag == null ? 43 : this.etag.hashCode());
        return result;
    }


}
