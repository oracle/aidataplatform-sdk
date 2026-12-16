// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * A closed, versioned Phase One guided-mask definition. {@code FULL} requires exactly
* {@code fullMaskConfig}; {@code PARTIAL} requires exactly {@code partialMaskConfig}. Pattern, regex,
* null, expression, and customer-authored SQL masks are not accepted in Phase One.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=MaskDefinition.Builder.class)

public final class MaskDefinition  {
    @Deprecated
    @java.beans.ConstructorProperties({"schemaVersion", "type", "fullMaskConfig", "partialMaskConfig"})
    public MaskDefinition(String schemaVersion, ColumnMaskType type, FullColumnMaskConfig fullMaskConfig, PartialColumnMaskConfig partialMaskConfig) {
        super();
        this.schemaVersion = schemaVersion;
        this.type = type;
        this.fullMaskConfig = fullMaskConfig;
        this.partialMaskConfig = partialMaskConfig;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * The column-mask definition schema version.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("schemaVersion")
private String schemaVersion;

        /**
         * The column-mask definition schema version.
         * @param schemaVersion the value to set
         * @return this builder
         **/
        

public Builder schemaVersion(String schemaVersion) {
    this.schemaVersion = schemaVersion;
    return this;
}
            /**
     * The guided mask type.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("type")
private ColumnMaskType type;

        /**
         * The guided mask type.
         * @param type the value to set
         * @return this builder
         **/
        

public Builder type(ColumnMaskType type) {
    this.type = type;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("fullMaskConfig")
private FullColumnMaskConfig fullMaskConfig;



public Builder fullMaskConfig(FullColumnMaskConfig fullMaskConfig) {
    this.fullMaskConfig = fullMaskConfig;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("partialMaskConfig")
private PartialColumnMaskConfig partialMaskConfig;



public Builder partialMaskConfig(PartialColumnMaskConfig partialMaskConfig) {
    this.partialMaskConfig = partialMaskConfig;
    return this;
}


        public MaskDefinition build() {
            MaskDefinition model = new MaskDefinition(this.schemaVersion
                , this.type
                , this.fullMaskConfig
                , this.partialMaskConfig);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(MaskDefinition model) {
                this.schemaVersion(model.getSchemaVersion());
    this.type(model.getType());
    this.fullMaskConfig(model.getFullMaskConfig());
    this.partialMaskConfig(model.getPartialMaskConfig());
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
     * The column-mask definition schema version.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("schemaVersion")
    private final String schemaVersion;

        /**
     * The column-mask definition schema version.
     * @return the value
     **/
    
    public String getSchemaVersion() {
        return schemaVersion;
    }

    
        /**
     * The guided mask type.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("type")
    private final ColumnMaskType type;

        /**
     * The guided mask type.
     * @return the value
     **/
    
    public ColumnMaskType getType() {
        return type;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("fullMaskConfig")
    private final FullColumnMaskConfig fullMaskConfig;

    
    public FullColumnMaskConfig getFullMaskConfig() {
        return fullMaskConfig;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("partialMaskConfig")
    private final PartialColumnMaskConfig partialMaskConfig;

    
    public PartialColumnMaskConfig getPartialMaskConfig() {
        return partialMaskConfig;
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
        sb.append("MaskDefinition(");
        sb.append("schemaVersion=").append(String.valueOf(this.schemaVersion));
        sb.append(", type=").append(String.valueOf(this.type));
        sb.append(", fullMaskConfig=").append(String.valueOf(this.fullMaskConfig));
        sb.append(", partialMaskConfig=").append(String.valueOf(this.partialMaskConfig));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaskDefinition)) {
            return false;
        }

        MaskDefinition other = (MaskDefinition) o;
        return java.util.Objects.equals(this.schemaVersion, other.schemaVersion) &&
            java.util.Objects.equals(this.type, other.type) &&
            java.util.Objects.equals(this.fullMaskConfig, other.fullMaskConfig) &&
            java.util.Objects.equals(this.partialMaskConfig, other.partialMaskConfig);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.schemaVersion == null ? 43 : this.schemaVersion.hashCode());
        result = (result * PRIME) + (this.type == null ? 43 : this.type.hashCode());
        result = (result * PRIME) + (this.fullMaskConfig == null ? 43 : this.fullMaskConfig.hashCode());
        result = (result * PRIME) + (this.partialMaskConfig == null ? 43 : this.partialMaskConfig.hashCode());
        return result;
    }


}
