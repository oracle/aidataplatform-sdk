// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Details used to create a Phase One column mask on a managed or external Standard Catalog table.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=CreateColumnMaskDetails.Builder.class)

public final class CreateColumnMaskDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"displayName", "description", "columnName", "definition", "authorizationCondition"})
    public CreateColumnMaskDetails(String displayName, String description, String columnName, MaskDefinition definition, ColumnMaskAuthorizationCondition authorizationCondition) {
        super();
        this.displayName = displayName;
        this.description = description;
        this.columnName = columnName;
        this.definition = definition;
        this.authorizationCondition = authorizationCondition;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * A user-friendly name for the column mask.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("displayName")
private String displayName;

        /**
         * A user-friendly name for the column mask.
         * @param displayName the value to set
         * @return this builder
         **/
        

public Builder displayName(String displayName) {
    this.displayName = displayName;
    return this;
}
            /**
     * The purpose of the column mask.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("description")
private String description;

        /**
         * The purpose of the column mask.
         * @param description the value to set
         * @return this builder
         **/
        

public Builder description(String description) {
    this.description = description;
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


        public CreateColumnMaskDetails build() {
            CreateColumnMaskDetails model = new CreateColumnMaskDetails(this.displayName
                , this.description
                , this.columnName
                , this.definition
                , this.authorizationCondition);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(CreateColumnMaskDetails model) {
                this.displayName(model.getDisplayName());
    this.description(model.getDescription());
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
     * A user-friendly name for the column mask.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("displayName")
    private final String displayName;

        /**
     * A user-friendly name for the column mask.
     * @return the value
     **/
    
    public String getDisplayName() {
        return displayName;
    }


        /**
     * The purpose of the column mask.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("description")
    private final String description;

        /**
     * The purpose of the column mask.
     * @return the value
     **/
    
    public String getDescription() {
        return description;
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
        sb.append("CreateColumnMaskDetails(");
        sb.append("displayName=").append(String.valueOf(this.displayName));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(", columnName=").append(String.valueOf(this.columnName));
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
        if (!(o instanceof CreateColumnMaskDetails)) {
            return false;
        }

        CreateColumnMaskDetails other = (CreateColumnMaskDetails) o;
        return java.util.Objects.equals(this.displayName, other.displayName) &&
            java.util.Objects.equals(this.description, other.description) &&
            java.util.Objects.equals(this.columnName, other.columnName) &&
            java.util.Objects.equals(this.definition, other.definition) &&
            java.util.Objects.equals(this.authorizationCondition, other.authorizationCondition);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.columnName == null ? 43 : this.columnName.hashCode());
        result = (result * PRIME) + (this.definition == null ? 43 : this.definition.hashCode());
        result = (result * PRIME) + (this.authorizationCondition == null ? 43 : this.authorizationCondition.hashCode());
        return result;
    }


}
