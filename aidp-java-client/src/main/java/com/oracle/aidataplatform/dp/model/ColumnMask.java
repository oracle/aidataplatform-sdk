// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * The column-mask definition stored in Ranger. Actor information is recorded in
* API audit events. This response does not report query-engine refresh status.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=ColumnMask.Builder.class)

public final class ColumnMask  {
    @Deprecated
    @java.beans.ConstructorProperties({"key", "displayName", "description", "target", "definition", "authorizationCondition", "version"})
    public ColumnMask(String key, String displayName, String description, ColumnMaskTarget target, MaskDefinition definition, ColumnMaskAuthorizationCondition authorizationCondition, Long version) {
        super();
        this.key = key;
        this.displayName = displayName;
        this.description = description;
        this.target = target;
        this.definition = definition;
        this.authorizationCondition = authorizationCondition;
        this.version = version;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * The opaque, stable mask identity returned by the authoritative policy writer.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("key")
private String key;

        /**
         * The opaque, stable mask identity returned by the authoritative policy writer.
         * @param key the value to set
         * @return this builder
         **/
        

public Builder key(String key) {
    this.key = key;
    return this;
}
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
        
@com.fasterxml.jackson.annotation.JsonProperty("target")
private ColumnMaskTarget target;



public Builder target(ColumnMaskTarget target) {
    this.target = target;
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
            /**
     * The authoritative policy version used for optimistic concurrency.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("version")
private Long version;

        /**
         * The authoritative policy version used for optimistic concurrency.
         * @param version the value to set
         * @return this builder
         **/
        

public Builder version(Long version) {
    this.version = version;
    return this;
}


        public ColumnMask build() {
            ColumnMask model = new ColumnMask(this.key
                , this.displayName
                , this.description
                , this.target
                , this.definition
                , this.authorizationCondition
                , this.version);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ColumnMask model) {
                this.key(model.getKey());
    this.displayName(model.getDisplayName());
    this.description(model.getDescription());
    this.target(model.getTarget());
    this.definition(model.getDefinition());
    this.authorizationCondition(model.getAuthorizationCondition());
    this.version(model.getVersion());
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
     * The opaque, stable mask identity returned by the authoritative policy writer.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("key")
    private final String key;

        /**
     * The opaque, stable mask identity returned by the authoritative policy writer.
     * @return the value
     **/
    
    public String getKey() {
        return key;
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


    
    @com.fasterxml.jackson.annotation.JsonProperty("target")
    private final ColumnMaskTarget target;

    
    public ColumnMaskTarget getTarget() {
        return target;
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


        /**
     * The authoritative policy version used for optimistic concurrency.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("version")
    private final Long version;

        /**
     * The authoritative policy version used for optimistic concurrency.
     * @return the value
     **/
    
    public Long getVersion() {
        return version;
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
        sb.append("ColumnMask(");
        sb.append("key=").append(String.valueOf(this.key));
        sb.append(", displayName=").append(String.valueOf(this.displayName));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(", target=").append(String.valueOf(this.target));
        sb.append(", definition=").append(String.valueOf(this.definition));
        sb.append(", authorizationCondition=").append(String.valueOf(this.authorizationCondition));
        sb.append(", version=").append(String.valueOf(this.version));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ColumnMask)) {
            return false;
        }

        ColumnMask other = (ColumnMask) o;
        return java.util.Objects.equals(this.key, other.key) &&
            java.util.Objects.equals(this.displayName, other.displayName) &&
            java.util.Objects.equals(this.description, other.description) &&
            java.util.Objects.equals(this.target, other.target) &&
            java.util.Objects.equals(this.definition, other.definition) &&
            java.util.Objects.equals(this.authorizationCondition, other.authorizationCondition) &&
            java.util.Objects.equals(this.version, other.version);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.key == null ? 43 : this.key.hashCode());
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.target == null ? 43 : this.target.hashCode());
        result = (result * PRIME) + (this.definition == null ? 43 : this.definition.hashCode());
        result = (result * PRIME) + (this.authorizationCondition == null ? 43 : this.authorizationCondition.hashCode());
        result = (result * PRIME) + (this.version == null ? 43 : this.version.hashCode());
        return result;
    }


}
