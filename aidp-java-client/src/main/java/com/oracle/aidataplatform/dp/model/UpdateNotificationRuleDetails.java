// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Partial update. Omitted or null mutable fields are unchanged; ruleDefinition and
* destinationKeys replace the complete stored values when supplied. Workspace and ownership are immutable.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=UpdateNotificationRuleDetails.Builder.class)

public final class UpdateNotificationRuleDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"displayName", "description", "notificationType", "audienceType", "ruleDefinition", "destinationKeys", "isEnabled", "version"})
    public UpdateNotificationRuleDetails(String displayName, String description, NotificationRuleNotificationType notificationType, AudienceType audienceType, NotificationRuleDefinition ruleDefinition, java.util.List<String> destinationKeys, Boolean isEnabled, Integer version) {
        super();
        this.displayName = displayName;
        this.description = description;
        this.notificationType = notificationType;
        this.audienceType = audienceType;
        this.ruleDefinition = ruleDefinition;
        this.destinationKeys = destinationKeys;
        this.isEnabled = isEnabled;
        this.version = version;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Nonblank display name, at most 255 UTF-8 bytes.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("displayName")
private String displayName;

        /**
         * Nonblank display name, at most 255 UTF-8 bytes.
         * @param displayName the value to set
         * @return this builder
         **/
        

public Builder displayName(String displayName) {
    this.displayName = displayName;
    return this;
}
            /**
     * Optional description, at most 1000 UTF-8 bytes. An empty string clears it on update.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("description")
private String description;

        /**
         * Optional description, at most 1000 UTF-8 bytes. An empty string clears it on update.
         * @param description the value to set
         * @return this builder
         **/
        

public Builder description(String description) {
    this.description = description;
    return this;
}
            /**
     * Notification category.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("notificationType")
private NotificationRuleNotificationType notificationType;

        /**
         * Notification category.
         * @param notificationType the value to set
         * @return this builder
         **/
        

public Builder notificationType(NotificationRuleNotificationType notificationType) {
    this.notificationType = notificationType;
    return this;
}
            /**
     * Notification audience. ADMIN requires administrative authorization.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("audienceType")
private AudienceType audienceType;

        /**
         * Notification audience. ADMIN requires administrative authorization.
         * @param audienceType the value to set
         * @return this builder
         **/
        

public Builder audienceType(AudienceType audienceType) {
    this.audienceType = audienceType;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("ruleDefinition")
private NotificationRuleDefinition ruleDefinition;



public Builder ruleDefinition(NotificationRuleDefinition ruleDefinition) {
    this.ruleDefinition = ruleDefinition;
    return this;
}
            /**
     * References to configured destinations accessible to the caller under USER, WORKSPACE, or AIDP scope. Empty removes all destinations. Replaced in full on update. A referenced destination cannot be deleted, even when the rule is disabled.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("destinationKeys")
private java.util.List<String> destinationKeys;

        /**
         * References to configured destinations accessible to the caller under USER, WORKSPACE, or AIDP scope. Empty removes all destinations. Replaced in full on update. A referenced destination cannot be deleted, even when the rule is disabled.
         * @param destinationKeys the value to set
         * @return this builder
         **/
        

public Builder destinationKeys(java.util.List<String> destinationKeys) {
    this.destinationKeys = destinationKeys;
    return this;
}
            /**
     * Whether the rule participates in notification matching. Defaults to true on creation.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("isEnabled")
private Boolean isEnabled;

        /**
         * Whether the rule participates in notification matching. Defaults to true on creation.
         * @param isEnabled the value to set
         * @return this builder
         **/
        

public Builder isEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
    return this;
}
            /**
     * Optimistic-locking version. Required in update requests; stale values return 412.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("version")
private Integer version;

        /**
         * Optimistic-locking version. Required in update requests; stale values return 412.
         * @param version the value to set
         * @return this builder
         **/
        

public Builder version(Integer version) {
    this.version = version;
    return this;
}


        public UpdateNotificationRuleDetails build() {
            UpdateNotificationRuleDetails model = new UpdateNotificationRuleDetails(this.displayName
                , this.description
                , this.notificationType
                , this.audienceType
                , this.ruleDefinition
                , this.destinationKeys
                , this.isEnabled
                , this.version);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(UpdateNotificationRuleDetails model) {
                this.displayName(model.getDisplayName());
    this.description(model.getDescription());
    this.notificationType(model.getNotificationType());
    this.audienceType(model.getAudienceType());
    this.ruleDefinition(model.getRuleDefinition());
    this.destinationKeys(model.getDestinationKeys());
    this.isEnabled(model.getIsEnabled());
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
     * Nonblank display name, at most 255 UTF-8 bytes.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("displayName")
    private final String displayName;

        /**
     * Nonblank display name, at most 255 UTF-8 bytes.
     * @return the value
     **/
    
    public String getDisplayName() {
        return displayName;
    }


        /**
     * Optional description, at most 1000 UTF-8 bytes. An empty string clears it on update.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("description")
    private final String description;

        /**
     * Optional description, at most 1000 UTF-8 bytes. An empty string clears it on update.
     * @return the value
     **/
    
    public String getDescription() {
        return description;
    }

    
        /**
     * Notification category.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("notificationType")
    private final NotificationRuleNotificationType notificationType;

        /**
     * Notification category.
     * @return the value
     **/
    
    public NotificationRuleNotificationType getNotificationType() {
        return notificationType;
    }

    
        /**
     * Notification audience. ADMIN requires administrative authorization.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("audienceType")
    private final AudienceType audienceType;

        /**
     * Notification audience. ADMIN requires administrative authorization.
     * @return the value
     **/
    
    public AudienceType getAudienceType() {
        return audienceType;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("ruleDefinition")
    private final NotificationRuleDefinition ruleDefinition;

    
    public NotificationRuleDefinition getRuleDefinition() {
        return ruleDefinition;
    }


        /**
     * References to configured destinations accessible to the caller under USER, WORKSPACE, or AIDP scope. Empty removes all destinations. Replaced in full on update. A referenced destination cannot be deleted, even when the rule is disabled.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("destinationKeys")
    private final java.util.List<String> destinationKeys;

        /**
     * References to configured destinations accessible to the caller under USER, WORKSPACE, or AIDP scope. Empty removes all destinations. Replaced in full on update. A referenced destination cannot be deleted, even when the rule is disabled.
     * @return the value
     **/
    
    public java.util.List<String> getDestinationKeys() {
        return destinationKeys;
    }


        /**
     * Whether the rule participates in notification matching. Defaults to true on creation.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("isEnabled")
    private final Boolean isEnabled;

        /**
     * Whether the rule participates in notification matching. Defaults to true on creation.
     * @return the value
     **/
    
    public Boolean getIsEnabled() {
        return isEnabled;
    }


        /**
     * Optimistic-locking version. Required in update requests; stale values return 412.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("version")
    private final Integer version;

        /**
     * Optimistic-locking version. Required in update requests; stale values return 412.
     * @return the value
     **/
    
    public Integer getVersion() {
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
        sb.append("UpdateNotificationRuleDetails(");
        sb.append("displayName=").append(String.valueOf(this.displayName));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(", notificationType=").append(String.valueOf(this.notificationType));
        sb.append(", audienceType=").append(String.valueOf(this.audienceType));
        sb.append(", ruleDefinition=").append(String.valueOf(this.ruleDefinition));
        sb.append(", destinationKeys=").append(String.valueOf(this.destinationKeys));
        sb.append(", isEnabled=").append(String.valueOf(this.isEnabled));
        sb.append(", version=").append(String.valueOf(this.version));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateNotificationRuleDetails)) {
            return false;
        }

        UpdateNotificationRuleDetails other = (UpdateNotificationRuleDetails) o;
        return java.util.Objects.equals(this.displayName, other.displayName) &&
            java.util.Objects.equals(this.description, other.description) &&
            java.util.Objects.equals(this.notificationType, other.notificationType) &&
            java.util.Objects.equals(this.audienceType, other.audienceType) &&
            java.util.Objects.equals(this.ruleDefinition, other.ruleDefinition) &&
            java.util.Objects.equals(this.destinationKeys, other.destinationKeys) &&
            java.util.Objects.equals(this.isEnabled, other.isEnabled) &&
            java.util.Objects.equals(this.version, other.version);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.notificationType == null ? 43 : this.notificationType.hashCode());
        result = (result * PRIME) + (this.audienceType == null ? 43 : this.audienceType.hashCode());
        result = (result * PRIME) + (this.ruleDefinition == null ? 43 : this.ruleDefinition.hashCode());
        result = (result * PRIME) + (this.destinationKeys == null ? 43 : this.destinationKeys.hashCode());
        result = (result * PRIME) + (this.isEnabled == null ? 43 : this.isEnabled.hashCode());
        result = (result * PRIME) + (this.version == null ? 43 : this.version.hashCode());
        return result;
    }


}
