// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Optional message customization for the rule. Delivery rendering remains server-managed.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=NotificationRuleMessageSettings.Builder.class)

public final class NotificationRuleMessageSettings  {
    @Deprecated
    @java.beans.ConstructorProperties({"customMessage"})
    public NotificationRuleMessageSettings(String customMessage) {
        super();
        this.customMessage = customMessage;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Custom text appended to the standard Email or Slack notification message. An omitted or blank value uses only the standard message. Distinct custom messages from rules matching the same destination are included once. The combined delivery message is limited to 4000 UTF-8 bytes and marked when truncated.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("customMessage")
private String customMessage;

        /**
         * Custom text appended to the standard Email or Slack notification message. An omitted or blank value uses only the standard message. Distinct custom messages from rules matching the same destination are included once. The combined delivery message is limited to 4000 UTF-8 bytes and marked when truncated.
         * @param customMessage the value to set
         * @return this builder
         **/
        

public Builder customMessage(String customMessage) {
    this.customMessage = customMessage;
    return this;
}


        public NotificationRuleMessageSettings build() {
            NotificationRuleMessageSettings model = new NotificationRuleMessageSettings(this.customMessage);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NotificationRuleMessageSettings model) {
                this.customMessage(model.getCustomMessage());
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
     * Custom text appended to the standard Email or Slack notification message. An omitted or blank value uses only the standard message. Distinct custom messages from rules matching the same destination are included once. The combined delivery message is limited to 4000 UTF-8 bytes and marked when truncated.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("customMessage")
    private final String customMessage;

        /**
     * Custom text appended to the standard Email or Slack notification message. An omitted or blank value uses only the standard message. Distinct custom messages from rules matching the same destination are included once. The combined delivery message is limited to 4000 UTF-8 bytes and marked when truncated.
     * @return the value
     **/
    
    public String getCustomMessage() {
        return customMessage;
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
        sb.append("NotificationRuleMessageSettings(");
        sb.append("customMessage=").append(String.valueOf(this.customMessage));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationRuleMessageSettings)) {
            return false;
        }

        NotificationRuleMessageSettings other = (NotificationRuleMessageSettings) o;
        return java.util.Objects.equals(this.customMessage, other.customMessage);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.customMessage == null ? 43 : this.customMessage.hashCode());
        return result;
    }


}
