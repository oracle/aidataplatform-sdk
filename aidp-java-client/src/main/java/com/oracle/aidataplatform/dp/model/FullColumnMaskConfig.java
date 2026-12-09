// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * FULL masks support strings, TINYINT, SMALLINT, INT, INTEGER, BIGINT, FLOAT,
* DOUBLE, DECIMAL(precision,scale), DATE, TIMESTAMP, TIMESTAMP_NTZ, BOOLEAN and BINARY.
* NUMBER columns use the DECIMAL metadata type with its actual precision and scale.
* Decimal precision must be 1 through 38 and scale must be 0 through precision.
* String columns require isLengthPreserved and use maskCharacter; non-string columns
* forbid isLengthPreserved and use replacementValue. Source NULL remains NULL.
* ARRAY, MAP, STRUCT, nested fields, intervals and pattern masks are not supported.
* Matching query-engine support is required before enabling authoring.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=FullColumnMaskConfig.Builder.class)

public final class FullColumnMaskConfig  {
    @Deprecated
    @java.beans.ConstructorProperties({"maskCharacter", "replacementValue", "isLengthPreserved"})
    public FullColumnMaskConfig(String maskCharacter, String replacementValue, Boolean isLengthPreserved) {
        super();
        this.maskCharacter = maskCharacter;
        this.replacementValue = replacementValue;
        this.isLengthPreserved = isLengthPreserved;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * One Unicode character for string masks; omitted defaults to *.
* Semicolons, control/format characters, and unpaired surrogates are rejected.
* The legacy numeric string "0" remains accepted when replacementValue is absent
* or "0". This field is not accepted for DATE, TIMESTAMP, TIMESTAMP_NTZ, BOOLEAN or BINARY.
* Responses may omit this field for the default character.
* 
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("maskCharacter")
private String maskCharacter;

        /**
         * One Unicode character for string masks; omitted defaults to *.
* Semicolons, control/format characters, and unpaired surrogates are rejected.
* The legacy numeric string "0" remains accepted when replacementValue is absent
* or "0". This field is not accepted for DATE, TIMESTAMP, TIMESTAMP_NTZ, BOOLEAN or BINARY.
* Responses may omit this field for the default character.
* 
         * @param maskCharacter the value to set
         * @return this builder
         **/
        

public Builder maskCharacter(String maskCharacter) {
    this.maskCharacter = maskCharacter;
    return this;
}
            /**
     * Complete literal for non-string FULL masks, supplied as a JSON string.
* Required for BINARY; optional for the other supported types.
* Validated against the authoritative column type before saving; never SQL.
* Omission uses numeric 0 (cast to the target type and decimal scale), DATE
* 1900-01-01, TIMESTAMP 1900-01-01T00:00:00.000000Z, TIMESTAMP_NTZ
* 1900-01-01T00:00:00.000000, or BOOLEAN false.
* Integers must fit their target range. DECIMAL must fit precision and scale
* without rounding. FLOAT and DOUBLE must be finite and must not underflow to zero.
* DATE uses YYYY-MM-DD. TIMESTAMP uses YYYY-MM-DDTHH:mm:ss with an explicit Z
* or numeric offset; TIMESTAMP_NTZ uses the same format without an offset.
* Timestamps allow at most six fractional digits. BOOLEAN accepts true or false.
* BINARY encodes the supplied text as UTF-8 bytes, including empty text; hex and
* base64 are not decoded.
* Empty literals for non-binary types, malformed or out-of-range typed literals,
* and JSON null replacements for BINARY are rejected.
* String masks must use maskCharacter instead. Responses may omit numeric zero.
* 
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("replacementValue")
private String replacementValue;

        /**
         * Complete literal for non-string FULL masks, supplied as a JSON string.
* Required for BINARY; optional for the other supported types.
* Validated against the authoritative column type before saving; never SQL.
* Omission uses numeric 0 (cast to the target type and decimal scale), DATE
* 1900-01-01, TIMESTAMP 1900-01-01T00:00:00.000000Z, TIMESTAMP_NTZ
* 1900-01-01T00:00:00.000000, or BOOLEAN false.
* Integers must fit their target range. DECIMAL must fit precision and scale
* without rounding. FLOAT and DOUBLE must be finite and must not underflow to zero.
* DATE uses YYYY-MM-DD. TIMESTAMP uses YYYY-MM-DDTHH:mm:ss with an explicit Z
* or numeric offset; TIMESTAMP_NTZ uses the same format without an offset.
* Timestamps allow at most six fractional digits. BOOLEAN accepts true or false.
* BINARY encodes the supplied text as UTF-8 bytes, including empty text; hex and
* base64 are not decoded.
* Empty literals for non-binary types, malformed or out-of-range typed literals,
* and JSON null replacements for BINARY are rejected.
* String masks must use maskCharacter instead. Responses may omit numeric zero.
* 
         * @param replacementValue the value to set
         * @return this builder
         **/
        

public Builder replacementValue(String replacementValue) {
    this.replacementValue = replacementValue;
    return this;
}
            /**
     * Whether the masked string preserves the source string length.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("isLengthPreserved")
private Boolean isLengthPreserved;

        /**
         * Whether the masked string preserves the source string length.
         * @param isLengthPreserved the value to set
         * @return this builder
         **/
        

public Builder isLengthPreserved(Boolean isLengthPreserved) {
    this.isLengthPreserved = isLengthPreserved;
    return this;
}


        public FullColumnMaskConfig build() {
            FullColumnMaskConfig model = new FullColumnMaskConfig(this.maskCharacter
                , this.replacementValue
                , this.isLengthPreserved);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(FullColumnMaskConfig model) {
                this.maskCharacter(model.getMaskCharacter());
    this.replacementValue(model.getReplacementValue());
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
     * One Unicode character for string masks; omitted defaults to *.
* Semicolons, control/format characters, and unpaired surrogates are rejected.
* The legacy numeric string "0" remains accepted when replacementValue is absent
* or "0". This field is not accepted for DATE, TIMESTAMP, TIMESTAMP_NTZ, BOOLEAN or BINARY.
* Responses may omit this field for the default character.
* 
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("maskCharacter")
    private final String maskCharacter;

        /**
     * One Unicode character for string masks; omitted defaults to *.
* Semicolons, control/format characters, and unpaired surrogates are rejected.
* The legacy numeric string "0" remains accepted when replacementValue is absent
* or "0". This field is not accepted for DATE, TIMESTAMP, TIMESTAMP_NTZ, BOOLEAN or BINARY.
* Responses may omit this field for the default character.
* 
     * @return the value
     **/
    
    public String getMaskCharacter() {
        return maskCharacter;
    }


        /**
     * Complete literal for non-string FULL masks, supplied as a JSON string.
* Required for BINARY; optional for the other supported types.
* Validated against the authoritative column type before saving; never SQL.
* Omission uses numeric 0 (cast to the target type and decimal scale), DATE
* 1900-01-01, TIMESTAMP 1900-01-01T00:00:00.000000Z, TIMESTAMP_NTZ
* 1900-01-01T00:00:00.000000, or BOOLEAN false.
* Integers must fit their target range. DECIMAL must fit precision and scale
* without rounding. FLOAT and DOUBLE must be finite and must not underflow to zero.
* DATE uses YYYY-MM-DD. TIMESTAMP uses YYYY-MM-DDTHH:mm:ss with an explicit Z
* or numeric offset; TIMESTAMP_NTZ uses the same format without an offset.
* Timestamps allow at most six fractional digits. BOOLEAN accepts true or false.
* BINARY encodes the supplied text as UTF-8 bytes, including empty text; hex and
* base64 are not decoded.
* Empty literals for non-binary types, malformed or out-of-range typed literals,
* and JSON null replacements for BINARY are rejected.
* String masks must use maskCharacter instead. Responses may omit numeric zero.
* 
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("replacementValue")
    private final String replacementValue;

        /**
     * Complete literal for non-string FULL masks, supplied as a JSON string.
* Required for BINARY; optional for the other supported types.
* Validated against the authoritative column type before saving; never SQL.
* Omission uses numeric 0 (cast to the target type and decimal scale), DATE
* 1900-01-01, TIMESTAMP 1900-01-01T00:00:00.000000Z, TIMESTAMP_NTZ
* 1900-01-01T00:00:00.000000, or BOOLEAN false.
* Integers must fit their target range. DECIMAL must fit precision and scale
* without rounding. FLOAT and DOUBLE must be finite and must not underflow to zero.
* DATE uses YYYY-MM-DD. TIMESTAMP uses YYYY-MM-DDTHH:mm:ss with an explicit Z
* or numeric offset; TIMESTAMP_NTZ uses the same format without an offset.
* Timestamps allow at most six fractional digits. BOOLEAN accepts true or false.
* BINARY encodes the supplied text as UTF-8 bytes, including empty text; hex and
* base64 are not decoded.
* Empty literals for non-binary types, malformed or out-of-range typed literals,
* and JSON null replacements for BINARY are rejected.
* String masks must use maskCharacter instead. Responses may omit numeric zero.
* 
     * @return the value
     **/
    
    public String getReplacementValue() {
        return replacementValue;
    }


        /**
     * Whether the masked string preserves the source string length.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("isLengthPreserved")
    private final Boolean isLengthPreserved;

        /**
     * Whether the masked string preserves the source string length.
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
        sb.append("FullColumnMaskConfig(");
        sb.append("maskCharacter=").append(String.valueOf(this.maskCharacter));
        sb.append(", replacementValue=").append(String.valueOf(this.replacementValue));
        sb.append(", isLengthPreserved=").append(String.valueOf(this.isLengthPreserved));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FullColumnMaskConfig)) {
            return false;
        }

        FullColumnMaskConfig other = (FullColumnMaskConfig) o;
        return java.util.Objects.equals(this.maskCharacter, other.maskCharacter) &&
            java.util.Objects.equals(this.replacementValue, other.replacementValue) &&
            java.util.Objects.equals(this.isLengthPreserved, other.isLengthPreserved);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.maskCharacter == null ? 43 : this.maskCharacter.hashCode());
        result = (result * PRIME) + (this.replacementValue == null ? 43 : this.replacementValue.hashCode());
        result = (result * PRIME) + (this.isLengthPreserved == null ? 43 : this.isLengthPreserved.hashCode());
        return result;
    }


}
