// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * A prospective Phase One guided mask to validate without reading target-table data.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=ValidateColumnMaskDetails.Builder.class)

public final class ValidateColumnMaskDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"columnName", "definition", "authorizationCondition"})
    public ValidateColumnMaskDetails(String columnName, MaskDefinition definition, ColumnMaskAuthorizationCondition authorizationCondition) {
        super();
        this.columnName = columnName;
        this.definition = definition;
        this.authorizationCondition = authorizationCondition;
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
        
@com.fasterxml.jackson.annotation.JsonProperty("definition")
private MaskDefinition definition;



public Builder definition(MaskDefinition definition) {
    this.definition = definition;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("authorizationCondition")
private ColumnMaskAuthorizationCondition authorizationCondition;



public Builder authorizationCondition(ColumnMaskAuthorizationCondition authorizationCondition) {
    this.authorizationCondition = authorizationCondition;
    return this;
}


        public ValidateColumnMaskDetails build() {
            ValidateColumnMaskDetails model = new ValidateColumnMaskDetails(this.columnName
                , this.definition
                , this.authorizationCondition);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ValidateColumnMaskDetails model) {
                this.columnName(model.getColumnName());
    this.definition(model.getDefinition());
    this.authorizationCondition(model.getAuthorizationCondition());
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


    
    @com.fasterxml.jackson.annotation.JsonProperty("definition")
    private final MaskDefinition definition;

    
    public MaskDefinition getDefinition() {
        return definition;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("authorizationCondition")
    private final ColumnMaskAuthorizationCondition authorizationCondition;

    
    public ColumnMaskAuthorizationCondition getAuthorizationCondition() {
        return authorizationCondition;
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
        sb.append("ValidateColumnMaskDetails(");
        sb.append("columnName=").append(String.valueOf(this.columnName));
        sb.append(", definition=").append(String.valueOf(this.definition));
        sb.append(", authorizationCondition=").append(String.valueOf(this.authorizationCondition));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ValidateColumnMaskDetails)) {
            return false;
        }

        ValidateColumnMaskDetails other = (ValidateColumnMaskDetails) o;
        return java.util.Objects.equals(this.columnName, other.columnName) &&
            java.util.Objects.equals(this.definition, other.definition) &&
            java.util.Objects.equals(this.authorizationCondition, other.authorizationCondition);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.columnName == null ? 43 : this.columnName.hashCode());
        result = (result * PRIME) + (this.definition == null ? 43 : this.definition.hashCode());
        result = (result * PRIME) + (this.authorizationCondition == null ? 43 : this.authorizationCondition.hashCode());
        return result;
    }


}
