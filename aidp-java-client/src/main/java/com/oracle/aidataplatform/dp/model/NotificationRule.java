// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * A notification rule in a data lake. Ownership and audit identities are assigned by the server.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=NotificationRule.Builder.class)

public final class NotificationRule  {
    @Deprecated
    @java.beans.ConstructorProperties({"key", "dataLakeId", "workspaceKey", "displayName", "description", "ownerUserId", "notificationType", "audienceType", "ruleDefinition", "destinationKeys", "isEnabled", "lifecycleState", "version", "createdBy", "updatedBy", "timeCreated", "timeUpdated"})
    public NotificationRule(String key, String dataLakeId, String workspaceKey, String displayName, String description, String ownerUserId, NotificationRuleNotificationType notificationType, AudienceType audienceType, NotificationRuleDefinition ruleDefinition, java.util.List<String> destinationKeys, Boolean isEnabled, LifecycleState lifecycleState, Integer version, String createdBy, String updatedBy, java.util.Date timeCreated, java.util.Date timeUpdated) {
        super();
        this.key = key;
        this.dataLakeId = dataLakeId;
        this.workspaceKey = workspaceKey;
        this.displayName = displayName;
        this.description = description;
        this.ownerUserId = ownerUserId;
        this.notificationType = notificationType;
        this.audienceType = audienceType;
        this.ruleDefinition = ruleDefinition;
        this.destinationKeys = destinationKeys;
        this.isEnabled = isEnabled;
        this.lifecycleState = lifecycleState;
        this.version = version;
        this.createdBy = createdBy;
        this.updatedBy = updatedBy;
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
     * Server-managed persistence state. Disabled rules remain ACTIVE.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
private LifecycleState lifecycleState;

        /**
         * Server-managed persistence state. Disabled rules remain ACTIVE.
         * @param lifecycleState the value to set
         * @return this builder
         **/
        

public Builder lifecycleState(LifecycleState lifecycleState) {
    this.lifecycleState = lifecycleState;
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
            /**
     * Creating user identity assigned by the server.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("createdBy")
private String createdBy;

        /**
         * Creating user identity assigned by the server.
         * @param createdBy the value to set
         * @return this builder
         **/
        

public Builder createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
}
            /**
     * Last updating user identity assigned by the server.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("updatedBy")
private String updatedBy;

        /**
         * Last updating user identity assigned by the server.
         * @param updatedBy the value to set
         * @return this builder
         **/
        

public Builder updatedBy(String updatedBy) {
    this.updatedBy = updatedBy;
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


        public NotificationRule build() {
            NotificationRule model = new NotificationRule(this.key
                , this.dataLakeId
                , this.workspaceKey
                , this.displayName
                , this.description
                , this.ownerUserId
                , this.notificationType
                , this.audienceType
                , this.ruleDefinition
                , this.destinationKeys
                , this.isEnabled
                , this.lifecycleState
                , this.version
                , this.createdBy
                , this.updatedBy
                , this.timeCreated
                , this.timeUpdated);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NotificationRule model) {
                this.key(model.getKey());
    this.dataLakeId(model.getDataLakeId());
    this.workspaceKey(model.getWorkspaceKey());
    this.displayName(model.getDisplayName());
    this.description(model.getDescription());
    this.ownerUserId(model.getOwnerUserId());
    this.notificationType(model.getNotificationType());
    this.audienceType(model.getAudienceType());
    this.ruleDefinition(model.getRuleDefinition());
    this.destinationKeys(model.getDestinationKeys());
    this.isEnabled(model.getIsEnabled());
    this.lifecycleState(model.getLifecycleState());
    this.version(model.getVersion());
    this.createdBy(model.getCreatedBy());
    this.updatedBy(model.getUpdatedBy());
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
     * Server-managed persistence state. Disabled rules remain ACTIVE.
     **/
    public enum LifecycleState implements com.oracle.bmc.http.internal.BmcEnum {
        Active("ACTIVE"),
        

        /**
         * This value is used if a service returns a value for this enum that is not recognized by this
         * version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(LifecycleState.class);

        private final String value;
        private static java.util.Map<String, LifecycleState> map;

        static {
            map = new java.util.HashMap<>();
            for (LifecycleState v : LifecycleState.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        LifecycleState(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static LifecycleState create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn("Received unknown value '{}' for enum 'LifecycleState', returning UnknownEnumValue", key);
            return UnknownEnumValue;
        }
    };
        /**
     * Server-managed persistence state. Disabled rules remain ACTIVE.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
    private final LifecycleState lifecycleState;

        /**
     * Server-managed persistence state. Disabled rules remain ACTIVE.
     * @return the value
     **/
    
    public LifecycleState getLifecycleState() {
        return lifecycleState;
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


        /**
     * Creating user identity assigned by the server.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("createdBy")
    private final String createdBy;

        /**
     * Creating user identity assigned by the server.
     * @return the value
     **/
    
    public String getCreatedBy() {
        return createdBy;
    }


        /**
     * Last updating user identity assigned by the server.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("updatedBy")
    private final String updatedBy;

        /**
     * Last updating user identity assigned by the server.
     * @return the value
     **/
    
    public String getUpdatedBy() {
        return updatedBy;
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
        sb.append("NotificationRule(");
        sb.append("key=").append(String.valueOf(this.key));
        sb.append(", dataLakeId=").append(String.valueOf(this.dataLakeId));
        sb.append(", workspaceKey=").append(String.valueOf(this.workspaceKey));
        sb.append(", displayName=").append(String.valueOf(this.displayName));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(", ownerUserId=").append(String.valueOf(this.ownerUserId));
        sb.append(", notificationType=").append(String.valueOf(this.notificationType));
        sb.append(", audienceType=").append(String.valueOf(this.audienceType));
        sb.append(", ruleDefinition=").append(String.valueOf(this.ruleDefinition));
        sb.append(", destinationKeys=").append(String.valueOf(this.destinationKeys));
        sb.append(", isEnabled=").append(String.valueOf(this.isEnabled));
        sb.append(", lifecycleState=").append(String.valueOf(this.lifecycleState));
        sb.append(", version=").append(String.valueOf(this.version));
        sb.append(", createdBy=").append(String.valueOf(this.createdBy));
        sb.append(", updatedBy=").append(String.valueOf(this.updatedBy));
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
        if (!(o instanceof NotificationRule)) {
            return false;
        }

        NotificationRule other = (NotificationRule) o;
        return java.util.Objects.equals(this.key, other.key) &&
            java.util.Objects.equals(this.dataLakeId, other.dataLakeId) &&
            java.util.Objects.equals(this.workspaceKey, other.workspaceKey) &&
            java.util.Objects.equals(this.displayName, other.displayName) &&
            java.util.Objects.equals(this.description, other.description) &&
            java.util.Objects.equals(this.ownerUserId, other.ownerUserId) &&
            java.util.Objects.equals(this.notificationType, other.notificationType) &&
            java.util.Objects.equals(this.audienceType, other.audienceType) &&
            java.util.Objects.equals(this.ruleDefinition, other.ruleDefinition) &&
            java.util.Objects.equals(this.destinationKeys, other.destinationKeys) &&
            java.util.Objects.equals(this.isEnabled, other.isEnabled) &&
            java.util.Objects.equals(this.lifecycleState, other.lifecycleState) &&
            java.util.Objects.equals(this.version, other.version) &&
            java.util.Objects.equals(this.createdBy, other.createdBy) &&
            java.util.Objects.equals(this.updatedBy, other.updatedBy) &&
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
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.ownerUserId == null ? 43 : this.ownerUserId.hashCode());
        result = (result * PRIME) + (this.notificationType == null ? 43 : this.notificationType.hashCode());
        result = (result * PRIME) + (this.audienceType == null ? 43 : this.audienceType.hashCode());
        result = (result * PRIME) + (this.ruleDefinition == null ? 43 : this.ruleDefinition.hashCode());
        result = (result * PRIME) + (this.destinationKeys == null ? 43 : this.destinationKeys.hashCode());
        result = (result * PRIME) + (this.isEnabled == null ? 43 : this.isEnabled.hashCode());
        result = (result * PRIME) + (this.lifecycleState == null ? 43 : this.lifecycleState.hashCode());
        result = (result * PRIME) + (this.version == null ? 43 : this.version.hashCode());
        result = (result * PRIME) + (this.createdBy == null ? 43 : this.createdBy.hashCode());
        result = (result * PRIME) + (this.updatedBy == null ? 43 : this.updatedBy.hashCode());
        result = (result * PRIME) + (this.timeCreated == null ? 43 : this.timeCreated.hashCode());
        result = (result * PRIME) + (this.timeUpdated == null ? 43 : this.timeUpdated.hashCode());
        return result;
    }


}
