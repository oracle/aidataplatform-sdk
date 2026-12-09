// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * A2UI output settings for the Chat Trigger (START_NODE). Enabling requires exactly one Chat Trigger. Changes apply after regeneration and redeployment.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=A2uiConfig.Builder.class)

public final class A2uiConfig  {
    @Deprecated
    @java.beans.ConstructorProperties({"isEnabled", "version", "uiDescription"})
    public A2uiConfig(Boolean isEnabled, String version, String uiDescription) {
        super();
        this.isEnabled = isEnabled;
        this.version = version;
        this.uiDescription = uiDescription;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Whether A2UI output is enabled. Omitted or false preserves text output.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("isEnabled")
private Boolean isEnabled;

        /**
         * Whether A2UI output is enabled. Omitted or false preserves text output.
         * @param isEnabled the value to set
         * @return this builder
         **/
        

public Builder isEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
    return this;
}
            /**
     * A2UI protocol version. Omitted defaults to v0.9, the only supported value. Validated before generation.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("version")
private String version;

        /**
         * A2UI protocol version. Omitted defaults to v0.9, the only supported value. Validated before generation.
         * @param version the value to set
         * @return this builder
         **/
        

public Builder version(String version) {
    this.version = version;
    return this;
}
            /**
     * Optional interface description, up to 4000 Unicode code points. Null or blank uses the default interface. Preserved when disabled.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("uiDescription")
private String uiDescription;

        /**
         * Optional interface description, up to 4000 Unicode code points. Null or blank uses the default interface. Preserved when disabled.
         * @param uiDescription the value to set
         * @return this builder
         **/
        

public Builder uiDescription(String uiDescription) {
    this.uiDescription = uiDescription;
    return this;
}


        public A2uiConfig build() {
            A2uiConfig model = new A2uiConfig(this.isEnabled
                , this.version
                , this.uiDescription);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(A2uiConfig model) {
                this.isEnabled(model.getIsEnabled());
    this.version(model.getVersion());
    this.uiDescription(model.getUiDescription());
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
     * Whether A2UI output is enabled. Omitted or false preserves text output.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("isEnabled")
    private final Boolean isEnabled;

        /**
     * Whether A2UI output is enabled. Omitted or false preserves text output.
     * @return the value
     **/
    
    public Boolean getIsEnabled() {
        return isEnabled;
    }


        /**
     * A2UI protocol version. Omitted defaults to v0.9, the only supported value. Validated before generation.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("version")
    private final String version;

        /**
     * A2UI protocol version. Omitted defaults to v0.9, the only supported value. Validated before generation.
     * @return the value
     **/
    
    public String getVersion() {
        return version;
    }


        /**
     * Optional interface description, up to 4000 Unicode code points. Null or blank uses the default interface. Preserved when disabled.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("uiDescription")
    private final String uiDescription;

        /**
     * Optional interface description, up to 4000 Unicode code points. Null or blank uses the default interface. Preserved when disabled.
     * @return the value
     **/
    
    public String getUiDescription() {
        return uiDescription;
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
        sb.append("A2uiConfig(");
        sb.append("isEnabled=").append(String.valueOf(this.isEnabled));
        sb.append(", version=").append(String.valueOf(this.version));
        sb.append(", uiDescription=").append(String.valueOf(this.uiDescription));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof A2uiConfig)) {
            return false;
        }

        A2uiConfig other = (A2uiConfig) o;
        return java.util.Objects.equals(this.isEnabled, other.isEnabled) &&
            java.util.Objects.equals(this.version, other.version) &&
            java.util.Objects.equals(this.uiDescription, other.uiDescription);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.isEnabled == null ? 43 : this.isEnabled.hashCode());
        result = (result * PRIME) + (this.version == null ? 43 : this.version.hashCode());
        result = (result * PRIME) + (this.uiDescription == null ? 43 : this.uiDescription.hashCode());
        return result;
    }


}
