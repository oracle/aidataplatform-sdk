// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Channel-specific configuration changes. For EMAIL, supply emailAddresses to replace all
* recipients. For SLACK, supply webhookCredentialKey to replace the credential reference; omission preserves it.
* Null fields are unchanged. Empty values and fields belonging to the other channel are invalid.
* For IN_APP, supply an empty object {} or omit destinationConfig; emailAddresses and
* webhookCredentialKey must be absent. The recipient cannot be changed.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=UpdateNotificationDestinationConfig.Builder.class)

public final class UpdateNotificationDestinationConfig  {
    @Deprecated
    @java.beans.ConstructorProperties({"emailAddresses", "webhookCredentialKey"})
    public UpdateNotificationDestinationConfig(java.util.List<String> emailAddresses, String webhookCredentialKey) {
        super();
        this.emailAddresses = emailAddresses;
        this.webhookCredentialKey = webhookCredentialKey;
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
     * Key of an existing DEFAULT SecretToken credential containing a webhookUrl secret.
* Supply a credential key, not the webhook URL. Creating a Slack destination requires
* USE permission on the supplied credential, including when the destination is disabled.
* Replacing the reference requires USE on the replacement credential. Re-enabling a
* disabled Slack destination requires USE on the effective credential, including the
* stored credential when this key is omitted. Renaming or disabling a destination
* without replacing its credential does not require credential USE.
* The credential contents are resolved at delivery time. Destination operations do not create,
* modify, or delete the credential. This key is not returned in destination responses.
* 
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("webhookCredentialKey")
private String webhookCredentialKey;

        /**
         * Key of an existing DEFAULT SecretToken credential containing a webhookUrl secret.
* Supply a credential key, not the webhook URL. Creating a Slack destination requires
* USE permission on the supplied credential, including when the destination is disabled.
* Replacing the reference requires USE on the replacement credential. Re-enabling a
* disabled Slack destination requires USE on the effective credential, including the
* stored credential when this key is omitted. Renaming or disabling a destination
* without replacing its credential does not require credential USE.
* The credential contents are resolved at delivery time. Destination operations do not create,
* modify, or delete the credential. This key is not returned in destination responses.
* 
         * @param webhookCredentialKey the value to set
         * @return this builder
         **/
        

public Builder webhookCredentialKey(String webhookCredentialKey) {
    this.webhookCredentialKey = webhookCredentialKey;
    return this;
}


        public UpdateNotificationDestinationConfig build() {
            UpdateNotificationDestinationConfig model = new UpdateNotificationDestinationConfig(this.emailAddresses
                , this.webhookCredentialKey);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(UpdateNotificationDestinationConfig model) {
                this.emailAddresses(model.getEmailAddresses());
    this.webhookCredentialKey(model.getWebhookCredentialKey());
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
     * Key of an existing DEFAULT SecretToken credential containing a webhookUrl secret.
* Supply a credential key, not the webhook URL. Creating a Slack destination requires
* USE permission on the supplied credential, including when the destination is disabled.
* Replacing the reference requires USE on the replacement credential. Re-enabling a
* disabled Slack destination requires USE on the effective credential, including the
* stored credential when this key is omitted. Renaming or disabling a destination
* without replacing its credential does not require credential USE.
* The credential contents are resolved at delivery time. Destination operations do not create,
* modify, or delete the credential. This key is not returned in destination responses.
* 
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("webhookCredentialKey")
    private final String webhookCredentialKey;

        /**
     * Key of an existing DEFAULT SecretToken credential containing a webhookUrl secret.
* Supply a credential key, not the webhook URL. Creating a Slack destination requires
* USE permission on the supplied credential, including when the destination is disabled.
* Replacing the reference requires USE on the replacement credential. Re-enabling a
* disabled Slack destination requires USE on the effective credential, including the
* stored credential when this key is omitted. Renaming or disabling a destination
* without replacing its credential does not require credential USE.
* The credential contents are resolved at delivery time. Destination operations do not create,
* modify, or delete the credential. This key is not returned in destination responses.
* 
     * @return the value
     **/
    
    public String getWebhookCredentialKey() {
        return webhookCredentialKey;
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
        sb.append("UpdateNotificationDestinationConfig(");
        sb.append("emailAddresses=").append(String.valueOf(this.emailAddresses));
        sb.append(", webhookCredentialKey=").append(String.valueOf(this.webhookCredentialKey));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateNotificationDestinationConfig)) {
            return false;
        }

        UpdateNotificationDestinationConfig other = (UpdateNotificationDestinationConfig) o;
        return java.util.Objects.equals(this.emailAddresses, other.emailAddresses) &&
            java.util.Objects.equals(this.webhookCredentialKey, other.webhookCredentialKey);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.emailAddresses == null ? 43 : this.emailAddresses.hashCode());
        result = (result * PRIME) + (this.webhookCredentialKey == null ? 43 : this.webhookCredentialKey.hashCode());
        return result;
    }


}
