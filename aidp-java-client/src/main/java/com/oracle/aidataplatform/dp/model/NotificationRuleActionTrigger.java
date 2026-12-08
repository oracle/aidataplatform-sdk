// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * An operation and optional statuses that trigger a rule. Triggers are combined with OR.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=NotificationRuleActionTrigger.Builder.class)

public final class NotificationRuleActionTrigger  {
    @Deprecated
    @java.beans.ConstructorProperties({"operationType", "operationStatuses"})
    public NotificationRuleActionTrigger(String operationType, java.util.List<String> operationStatuses) {
        super();
        this.operationType = operationType;
        this.operationStatuses = operationStatuses;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Operation identifier emitted by the notification producer, including SYSTEM for system-generated events. Validated for the selected resource types.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("operationType")
private String operationType;

        /**
         * Operation identifier emitted by the notification producer, including SYSTEM for system-generated events. Validated for the selected resource types.
         * @param operationType the value to set
         * @return this builder
         **/
        

public Builder operationType(String operationType) {
    this.operationType = operationType;
    return this;
}
            /**
     * Matching operation statuses from event metadata, including ERROR or WARNING for SYSTEM events. Omit to match all statuses for the operation.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("operationStatuses")
private java.util.List<String> operationStatuses;

        /**
         * Matching operation statuses from event metadata, including ERROR or WARNING for SYSTEM events. Omit to match all statuses for the operation.
         * @param operationStatuses the value to set
         * @return this builder
         **/
        

public Builder operationStatuses(java.util.List<String> operationStatuses) {
    this.operationStatuses = operationStatuses;
    return this;
}


        public NotificationRuleActionTrigger build() {
            NotificationRuleActionTrigger model = new NotificationRuleActionTrigger(this.operationType
                , this.operationStatuses);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NotificationRuleActionTrigger model) {
                this.operationType(model.getOperationType());
    this.operationStatuses(model.getOperationStatuses());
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
     * Operation identifier emitted by the notification producer, including SYSTEM for system-generated events. Validated for the selected resource types.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("operationType")
    private final String operationType;

        /**
     * Operation identifier emitted by the notification producer, including SYSTEM for system-generated events. Validated for the selected resource types.
     * @return the value
     **/
    
    public String getOperationType() {
        return operationType;
    }


        /**
     * Matching operation statuses from event metadata, including ERROR or WARNING for SYSTEM events. Omit to match all statuses for the operation.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("operationStatuses")
    private final java.util.List<String> operationStatuses;

        /**
     * Matching operation statuses from event metadata, including ERROR or WARNING for SYSTEM events. Omit to match all statuses for the operation.
     * @return the value
     **/
    
    public java.util.List<String> getOperationStatuses() {
        return operationStatuses;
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
        sb.append("NotificationRuleActionTrigger(");
        sb.append("operationType=").append(String.valueOf(this.operationType));
        sb.append(", operationStatuses=").append(String.valueOf(this.operationStatuses));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationRuleActionTrigger)) {
            return false;
        }

        NotificationRuleActionTrigger other = (NotificationRuleActionTrigger) o;
        return java.util.Objects.equals(this.operationType, other.operationType) &&
            java.util.Objects.equals(this.operationStatuses, other.operationStatuses);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.operationType == null ? 43 : this.operationType.hashCode());
        result = (result * PRIME) + (this.operationStatuses == null ? 43 : this.operationStatuses.hashCode());
        return result;
    }


}
