// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Business glossary file entry to remove from an ontology project.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=RemoveOntologyProjectBusinessGlossaryFileDetails.Builder.class)

public final class RemoveOntologyProjectBusinessGlossaryFileDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"fileName"})
    public RemoveOntologyProjectBusinessGlossaryFileDetails(String fileName) {
        super();
        this.fileName = fileName;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Uploaded file name matching the registered FILE entry config.key.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("fileName")
private String fileName;

        /**
         * Uploaded file name matching the registered FILE entry config.key.
         * @param fileName the value to set
         * @return this builder
         **/
        

public Builder fileName(String fileName) {
    this.fileName = fileName;
    return this;
}


        public RemoveOntologyProjectBusinessGlossaryFileDetails build() {
            RemoveOntologyProjectBusinessGlossaryFileDetails model = new RemoveOntologyProjectBusinessGlossaryFileDetails(this.fileName);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(RemoveOntologyProjectBusinessGlossaryFileDetails model) {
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
     * Uploaded file name matching the registered FILE entry config.key.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("fileName")
    private final String fileName;

        /**
     * Uploaded file name matching the registered FILE entry config.key.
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
        sb.append("RemoveOntologyProjectBusinessGlossaryFileDetails(");
        sb.append("fileName=").append(String.valueOf(this.fileName));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RemoveOntologyProjectBusinessGlossaryFileDetails)) {
            return false;
        }

        RemoveOntologyProjectBusinessGlossaryFileDetails other = (RemoveOntologyProjectBusinessGlossaryFileDetails) o;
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
