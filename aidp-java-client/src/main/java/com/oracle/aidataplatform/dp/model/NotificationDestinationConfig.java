// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Configuration returned for a destination. EMAIL contains emailAddresses. SLACK contains
* only isWebhookConfigured and never includes the webhook URL. IN_APP returns an empty
* object {}; emailAddresses and isWebhookConfigured are absent.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=NotificationDestinationConfig.Builder.class)

public final class NotificationDestinationConfig  {
    @Deprecated
    @java.beans.ConstructorProperties({"emailAddresses", "isWebhookConfigured"})
    public NotificationDestinationConfig(java.util.List<String> emailAddresses, Boolean isWebhookConfigured) {
        super();
        this.emailAddresses = emailAddresses;
        this.isWebhookConfigured = isWebhookConfigured;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Email recipient addresses. Supply at least one syntactically valid address.
* Leading and trailing whitespace is removed, along with exact duplicates.
* Supplying this field on update replaces the complete recipient list.
* 
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("emailAddresses")
private java.util.List<String> emailAddresses;

        /**
         * Email recipient addresses. Supply at least one syntactically valid address.
* Leading and trailing whitespace is removed, along with exact duplicates.
* Supplying this field on update replaces the complete recipient list.
* 
         * @param emailAddresses the value to set
         * @return this builder
         **/
        

public Builder emailAddresses(java.util.List<String> emailAddresses) {
    this.emailAddresses = emailAddresses;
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


        public NotificationDestinationConfig build() {
            NotificationDestinationConfig model = new NotificationDestinationConfig(this.emailAddresses
                , this.isWebhookConfigured);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NotificationDestinationConfig model) {
                this.emailAddresses(model.getEmailAddresses());
    this.isWebhookConfigured(model.getIsWebhookConfigured());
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
     * Email recipient addresses. Supply at least one syntactically valid address.
* Leading and trailing whitespace is removed, along with exact duplicates.
* Supplying this field on update replaces the complete recipient list.
* 
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("emailAddresses")
    private final java.util.List<String> emailAddresses;

        /**
     * Email recipient addresses. Supply at least one syntactically valid address.
* Leading and trailing whitespace is removed, along with exact duplicates.
* Supplying this field on update replaces the complete recipient list.
* 
     * @return the value
     **/
    
    public java.util.List<String> getEmailAddresses() {
        return emailAddresses;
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
        sb.append("NotificationDestinationConfig(");
        sb.append("emailAddresses=").append(String.valueOf(this.emailAddresses));
        sb.append(", isWebhookConfigured=").append(String.valueOf(this.isWebhookConfigured));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationDestinationConfig)) {
            return false;
        }

        NotificationDestinationConfig other = (NotificationDestinationConfig) o;
        return java.util.Objects.equals(this.emailAddresses, other.emailAddresses) &&
            java.util.Objects.equals(this.isWebhookConfigured, other.isWebhookConfigured);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.emailAddresses == null ? 43 : this.emailAddresses.hashCode());
        result = (result * PRIME) + (this.isWebhookConfigured == null ? 43 : this.isWebhookConfigured.hashCode());
        return result;
    }


}
