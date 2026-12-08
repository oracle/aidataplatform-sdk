// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Destination summary without email addresses or Slack webhook URLs.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=NotificationDestinationSummary.Builder.class)

public final class NotificationDestinationSummary  {
    @Deprecated
    @java.beans.ConstructorProperties({"key", "displayName", "description", "channelType", "visibilityScope", "workspaceKey", "ownerUserId", "isEnabled", "recipientCount", "isWebhookConfigured", "createdBy", "updatedBy", "version", "timeCreated", "timeUpdated"})
    public NotificationDestinationSummary(String key, String displayName, String description, NotificationDestinationChannelType channelType, NotificationDestinationVisibilityScope visibilityScope, String workspaceKey, String ownerUserId, Boolean isEnabled, Integer recipientCount, Boolean isWebhookConfigured, String createdBy, String updatedBy, Integer version, java.util.Date timeCreated, java.util.Date timeUpdated) {
        super();
        this.key = key;
        this.displayName = displayName;
        this.description = description;
        this.channelType = channelType;
        this.visibilityScope = visibilityScope;
        this.workspaceKey = workspaceKey;
        this.ownerUserId = ownerUserId;
        this.isEnabled = isEnabled;
        this.recipientCount = recipientCount;
        this.isWebhookConfigured = isWebhookConfigured;
        this.createdBy = createdBy;
        this.updatedBy = updatedBy;
        this.version = version;
        this.timeCreated = timeCreated;
        this.timeUpdated = timeUpdated;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Immutable destination key.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("key")
private String key;

        /**
         * Immutable destination key.
         * @param key the value to set
         * @return this builder
         **/
        

public Builder key(String key) {
    this.key = key;
    return this;
}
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
     * Immutable visibility scope.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("visibilityScope")
private NotificationDestinationVisibilityScope visibilityScope;

        /**
         * Immutable visibility scope.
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
            /**
     * Identifier of the authenticated creator who owns the destination, derived by API Handler.
* For IN_APP, this is also the recipient; callers cannot select another user.
* 
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("ownerUserId")
private String ownerUserId;

        /**
         * Identifier of the authenticated creator who owns the destination, derived by API Handler.
* For IN_APP, this is also the recipient; callers cannot select another user.
* 
         * @param ownerUserId the value to set
         * @return this builder
         **/
        

public Builder ownerUserId(String ownerUserId) {
    this.ownerUserId = ownerUserId;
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
            /**
     * Number of Email recipients. Absent for SLACK and IN_APP.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("recipientCount")
private Integer recipientCount;

        /**
         * Number of Email recipients. Absent for SLACK and IN_APP.
         * @param recipientCount the value to set
         * @return this builder
         **/
        

public Builder recipientCount(Integer recipientCount) {
    this.recipientCount = recipientCount;
    return this;
}
            /**
     * Whether a Slack webhook has been configured; not a delivery health check.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("isWebhookConfigured")
private Boolean isWebhookConfigured;

        /**
         * Whether a Slack webhook has been configured; not a delivery health check.
         * @param isWebhookConfigured the value to set
         * @return this builder
         **/
        

public Builder isWebhookConfigured(Boolean isWebhookConfigured) {
    this.isWebhookConfigured = isWebhookConfigured;
    return this;
}
            /**
     * Identifier of the user who created the destination.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("createdBy")
private String createdBy;

        /**
         * Identifier of the user who created the destination.
         * @param createdBy the value to set
         * @return this builder
         **/
        

public Builder createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
}
            /**
     * Identifier of the user who last updated the destination.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("updatedBy")
private String updatedBy;

        /**
         * Identifier of the user who last updated the destination.
         * @param updatedBy the value to set
         * @return this builder
         **/
        

public Builder updatedBy(String updatedBy) {
    this.updatedBy = updatedBy;
    return this;
}
            /**
     * Destination version. Use the ETag response header for conditional requests.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("version")
private Integer version;

        /**
         * Destination version. Use the ETag response header for conditional requests.
         * @param version the value to set
         * @return this builder
         **/
        

public Builder version(Integer version) {
    this.version = version;
    return this;
}
            /**
     * Creation time in RFC 3339 format.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
private java.util.Date timeCreated;

        /**
         * Creation time in RFC 3339 format.
         * @param timeCreated the value to set
         * @return this builder
         **/
        

public Builder timeCreated(java.util.Date timeCreated) {
    this.timeCreated = timeCreated;
    return this;
}
            /**
     * Last update time in RFC 3339 format.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
private java.util.Date timeUpdated;

        /**
         * Last update time in RFC 3339 format.
         * @param timeUpdated the value to set
         * @return this builder
         **/
        

public Builder timeUpdated(java.util.Date timeUpdated) {
    this.timeUpdated = timeUpdated;
    return this;
}


        public NotificationDestinationSummary build() {
            NotificationDestinationSummary model = new NotificationDestinationSummary(this.key
                , this.displayName
                , this.description
                , this.channelType
                , this.visibilityScope
                , this.workspaceKey
                , this.ownerUserId
                , this.isEnabled
                , this.recipientCount
                , this.isWebhookConfigured
                , this.createdBy
                , this.updatedBy
                , this.version
                , this.timeCreated
                , this.timeUpdated);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NotificationDestinationSummary model) {
                this.key(model.getKey());
    this.displayName(model.getDisplayName());
    this.description(model.getDescription());
    this.channelType(model.getChannelType());
    this.visibilityScope(model.getVisibilityScope());
    this.workspaceKey(model.getWorkspaceKey());
    this.ownerUserId(model.getOwnerUserId());
    this.isEnabled(model.getIsEnabled());
    this.recipientCount(model.getRecipientCount());
    this.isWebhookConfigured(model.getIsWebhookConfigured());
    this.createdBy(model.getCreatedBy());
    this.updatedBy(model.getUpdatedBy());
    this.version(model.getVersion());
    this.timeCreated(model.getTimeCreated());
    this.timeUpdated(model.getTimeUpdated());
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
     * Immutable destination key.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("key")
    private final String key;

        /**
     * Immutable destination key.
     * @return the value
     **/
    
    public String getKey() {
        return key;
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
     * Immutable visibility scope.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("visibilityScope")
    private final NotificationDestinationVisibilityScope visibilityScope;

        /**
     * Immutable visibility scope.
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


        /**
     * Identifier of the authenticated creator who owns the destination, derived by API Handler.
* For IN_APP, this is also the recipient; callers cannot select another user.
* 
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("ownerUserId")
    private final String ownerUserId;

        /**
     * Identifier of the authenticated creator who owns the destination, derived by API Handler.
* For IN_APP, this is also the recipient; callers cannot select another user.
* 
     * @return the value
     **/
    
    public String getOwnerUserId() {
        return ownerUserId;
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


        /**
     * Number of Email recipients. Absent for SLACK and IN_APP.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("recipientCount")
    private final Integer recipientCount;

        /**
     * Number of Email recipients. Absent for SLACK and IN_APP.
     * @return the value
     **/
    
    public Integer getRecipientCount() {
        return recipientCount;
    }


        /**
     * Whether a Slack webhook has been configured; not a delivery health check.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("isWebhookConfigured")
    private final Boolean isWebhookConfigured;

        /**
     * Whether a Slack webhook has been configured; not a delivery health check.
     * @return the value
     **/
    
    public Boolean getIsWebhookConfigured() {
        return isWebhookConfigured;
    }


        /**
     * Identifier of the user who created the destination.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("createdBy")
    private final String createdBy;

        /**
     * Identifier of the user who created the destination.
     * @return the value
     **/
    
    public String getCreatedBy() {
        return createdBy;
    }


        /**
     * Identifier of the user who last updated the destination.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("updatedBy")
    private final String updatedBy;

        /**
     * Identifier of the user who last updated the destination.
     * @return the value
     **/
    
    public String getUpdatedBy() {
        return updatedBy;
    }


        /**
     * Destination version. Use the ETag response header for conditional requests.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("version")
    private final Integer version;

        /**
     * Destination version. Use the ETag response header for conditional requests.
     * @return the value
     **/
    
    public Integer getVersion() {
        return version;
    }


        /**
     * Creation time in RFC 3339 format.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
    private final java.util.Date timeCreated;

        /**
     * Creation time in RFC 3339 format.
     * @return the value
     **/
    
    public java.util.Date getTimeCreated() {
        return timeCreated;
    }


        /**
     * Last update time in RFC 3339 format.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
    private final java.util.Date timeUpdated;

        /**
     * Last update time in RFC 3339 format.
     * @return the value
     **/
    
    public java.util.Date getTimeUpdated() {
        return timeUpdated;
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
        sb.append("NotificationDestinationSummary(");
        sb.append("key=").append(String.valueOf(this.key));
        sb.append(", displayName=").append(String.valueOf(this.displayName));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(", channelType=").append(String.valueOf(this.channelType));
        sb.append(", visibilityScope=").append(String.valueOf(this.visibilityScope));
        sb.append(", workspaceKey=").append(String.valueOf(this.workspaceKey));
        sb.append(", ownerUserId=").append(String.valueOf(this.ownerUserId));
        sb.append(", isEnabled=").append(String.valueOf(this.isEnabled));
        sb.append(", recipientCount=").append(String.valueOf(this.recipientCount));
        sb.append(", isWebhookConfigured=").append(String.valueOf(this.isWebhookConfigured));
        sb.append(", createdBy=").append(String.valueOf(this.createdBy));
        sb.append(", updatedBy=").append(String.valueOf(this.updatedBy));
        sb.append(", version=").append(String.valueOf(this.version));
        sb.append(", timeCreated=").append(String.valueOf(this.timeCreated));
        sb.append(", timeUpdated=").append(String.valueOf(this.timeUpdated));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationDestinationSummary)) {
            return false;
        }

        NotificationDestinationSummary other = (NotificationDestinationSummary) o;
        return java.util.Objects.equals(this.key, other.key) &&
            java.util.Objects.equals(this.displayName, other.displayName) &&
            java.util.Objects.equals(this.description, other.description) &&
            java.util.Objects.equals(this.channelType, other.channelType) &&
            java.util.Objects.equals(this.visibilityScope, other.visibilityScope) &&
            java.util.Objects.equals(this.workspaceKey, other.workspaceKey) &&
            java.util.Objects.equals(this.ownerUserId, other.ownerUserId) &&
            java.util.Objects.equals(this.isEnabled, other.isEnabled) &&
            java.util.Objects.equals(this.recipientCount, other.recipientCount) &&
            java.util.Objects.equals(this.isWebhookConfigured, other.isWebhookConfigured) &&
            java.util.Objects.equals(this.createdBy, other.createdBy) &&
            java.util.Objects.equals(this.updatedBy, other.updatedBy) &&
            java.util.Objects.equals(this.version, other.version) &&
            java.util.Objects.equals(this.timeCreated, other.timeCreated) &&
            java.util.Objects.equals(this.timeUpdated, other.timeUpdated);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.key == null ? 43 : this.key.hashCode());
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.channelType == null ? 43 : this.channelType.hashCode());
        result = (result * PRIME) + (this.visibilityScope == null ? 43 : this.visibilityScope.hashCode());
        result = (result * PRIME) + (this.workspaceKey == null ? 43 : this.workspaceKey.hashCode());
        result = (result * PRIME) + (this.ownerUserId == null ? 43 : this.ownerUserId.hashCode());
        result = (result * PRIME) + (this.isEnabled == null ? 43 : this.isEnabled.hashCode());
        result = (result * PRIME) + (this.recipientCount == null ? 43 : this.recipientCount.hashCode());
        result = (result * PRIME) + (this.isWebhookConfigured == null ? 43 : this.isWebhookConfigured.hashCode());
        result = (result * PRIME) + (this.createdBy == null ? 43 : this.createdBy.hashCode());
        result = (result * PRIME) + (this.updatedBy == null ? 43 : this.updatedBy.hashCode());
        result = (result * PRIME) + (this.version == null ? 43 : this.version.hashCode());
        result = (result * PRIME) + (this.timeCreated == null ? 43 : this.timeCreated.hashCode());
        result = (result * PRIME) + (this.timeUpdated == null ? 43 : this.timeUpdated.hashCode());
        return result;
    }


}
