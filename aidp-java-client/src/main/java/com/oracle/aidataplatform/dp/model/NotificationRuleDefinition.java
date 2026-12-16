// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Notification rule configuration. A match requires
* the rule scope and category, at least one resource selector, and at least one action trigger.
* Selected resources must belong to the rule scope and be accessible to the caller.
* This model stores event matching and optional message customization. Producers evaluate job and system conditions and supply runtime event messages; this model does not define metric thresholds or implement evaluation or delivery scheduling.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=NotificationRuleDefinition.Builder.class)

public final class NotificationRuleDefinition  {
    @Deprecated
    @java.beans.ConstructorProperties({"resourceSelectors", "actionTriggers", "messageSettings", "runDurationThresholdMinutes"})
    public NotificationRuleDefinition(java.util.List<NotificationRuleResourceSelector> resourceSelectors, java.util.List<NotificationRuleActionTrigger> actionTriggers, NotificationRuleMessageSettings messageSettings, Integer runDurationThresholdMinutes) {
        super();
        this.resourceSelectors = resourceSelectors;
        this.actionTriggers = actionTriggers;
        this.messageSettings = messageSettings;
        this.runDurationThresholdMinutes = runDurationThresholdMinutes;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Resources and optional child resources selected by the user.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("resourceSelectors")
private java.util.List<NotificationRuleResourceSelector> resourceSelectors;

        /**
         * Resources and optional child resources selected by the user.
         * @param resourceSelectors the value to set
         * @return this builder
         **/
        

public Builder resourceSelectors(java.util.List<NotificationRuleResourceSelector> resourceSelectors) {
    this.resourceSelectors = resourceSelectors;
    return this;
}
            /**
     * Operations and optional statuses that trigger notification delivery.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("actionTriggers")
private java.util.List<NotificationRuleActionTrigger> actionTriggers;

        /**
         * Operations and optional statuses that trigger notification delivery.
         * @param actionTriggers the value to set
         * @return this builder
         **/
        

public Builder actionTriggers(java.util.List<NotificationRuleActionTrigger> actionTriggers) {
    this.actionTriggers = actionTriggers;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("messageSettings")
private NotificationRuleMessageSettings messageSettings;



public Builder messageSettings(NotificationRuleMessageSettings messageSettings) {
    this.messageSettings = messageSettings;
    return this;
}
            /**
     * Minimum runtime in minutes for selected workflow job runs; must be at least 15. Omit for event-based rules.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("runDurationThresholdMinutes")
private Integer runDurationThresholdMinutes;

        /**
         * Minimum runtime in minutes for selected workflow job runs; must be at least 15. Omit for event-based rules.
         * @param runDurationThresholdMinutes the value to set
         * @return this builder
         **/
        

public Builder runDurationThresholdMinutes(Integer runDurationThresholdMinutes) {
    this.runDurationThresholdMinutes = runDurationThresholdMinutes;
    return this;
}


        public NotificationRuleDefinition build() {
            NotificationRuleDefinition model = new NotificationRuleDefinition(this.resourceSelectors
                , this.actionTriggers
                , this.messageSettings
                , this.runDurationThresholdMinutes);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NotificationRuleDefinition model) {
                this.resourceSelectors(model.getResourceSelectors());
    this.actionTriggers(model.getActionTriggers());
    this.messageSettings(model.getMessageSettings());
    this.runDurationThresholdMinutes(model.getRunDurationThresholdMinutes());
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
     * Resources and optional child resources selected by the user.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("resourceSelectors")
    private final java.util.List<NotificationRuleResourceSelector> resourceSelectors;

        /**
     * Resources and optional child resources selected by the user.
     * @return the value
     **/
    
    public java.util.List<NotificationRuleResourceSelector> getResourceSelectors() {
        return resourceSelectors;
    }


        /**
     * Operations and optional statuses that trigger notification delivery.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("actionTriggers")
    private final java.util.List<NotificationRuleActionTrigger> actionTriggers;

        /**
     * Operations and optional statuses that trigger notification delivery.
     * @return the value
     **/
    
    public java.util.List<NotificationRuleActionTrigger> getActionTriggers() {
        return actionTriggers;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("messageSettings")
    private final NotificationRuleMessageSettings messageSettings;

    
    public NotificationRuleMessageSettings getMessageSettings() {
        return messageSettings;
    }


        /**
     * Minimum runtime in minutes for selected workflow job runs; must be at least 15. Omit for event-based rules.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("runDurationThresholdMinutes")
    private final Integer runDurationThresholdMinutes;

        /**
     * Minimum runtime in minutes for selected workflow job runs; must be at least 15. Omit for event-based rules.
     * @return the value
     **/
    
    public Integer getRunDurationThresholdMinutes() {
        return runDurationThresholdMinutes;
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
        sb.append("NotificationRuleDefinition(");
        sb.append("resourceSelectors=").append(String.valueOf(this.resourceSelectors));
        sb.append(", actionTriggers=").append(String.valueOf(this.actionTriggers));
        sb.append(", messageSettings=").append(String.valueOf(this.messageSettings));
        sb.append(", runDurationThresholdMinutes=").append(String.valueOf(this.runDurationThresholdMinutes));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationRuleDefinition)) {
            return false;
        }

        NotificationRuleDefinition other = (NotificationRuleDefinition) o;
        return java.util.Objects.equals(this.resourceSelectors, other.resourceSelectors) &&
            java.util.Objects.equals(this.actionTriggers, other.actionTriggers) &&
            java.util.Objects.equals(this.messageSettings, other.messageSettings) &&
            java.util.Objects.equals(this.runDurationThresholdMinutes, other.runDurationThresholdMinutes);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.resourceSelectors == null ? 43 : this.resourceSelectors.hashCode());
        result = (result * PRIME) + (this.actionTriggers == null ? 43 : this.actionTriggers.hashCode());
        result = (result * PRIME) + (this.messageSettings == null ? 43 : this.messageSettings.hashCode());
        result = (result * PRIME) + (this.runDurationThresholdMinutes == null ? 43 : this.runDurationThresholdMinutes.hashCode());
        return result;
    }


}
