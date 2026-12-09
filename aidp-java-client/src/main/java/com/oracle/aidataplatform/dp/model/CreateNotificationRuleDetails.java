// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Configuration for a new notification rule. Caller identity supplies ownership and audit fields.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=CreateNotificationRuleDetails.Builder.class)

public final class CreateNotificationRuleDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"workspaceKey", "displayName", "description", "notificationType", "audienceType", "ruleDefinition", "destinationKeys", "isEnabled"})
    public CreateNotificationRuleDetails(String workspaceKey, String displayName, String description, NotificationRuleNotificationType notificationType, AudienceType audienceType, NotificationRuleDefinition ruleDefinition, java.util.List<String> destinationKeys, Boolean isEnabled) {
        super();
        this.workspaceKey = workspaceKey;
        this.displayName = displayName;
        this.description = description;
        this.notificationType = notificationType;
        this.audienceType = audienceType;
        this.ruleDefinition = ruleDefinition;
        this.destinationKeys = destinationKeys;
        this.isEnabled = isEnabled;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Workspace scope. Omitted or null for data-lake-wide scope. Immutable after creation.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("workspaceKey")
private String workspaceKey;

        /**
         * Workspace scope. Omitted or null for data-lake-wide scope. Immutable after creation.
         * @param workspaceKey the value to set
         * @return this builder
         **/
        

public Builder workspaceKey(String workspaceKey) {
    this.workspaceKey = workspaceKey;
    return this;
}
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


        public CreateNotificationRuleDetails build() {
            CreateNotificationRuleDetails model = new CreateNotificationRuleDetails(this.workspaceKey
                , this.displayName
                , this.description
                , this.notificationType
                , this.audienceType
                , this.ruleDefinition
                , this.destinationKeys
                , this.isEnabled);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(CreateNotificationRuleDetails model) {
                this.workspaceKey(model.getWorkspaceKey());
    this.displayName(model.getDisplayName());
    this.description(model.getDescription());
    this.notificationType(model.getNotificationType());
    this.audienceType(model.getAudienceType());
    this.ruleDefinition(model.getRuleDefinition());
    this.destinationKeys(model.getDestinationKeys());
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
     * Workspace scope. Omitted or null for data-lake-wide scope. Immutable after creation.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("workspaceKey")
    private final String workspaceKey;

        /**
     * Workspace scope. Omitted or null for data-lake-wide scope. Immutable after creation.
     * @return the value
     **/
    
    public String getWorkspaceKey() {
        return workspaceKey;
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
        sb.append("CreateNotificationRuleDetails(");
        sb.append("workspaceKey=").append(String.valueOf(this.workspaceKey));
        sb.append(", displayName=").append(String.valueOf(this.displayName));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(", notificationType=").append(String.valueOf(this.notificationType));
        sb.append(", audienceType=").append(String.valueOf(this.audienceType));
        sb.append(", ruleDefinition=").append(String.valueOf(this.ruleDefinition));
        sb.append(", destinationKeys=").append(String.valueOf(this.destinationKeys));
        sb.append(", isEnabled=").append(String.valueOf(this.isEnabled));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CreateNotificationRuleDetails)) {
            return false;
        }

        CreateNotificationRuleDetails other = (CreateNotificationRuleDetails) o;
        return java.util.Objects.equals(this.workspaceKey, other.workspaceKey) &&
            java.util.Objects.equals(this.displayName, other.displayName) &&
            java.util.Objects.equals(this.description, other.description) &&
            java.util.Objects.equals(this.notificationType, other.notificationType) &&
            java.util.Objects.equals(this.audienceType, other.audienceType) &&
            java.util.Objects.equals(this.ruleDefinition, other.ruleDefinition) &&
            java.util.Objects.equals(this.destinationKeys, other.destinationKeys) &&
            java.util.Objects.equals(this.isEnabled, other.isEnabled);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.workspaceKey == null ? 43 : this.workspaceKey.hashCode());
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.notificationType == null ? 43 : this.notificationType.hashCode());
        result = (result * PRIME) + (this.audienceType == null ? 43 : this.audienceType.hashCode());
        result = (result * PRIME) + (this.ruleDefinition == null ? 43 : this.ruleDefinition.hashCode());
        result = (result * PRIME) + (this.destinationKeys == null ? 43 : this.destinationKeys.hashCode());
        result = (result * PRIME) + (this.isEnabled == null ? 43 : this.isEnabled.hashCode());
        return result;
    }


}
