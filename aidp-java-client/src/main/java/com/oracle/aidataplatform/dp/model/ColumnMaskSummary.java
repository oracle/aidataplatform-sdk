// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Response-only discovery metadata for a protected table column.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=ColumnMaskSummary.Builder.class)

public final class ColumnMaskSummary  {
    @Deprecated
    @java.beans.ConstructorProperties({"columnName", "maskKey"})
    public ColumnMaskSummary(String columnName, String maskKey) {
        super();
        this.columnName = columnName;
        this.maskKey = maskKey;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * The canonical name of the protected column.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("columnName")
private String columnName;

        /**
         * The canonical name of the protected column.
         * @param columnName the value to set
         * @return this builder
         **/
        

public Builder columnName(String columnName) {
    this.columnName = columnName;
    return this;
}
            /**
     * The opaque, stable mask key used to correlate the lifecycle resource.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("maskKey")
private String maskKey;

        /**
         * The opaque, stable mask key used to correlate the lifecycle resource.
         * @param maskKey the value to set
         * @return this builder
         **/
        

public Builder maskKey(String maskKey) {
    this.maskKey = maskKey;
    return this;
}


        public ColumnMaskSummary build() {
            ColumnMaskSummary model = new ColumnMaskSummary(this.columnName
                , this.maskKey);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ColumnMaskSummary model) {
                this.columnName(model.getColumnName());
    this.maskKey(model.getMaskKey());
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
     * The canonical name of the protected column.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("columnName")
    private final String columnName;

        /**
     * The canonical name of the protected column.
     * @return the value
     **/
    
    public String getColumnName() {
        return columnName;
    }


        /**
     * The opaque, stable mask key used to correlate the lifecycle resource.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("maskKey")
    private final String maskKey;

        /**
     * The opaque, stable mask key used to correlate the lifecycle resource.
     * @return the value
     **/
    
    public String getMaskKey() {
        return maskKey;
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
        sb.append("ColumnMaskSummary(");
        sb.append("columnName=").append(String.valueOf(this.columnName));
        sb.append(", maskKey=").append(String.valueOf(this.maskKey));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ColumnMaskSummary)) {
            return false;
        }

        ColumnMaskSummary other = (ColumnMaskSummary) o;
        return java.util.Objects.equals(this.columnName, other.columnName) &&
            java.util.Objects.equals(this.maskKey, other.maskKey);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.columnName == null ? 43 : this.columnName.hashCode());
        result = (result * PRIME) + (this.maskKey == null ? 43 : this.maskKey.hashCode());
        return result;
    }


}
