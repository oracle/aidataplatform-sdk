// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Details for a new destination. Channel, visibility scope, and owning workspace cannot
* change after creation. USER is the default scope. IN_APP requires USER scope, an absent
* workspaceKey, and an empty destinationConfig object. Its recipient is the authenticated
* creator; no recipient override is accepted.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=CreateNotificationDestinationDetails.Builder.class)

public final class CreateNotificationDestinationDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"displayName", "description", "channelType", "visibilityScope", "workspaceKey", "destinationConfig", "isEnabled"})
    public CreateNotificationDestinationDetails(String displayName, String description, NotificationDestinationChannelType channelType, NotificationDestinationVisibilityScope visibilityScope, String workspaceKey, NotificationDestinationInputConfig destinationConfig, Boolean isEnabled) {
        super();
        this.displayName = displayName;
        this.description = description;
        this.channelType = channelType;
        this.visibilityScope = visibilityScope;
        this.workspaceKey = workspaceKey;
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
            /**
     * Immutable delivery channel.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("channelType")
private NotificationDestinationChannelType channelType;

        /**
         * Immutable delivery channel.
         * @param channelType the value to set
         * @return this builder
         **/
        

public Builder channelType(NotificationDestinationChannelType channelType) {
    this.channelType = channelType;
    return this;
}
            /**
     * Visibility scope; defaults to USER.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("visibilityScope")
private NotificationDestinationVisibilityScope visibilityScope;

        /**
         * Visibility scope; defaults to USER.
         * @param visibilityScope the value to set
         * @return this builder
         **/
        

public Builder visibilityScope(NotificationDestinationVisibilityScope visibilityScope) {
    this.visibilityScope = visibilityScope;
    return this;
}
            /**
     * Required owning workspace for WORKSPACE scope; must be absent for USER and AIDP.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("workspaceKey")
private String workspaceKey;

        /**
         * Required owning workspace for WORKSPACE scope; must be absent for USER and AIDP.
         * @param workspaceKey the value to set
         * @return this builder
         **/
        

public Builder workspaceKey(String workspaceKey) {
    this.workspaceKey = workspaceKey;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("destinationConfig")
private NotificationDestinationInputConfig destinationConfig;



public Builder destinationConfig(NotificationDestinationInputConfig destinationConfig) {
    this.destinationConfig = destinationConfig;
    return this;
}
            /**
     * Whether ordinary delivery may use the destination; defaults to true.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("isEnabled")
private Boolean isEnabled;

        /**
         * Whether ordinary delivery may use the destination; defaults to true.
         * @param isEnabled the value to set
         * @return this builder
         **/
        

public Builder isEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
    return this;
}


        public CreateNotificationDestinationDetails build() {
            CreateNotificationDestinationDetails model = new CreateNotificationDestinationDetails(this.displayName
                , this.description
                , this.channelType
                , this.visibilityScope
                , this.workspaceKey
                , this.destinationConfig
                , this.isEnabled);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(CreateNotificationDestinationDetails model) {
                this.displayName(model.getDisplayName());
    this.description(model.getDescription());
    this.channelType(model.getChannelType());
    this.visibilityScope(model.getVisibilityScope());
    this.workspaceKey(model.getWorkspaceKey());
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

    
        /**
     * Immutable delivery channel.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("channelType")
    private final NotificationDestinationChannelType channelType;

        /**
     * Immutable delivery channel.
     * @return the value
     **/
    
    public NotificationDestinationChannelType getChannelType() {
        return channelType;
    }

    
        /**
     * Visibility scope; defaults to USER.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("visibilityScope")
    private final NotificationDestinationVisibilityScope visibilityScope;

        /**
     * Visibility scope; defaults to USER.
     * @return the value
     **/
    
    public NotificationDestinationVisibilityScope getVisibilityScope() {
        return visibilityScope;
    }


        /**
     * Required owning workspace for WORKSPACE scope; must be absent for USER and AIDP.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("workspaceKey")
    private final String workspaceKey;

        /**
     * Required owning workspace for WORKSPACE scope; must be absent for USER and AIDP.
     * @return the value
     **/
    
    public String getWorkspaceKey() {
        return workspaceKey;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("destinationConfig")
    private final NotificationDestinationInputConfig destinationConfig;

    
    public NotificationDestinationInputConfig getDestinationConfig() {
        return destinationConfig;
    }


        /**
     * Whether ordinary delivery may use the destination; defaults to true.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("isEnabled")
    private final Boolean isEnabled;

        /**
     * Whether ordinary delivery may use the destination; defaults to true.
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
        sb.append("CreateNotificationDestinationDetails(");
        sb.append("displayName=").append(String.valueOf(this.displayName));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(", channelType=").append(String.valueOf(this.channelType));
        sb.append(", visibilityScope=").append(String.valueOf(this.visibilityScope));
        sb.append(", workspaceKey=").append(String.valueOf(this.workspaceKey));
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
        if (!(o instanceof CreateNotificationDestinationDetails)) {
            return false;
        }

        CreateNotificationDestinationDetails other = (CreateNotificationDestinationDetails) o;
        return java.util.Objects.equals(this.displayName, other.displayName) &&
            java.util.Objects.equals(this.description, other.description) &&
            java.util.Objects.equals(this.channelType, other.channelType) &&
            java.util.Objects.equals(this.visibilityScope, other.visibilityScope) &&
            java.util.Objects.equals(this.workspaceKey, other.workspaceKey) &&
            java.util.Objects.equals(this.destinationConfig, other.destinationConfig) &&
            java.util.Objects.equals(this.isEnabled, other.isEnabled);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.channelType == null ? 43 : this.channelType.hashCode());
        result = (result * PRIME) + (this.visibilityScope == null ? 43 : this.visibilityScope.hashCode());
        result = (result * PRIME) + (this.workspaceKey == null ? 43 : this.workspaceKey.hashCode());
        result = (result * PRIME) + (this.destinationConfig == null ? 43 : this.destinationConfig.hashCode());
        result = (result * PRIME) + (this.isEnabled == null ? 43 : this.isEnabled.hashCode());
        return result;
    }


}
