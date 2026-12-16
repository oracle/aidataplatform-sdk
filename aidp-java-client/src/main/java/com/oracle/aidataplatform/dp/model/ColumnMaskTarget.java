// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * The table and named column protected by a column mask.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=ColumnMaskTarget.Builder.class)

public final class ColumnMaskTarget  {
    @Deprecated
    @java.beans.ConstructorProperties({"tableKey", "columnName", "columnType"})
    public ColumnMaskTarget(String tableKey, String columnName, String columnType) {
        super();
        this.tableKey = tableKey;
        this.columnName = columnName;
        this.columnType = columnType;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * The fully qualified table name in the format catalog.schema.table.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("tableKey")
private String tableKey;

        /**
         * The fully qualified table name in the format catalog.schema.table.
         * @param tableKey the value to set
         * @return this builder
         **/
        

public Builder tableKey(String tableKey) {
    this.tableKey = tableKey;
    return this;
}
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
     * The canonical logical type of the protected column.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("columnType")
private String columnType;

        /**
         * The canonical logical type of the protected column.
         * @param columnType the value to set
         * @return this builder
         **/
        

public Builder columnType(String columnType) {
    this.columnType = columnType;
    return this;
}


        public ColumnMaskTarget build() {
            ColumnMaskTarget model = new ColumnMaskTarget(this.tableKey
                , this.columnName
                , this.columnType);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ColumnMaskTarget model) {
                this.tableKey(model.getTableKey());
    this.columnName(model.getColumnName());
    this.columnType(model.getColumnType());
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
     * The fully qualified table name in the format catalog.schema.table.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("tableKey")
    private final String tableKey;

        /**
     * The fully qualified table name in the format catalog.schema.table.
     * @return the value
     **/
    
    public String getTableKey() {
        return tableKey;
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
     * The canonical logical type of the protected column.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("columnType")
    private final String columnType;

        /**
     * The canonical logical type of the protected column.
     * @return the value
     **/
    
    public String getColumnType() {
        return columnType;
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
        sb.append("ColumnMaskTarget(");
        sb.append("tableKey=").append(String.valueOf(this.tableKey));
        sb.append(", columnName=").append(String.valueOf(this.columnName));
        sb.append(", columnType=").append(String.valueOf(this.columnType));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ColumnMaskTarget)) {
            return false;
        }

        ColumnMaskTarget other = (ColumnMaskTarget) o;
        return java.util.Objects.equals(this.tableKey, other.tableKey) &&
            java.util.Objects.equals(this.columnName, other.columnName) &&
            java.util.Objects.equals(this.columnType, other.columnType);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.tableKey == null ? 43 : this.tableKey.hashCode());
        result = (result * PRIME) + (this.columnName == null ? 43 : this.columnName.hashCode());
        result = (result * PRIME) + (this.columnType == null ? 43 : this.columnType.hashCode());
        return result;
    }


}
