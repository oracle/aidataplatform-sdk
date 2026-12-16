// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * File source to remove from an ontology project.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=RemoveOntologyProjectSourceFileDetails.Builder.class)

public final class RemoveOntologyProjectSourceFileDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"fileName"})
    public RemoveOntologyProjectSourceFileDetails(String fileName) {
        super();
        this.fileName = fileName;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Uploaded file name matching the registered FILE source config.key.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("fileName")
private String fileName;

        /**
         * Uploaded file name matching the registered FILE source config.key.
         * @param fileName the value to set
         * @return this builder
         **/
        

public Builder fileName(String fileName) {
    this.fileName = fileName;
    return this;
}


        public RemoveOntologyProjectSourceFileDetails build() {
            RemoveOntologyProjectSourceFileDetails model = new RemoveOntologyProjectSourceFileDetails(this.fileName);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(RemoveOntologyProjectSourceFileDetails model) {
                this.fileName(model.getFileName());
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
     * Uploaded file name matching the registered FILE source config.key.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("fileName")
    private final String fileName;

        /**
     * Uploaded file name matching the registered FILE source config.key.
     * @return the value
     **/
    
    public String getFileName() {
        return fileName;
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
        sb.append("RemoveOntologyProjectSourceFileDetails(");
        sb.append("fileName=").append(String.valueOf(this.fileName));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RemoveOntologyProjectSourceFileDetails)) {
            return false;
        }

        RemoveOntologyProjectSourceFileDetails other = (RemoveOntologyProjectSourceFileDetails) o;
        return java.util.Objects.equals(this.fileName, other.fileName);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.fileName == null ? 43 : this.fileName.hashCode());
        return result;
    }


}
