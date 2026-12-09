// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Partial update. Omitted or null optional fields are unchanged. An empty description
* clears it. Supply a nonempty recipient list to replace all Email recipients, or a
* nonempty webhookCredentialKey to replace the Slack credential reference. For IN_APP, destinationConfig may be
* omitted or empty; recipient, scope, and channel cannot be changed.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=UpdateNotificationDestinationDetails.Builder.class)

public final class UpdateNotificationDestinationDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"displayName", "description", "destinationConfig", "isEnabled"})
    public UpdateNotificationDestinationDetails(String displayName, String description, UpdateNotificationDestinationConfig destinationConfig, Boolean isEnabled) {
        super();
        this.displayName = displayName;
        this.description = description;
        this.destinationConfig = destinationConfig;
        this.isEnabled = isEnabled;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * User-visible name; duplicate names are allowed. Maximum 255 UTF-8 bytes.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("displayName")
private String displayName;

        /**
         * User-visible name; duplicate names are allowed. Maximum 255 UTF-8 bytes.
         * @param displayName the value to set
         * @return this builder
         **/
        

public Builder displayName(String displayName) {
    this.displayName = displayName;
    return this;
}
            /**
     * Optional description, limited to 1000 UTF-8 bytes.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("description")
private String description;

        /**
         * Optional description, limited to 1000 UTF-8 bytes.
         * @param description the value to set
         * @return this builder
         **/
        

public Builder description(String description) {
    this.description = description;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("destinationConfig")
private UpdateNotificationDestinationConfig destinationConfig;



public Builder destinationConfig(UpdateNotificationDestinationConfig destinationConfig) {
    this.destinationConfig = destinationConfig;
    return this;
}
            /**
     * Whether ordinary delivery may use this destination.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("isEnabled")
private Boolean isEnabled;

        /**
         * Whether ordinary delivery may use this destination.
         * @param isEnabled the value to set
         * @return this builder
         **/
        

public Builder isEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
    return this;
}


        public UpdateNotificationDestinationDetails build() {
            UpdateNotificationDestinationDetails model = new UpdateNotificationDestinationDetails(this.displayName
                , this.description
                , this.destinationConfig
                , this.isEnabled);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(UpdateNotificationDestinationDetails model) {
                this.displayName(model.getDisplayName());
    this.description(model.getDescription());
    this.destinationConfig(model.getDestinationConfig());
    this.isEnabled(model.getIsEnabled());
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
     * User-visible name; duplicate names are allowed. Maximum 255 UTF-8 bytes.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("displayName")
    private final String displayName;

        /**
     * User-visible name; duplicate names are allowed. Maximum 255 UTF-8 bytes.
     * @return the value
     **/
    
    public String getDisplayName() {
        return displayName;
    }


        /**
     * Optional description, limited to 1000 UTF-8 bytes.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("description")
    private final String description;

        /**
     * Optional description, limited to 1000 UTF-8 bytes.
     * @return the value
     **/
    
    public String getDescription() {
        return description;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("destinationConfig")
    private final UpdateNotificationDestinationConfig destinationConfig;

    
    public UpdateNotificationDestinationConfig getDestinationConfig() {
        return destinationConfig;
    }


        /**
     * Whether ordinary delivery may use this destination.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("isEnabled")
    private final Boolean isEnabled;

        /**
     * Whether ordinary delivery may use this destination.
     * @return the value
     **/
    
    public Boolean getIsEnabled() {
        return isEnabled;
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
        sb.append("UpdateNotificationDestinationDetails(");
        sb.append("displayName=").append(String.valueOf(this.displayName));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(", destinationConfig=").append(String.valueOf(this.destinationConfig));
        sb.append(", isEnabled=").append(String.valueOf(this.isEnabled));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateNotificationDestinationDetails)) {
            return false;
        }

        UpdateNotificationDestinationDetails other = (UpdateNotificationDestinationDetails) o;
        return java.util.Objects.equals(this.displayName, other.displayName) &&
            java.util.Objects.equals(this.description, other.description) &&
            java.util.Objects.equals(this.destinationConfig, other.destinationConfig) &&
            java.util.Objects.equals(this.isEnabled, other.isEnabled);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.destinationConfig == null ? 43 : this.destinationConfig.hashCode());
        result = (result * PRIME) + (this.isEnabled == null ? 43 : this.isEnabled.hashCode());
        return result;
    }


}
