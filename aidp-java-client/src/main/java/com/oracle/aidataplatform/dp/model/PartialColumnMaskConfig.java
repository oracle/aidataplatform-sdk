// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Partial masking is supported only for strings and defaults to the * character.
* Source NULL remains NULL. An input with length less than or equal to the retained
* count is fully masked. Preserve length applies to the entire masked result.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=PartialColumnMaskConfig.Builder.class)

public final class PartialColumnMaskConfig  {
    @Deprecated
    @java.beans.ConstructorProperties({"maskCharacter", "retainedCharacterCount", "retainPosition", "isLengthPreserved"})
    public PartialColumnMaskConfig(String maskCharacter, Integer retainedCharacterCount, ColumnMaskRetainPosition retainPosition, Boolean isLengthPreserved) {
        super();
        this.maskCharacter = maskCharacter;
        this.retainedCharacterCount = retainedCharacterCount;
        this.retainPosition = retainPosition;
        this.isLengthPreserved = isLengthPreserved;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * One Unicode character for the hidden string positions; omitted defaults to *.
* Semicolons, control/format characters, and unpaired surrogates are rejected.
* Custom characters are retained by management APIs and require matching
* query-engine support. Responses may omit this field for the default character.
* 
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("maskCharacter")
private String maskCharacter;

        /**
         * One Unicode character for the hidden string positions; omitted defaults to *.
* Semicolons, control/format characters, and unpaired surrogates are rejected.
* Custom characters are retained by management APIs and require matching
* query-engine support. Responses may omit this field for the default character.
* 
         * @param maskCharacter the value to set
         * @return this builder
         **/
        

public Builder maskCharacter(String maskCharacter) {
    this.maskCharacter = maskCharacter;
    return this;
}
            /**
     * The number of characters that remain visible.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("retainedCharacterCount")
private Integer retainedCharacterCount;

        /**
         * The number of characters that remain visible.
         * @param retainedCharacterCount the value to set
         * @return this builder
         **/
        

public Builder retainedCharacterCount(Integer retainedCharacterCount) {
    this.retainedCharacterCount = retainedCharacterCount;
    return this;
}
            /**
     * The side of the value whose characters remain visible.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("retainPosition")
private ColumnMaskRetainPosition retainPosition;

        /**
         * The side of the value whose characters remain visible.
         * @param retainPosition the value to set
         * @return this builder
         **/
        

public Builder retainPosition(ColumnMaskRetainPosition retainPosition) {
    this.retainPosition = retainPosition;
    return this;
}
            /**
     * Whether the partially masked string preserves the source string length.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("isLengthPreserved")
private Boolean isLengthPreserved;

        /**
         * Whether the partially masked string preserves the source string length.
         * @param isLengthPreserved the value to set
         * @return this builder
         **/
        

public Builder isLengthPreserved(Boolean isLengthPreserved) {
    this.isLengthPreserved = isLengthPreserved;
    return this;
}


        public PartialColumnMaskConfig build() {
            PartialColumnMaskConfig model = new PartialColumnMaskConfig(this.maskCharacter
                , this.retainedCharacterCount
                , this.retainPosition
                , this.isLengthPreserved);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(PartialColumnMaskConfig model) {
                this.maskCharacter(model.getMaskCharacter());
    this.retainedCharacterCount(model.getRetainedCharacterCount());
    this.retainPosition(model.getRetainPosition());
    this.isLengthPreserved(model.getIsLengthPreserved());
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
     * One Unicode character for the hidden string positions; omitted defaults to *.
* Semicolons, control/format characters, and unpaired surrogates are rejected.
* Custom characters are retained by management APIs and require matching
* query-engine support. Responses may omit this field for the default character.
* 
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("maskCharacter")
    private final String maskCharacter;

        /**
     * One Unicode character for the hidden string positions; omitted defaults to *.
* Semicolons, control/format characters, and unpaired surrogates are rejected.
* Custom characters are retained by management APIs and require matching
* query-engine support. Responses may omit this field for the default character.
* 
     * @return the value
     **/
    
    public String getMaskCharacter() {
        return maskCharacter;
    }


        /**
     * The number of characters that remain visible.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("retainedCharacterCount")
    private final Integer retainedCharacterCount;

        /**
     * The number of characters that remain visible.
     * @return the value
     **/
    
    public Integer getRetainedCharacterCount() {
        return retainedCharacterCount;
    }

    
        /**
     * The side of the value whose characters remain visible.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("retainPosition")
    private final ColumnMaskRetainPosition retainPosition;

        /**
     * The side of the value whose characters remain visible.
     * @return the value
     **/
    
    public ColumnMaskRetainPosition getRetainPosition() {
        return retainPosition;
    }


        /**
     * Whether the partially masked string preserves the source string length.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("isLengthPreserved")
    private final Boolean isLengthPreserved;

        /**
     * Whether the partially masked string preserves the source string length.
     * @return the value
     **/
    
    public Boolean getIsLengthPreserved() {
        return isLengthPreserved;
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
        sb.append("PartialColumnMaskConfig(");
        sb.append("maskCharacter=").append(String.valueOf(this.maskCharacter));
        sb.append(", retainedCharacterCount=").append(String.valueOf(this.retainedCharacterCount));
        sb.append(", retainPosition=").append(String.valueOf(this.retainPosition));
        sb.append(", isLengthPreserved=").append(String.valueOf(this.isLengthPreserved));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PartialColumnMaskConfig)) {
            return false;
        }

        PartialColumnMaskConfig other = (PartialColumnMaskConfig) o;
        return java.util.Objects.equals(this.maskCharacter, other.maskCharacter) &&
            java.util.Objects.equals(this.retainedCharacterCount, other.retainedCharacterCount) &&
            java.util.Objects.equals(this.retainPosition, other.retainPosition) &&
            java.util.Objects.equals(this.isLengthPreserved, other.isLengthPreserved);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.maskCharacter == null ? 43 : this.maskCharacter.hashCode());
        result = (result * PRIME) + (this.retainedCharacterCount == null ? 43 : this.retainedCharacterCount.hashCode());
        result = (result * PRIME) + (this.retainPosition == null ? 43 : this.retainPosition.hashCode());
        result = (result * PRIME) + (this.isLengthPreserved == null ? 43 : this.isLengthPreserved.hashCode());
        return result;
    }


}
