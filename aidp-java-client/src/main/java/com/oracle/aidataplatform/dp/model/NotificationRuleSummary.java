// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Rule configuration for a list row. Get the complete rule before editing to obtain its version.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=NotificationRuleSummary.Builder.class)

public final class NotificationRuleSummary  {
    @Deprecated
    @java.beans.ConstructorProperties({"key", "dataLakeId", "workspaceKey", "displayName", "ownerUserId", "notificationType", "audienceType", "ruleDefinition", "destinationKeys", "isEnabled", "lifecycleState", "timeCreated", "timeUpdated"})
    public NotificationRuleSummary(String key, String dataLakeId, String workspaceKey, String displayName, String ownerUserId, NotificationRuleNotificationType notificationType, AudienceType audienceType, NotificationRuleDefinition ruleDefinition, java.util.List<String> destinationKeys, Boolean isEnabled, NotificationRule.LifecycleState lifecycleState, java.util.Date timeCreated, java.util.Date timeUpdated) {
        super();
        this.key = key;
        this.dataLakeId = dataLakeId;
        this.workspaceKey = workspaceKey;
        this.displayName = displayName;
        this.ownerUserId = ownerUserId;
        this.notificationType = notificationType;
        this.audienceType = audienceType;
        this.ruleDefinition = ruleDefinition;
        this.destinationKeys = destinationKeys;
        this.isEnabled = isEnabled;
        this.lifecycleState = lifecycleState;
        this.timeCreated = timeCreated;
        this.timeUpdated = timeUpdated;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Server-generated notification rule key.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("key")
private String key;

        /**
         * Server-generated notification rule key.
         * @param key the value to set
         * @return this builder
         **/
        

public Builder key(String key) {
    this.key = key;
    return this;
}
            /**
     * OCID of the data lake containing the rule.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("dataLakeId")
private String dataLakeId;

        /**
         * OCID of the data lake containing the rule.
         * @param dataLakeId the value to set
         * @return this builder
         **/
        

public Builder dataLakeId(String dataLakeId) {
    this.dataLakeId = dataLakeId;
    return this;
}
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
     * Owner identity derived from the authenticated caller at creation.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("ownerUserId")
private String ownerUserId;

        /**
         * Owner identity derived from the authenticated caller at creation.
         * @param ownerUserId the value to set
         * @return this builder
         **/
        

public Builder ownerUserId(String ownerUserId) {
    this.ownerUserId = ownerUserId;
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
     * Server-managed persistence state.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
private NotificationRule.LifecycleState lifecycleState;

        /**
         * Server-managed persistence state.
         * @param lifecycleState the value to set
         * @return this builder
         **/
        

public Builder lifecycleState(NotificationRule.LifecycleState lifecycleState) {
    this.lifecycleState = lifecycleState;
    return this;
}
            /**
     * Creation timestamp in RFC 3339 format.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
private java.util.Date timeCreated;

        /**
         * Creation timestamp in RFC 3339 format.
         * @param timeCreated the value to set
         * @return this builder
         **/
        

public Builder timeCreated(java.util.Date timeCreated) {
    this.timeCreated = timeCreated;
    return this;
}
            /**
     * Last modification timestamp in RFC 3339 format.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
private java.util.Date timeUpdated;

        /**
         * Last modification timestamp in RFC 3339 format.
         * @param timeUpdated the value to set
         * @return this builder
         **/
        

public Builder timeUpdated(java.util.Date timeUpdated) {
    this.timeUpdated = timeUpdated;
    return this;
}


        public NotificationRuleSummary build() {
            NotificationRuleSummary model = new NotificationRuleSummary(this.key
                , this.dataLakeId
                , this.workspaceKey
                , this.displayName
                , this.ownerUserId
                , this.notificationType
                , this.audienceType
                , this.ruleDefinition
                , this.destinationKeys
                , this.isEnabled
                , this.lifecycleState
                , this.timeCreated
                , this.timeUpdated);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NotificationRuleSummary model) {
                this.key(model.getKey());
    this.dataLakeId(model.getDataLakeId());
    this.workspaceKey(model.getWorkspaceKey());
    this.displayName(model.getDisplayName());
    this.ownerUserId(model.getOwnerUserId());
    this.notificationType(model.getNotificationType());
    this.audienceType(model.getAudienceType());
    this.ruleDefinition(model.getRuleDefinition());
    this.destinationKeys(model.getDestinationKeys());
    this.isEnabled(model.getIsEnabled());
    this.lifecycleState(model.getLifecycleState());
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
     * Server-generated notification rule key.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("key")
    private final String key;

        /**
     * Server-generated notification rule key.
     * @return the value
     **/
    
    public String getKey() {
        return key;
    }


        /**
     * OCID of the data lake containing the rule.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("dataLakeId")
    private final String dataLakeId;

        /**
     * OCID of the data lake containing the rule.
     * @return the value
     **/
    
    public String getDataLakeId() {
        return dataLakeId;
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
     * Owner identity derived from the authenticated caller at creation.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("ownerUserId")
    private final String ownerUserId;

        /**
     * Owner identity derived from the authenticated caller at creation.
     * @return the value
     **/
    
    public String getOwnerUserId() {
        return ownerUserId;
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
     * Server-managed persistence state.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
    private final NotificationRule.LifecycleState lifecycleState;

        /**
     * Server-managed persistence state.
     * @return the value
     **/
    
    public NotificationRule.LifecycleState getLifecycleState() {
        return lifecycleState;
    }


        /**
     * Creation timestamp in RFC 3339 format.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
    private final java.util.Date timeCreated;

        /**
     * Creation timestamp in RFC 3339 format.
     * @return the value
     **/
    
    public java.util.Date getTimeCreated() {
        return timeCreated;
    }


        /**
     * Last modification timestamp in RFC 3339 format.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
    private final java.util.Date timeUpdated;

        /**
     * Last modification timestamp in RFC 3339 format.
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
        sb.append("NotificationRuleSummary(");
        sb.append("key=").append(String.valueOf(this.key));
        sb.append(", dataLakeId=").append(String.valueOf(this.dataLakeId));
        sb.append(", workspaceKey=").append(String.valueOf(this.workspaceKey));
        sb.append(", displayName=").append(String.valueOf(this.displayName));
        sb.append(", ownerUserId=").append(String.valueOf(this.ownerUserId));
        sb.append(", notificationType=").append(String.valueOf(this.notificationType));
        sb.append(", audienceType=").append(String.valueOf(this.audienceType));
        sb.append(", ruleDefinition=").append(String.valueOf(this.ruleDefinition));
        sb.append(", destinationKeys=").append(String.valueOf(this.destinationKeys));
        sb.append(", isEnabled=").append(String.valueOf(this.isEnabled));
        sb.append(", lifecycleState=").append(String.valueOf(this.lifecycleState));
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
        if (!(o instanceof NotificationRuleSummary)) {
            return false;
        }

        NotificationRuleSummary other = (NotificationRuleSummary) o;
        return java.util.Objects.equals(this.key, other.key) &&
            java.util.Objects.equals(this.dataLakeId, other.dataLakeId) &&
            java.util.Objects.equals(this.workspaceKey, other.workspaceKey) &&
            java.util.Objects.equals(this.displayName, other.displayName) &&
            java.util.Objects.equals(this.ownerUserId, other.ownerUserId) &&
            java.util.Objects.equals(this.notificationType, other.notificationType) &&
            java.util.Objects.equals(this.audienceType, other.audienceType) &&
            java.util.Objects.equals(this.ruleDefinition, other.ruleDefinition) &&
            java.util.Objects.equals(this.destinationKeys, other.destinationKeys) &&
            java.util.Objects.equals(this.isEnabled, other.isEnabled) &&
            java.util.Objects.equals(this.lifecycleState, other.lifecycleState) &&
            java.util.Objects.equals(this.timeCreated, other.timeCreated) &&
            java.util.Objects.equals(this.timeUpdated, other.timeUpdated);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.key == null ? 43 : this.key.hashCode());
        result = (result * PRIME) + (this.dataLakeId == null ? 43 : this.dataLakeId.hashCode());
        result = (result * PRIME) + (this.workspaceKey == null ? 43 : this.workspaceKey.hashCode());
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result = (result * PRIME) + (this.ownerUserId == null ? 43 : this.ownerUserId.hashCode());
        result = (result * PRIME) + (this.notificationType == null ? 43 : this.notificationType.hashCode());
        result = (result * PRIME) + (this.audienceType == null ? 43 : this.audienceType.hashCode());
        result = (result * PRIME) + (this.ruleDefinition == null ? 43 : this.ruleDefinition.hashCode());
        result = (result * PRIME) + (this.destinationKeys == null ? 43 : this.destinationKeys.hashCode());
        result = (result * PRIME) + (this.isEnabled == null ? 43 : this.isEnabled.hashCode());
        result = (result * PRIME) + (this.lifecycleState == null ? 43 : this.lifecycleState.hashCode());
        result = (result * PRIME) + (this.timeCreated == null ? 43 : this.timeCreated.hashCode());
        result = (result * PRIME) + (this.timeUpdated == null ? 43 : this.timeUpdated.hashCode());
        return result;
    }


}
