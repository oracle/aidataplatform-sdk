// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.requests;

import com.oracle.aidataplatform.dp.model.*;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public class UpdateNotificationRuleRequest extends com.oracle.bmc.requests.BmcRequest<com.oracle.aidataplatform.dp.model.UpdateNotificationRuleDetails> {

        /**
     * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
     */
    private String aiDataPlatformId;

    

        /**
     * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
     */
    public String getAiDataPlatformId() {
        return aiDataPlatformId;
    }
        /**
     * Notification rule key.
     */
    private String notificationRuleKey;

    

        /**
     * Notification rule key.
     */
    public String getNotificationRuleKey() {
        return notificationRuleKey;
    }
        /**
     * Notification rule configuration.
     */
    private com.oracle.aidataplatform.dp.model.UpdateNotificationRuleDetails updateNotificationRuleDetails;

    

        /**
     * Notification rule configuration.
     */
    public com.oracle.aidataplatform.dp.model.UpdateNotificationRuleDetails getUpdateNotificationRuleDetails() {
        return updateNotificationRuleDetails;
    }
        /**
     * Unique Oracle-assigned identifier for the request. If you need to contact
* Oracle about a particular request, please provide the request ID.
* The only valid characters for request IDs are letters, numbers,
* underscore, and dash.
* 
     */
    private String opcRequestId;

    

        /**
     * Unique Oracle-assigned identifier for the request. If you need to contact
* Oracle about a particular request, please provide the request ID.
* The only valid characters for request IDs are letters, numbers,
* underscore, and dash.
* 
     */
    public String getOpcRequestId() {
        return opcRequestId;
    }
    

    /**
     * Alternative accessor for the body parameter.
     * @return body parameter
     */
    @Override
    @com.oracle.bmc.InternalSdk
    public com.oracle.aidataplatform.dp.model.UpdateNotificationRuleDetails getBody$() {
        return updateNotificationRuleDetails;
    }

    public static class Builder implements com.oracle.bmc.requests.BmcRequest.Builder<UpdateNotificationRuleRequest, com.oracle.aidataplatform.dp.model.UpdateNotificationRuleDetails> {
        private com.oracle.bmc.http.client.RequestInterceptor invocationCallback = null;
        private com.oracle.bmc.retrier.RetryConfiguration retryConfiguration = null;

            /**
     * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
     */
        private String aiDataPlatformId = null;

        /**
         * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
         * @param aiDataPlatformId the value to set
         * @return this builder instance
         */
        public Builder aiDataPlatformId(String aiDataPlatformId) {
            this.aiDataPlatformId = aiDataPlatformId;
            return this;
        }

            /**
     * Notification rule key.
     */
        private String notificationRuleKey = null;

        /**
         * Notification rule key.
         * @param notificationRuleKey the value to set
         * @return this builder instance
         */
        public Builder notificationRuleKey(String notificationRuleKey) {
            this.notificationRuleKey = notificationRuleKey;
            return this;
        }

            /**
     * Notification rule configuration.
     */
        private com.oracle.aidataplatform.dp.model.UpdateNotificationRuleDetails updateNotificationRuleDetails = null;

        /**
         * Notification rule configuration.
         * @param updateNotificationRuleDetails the value to set
         * @return this builder instance
         */
        public Builder updateNotificationRuleDetails(com.oracle.aidataplatform.dp.model.UpdateNotificationRuleDetails updateNotificationRuleDetails) {
            this.updateNotificationRuleDetails = updateNotificationRuleDetails;
            return this;
        }

            /**
     * Unique Oracle-assigned identifier for the request. If you need to contact
* Oracle about a particular request, please provide the request ID.
* The only valid characters for request IDs are letters, numbers,
* underscore, and dash.
* 
     */
        private String opcRequestId = null;

        /**
         * Unique Oracle-assigned identifier for the request. If you need to contact
* Oracle about a particular request, please provide the request ID.
* The only valid characters for request IDs are letters, numbers,
* underscore, and dash.
* 
         * @param opcRequestId the value to set
         * @return this builder instance
         */
        public Builder opcRequestId(String opcRequestId) {
            this.opcRequestId = opcRequestId;
            return this;
        }

        /**
         * Set the invocation callback for the request to be built.
         * @param invocationCallback the invocation callback to be set for the request
         * @return this builder instance
         */
        public Builder invocationCallback(com.oracle.bmc.http.client.RequestInterceptor invocationCallback) {
            this.invocationCallback = invocationCallback;
            return this;
        }

        /**
         * Set the retry configuration for the request to be built.
         * @param retryConfiguration the retry configuration to be used for the request
         * @return this builder instance
         */
        public Builder retryConfiguration(
        com.oracle.bmc.retrier.RetryConfiguration retryConfiguration) {
            this.retryConfiguration = retryConfiguration;
            return this;
        }

        /**
         * Copy method to populate the builder with values from the given instance.
         * @return this builder instance
         */
        public Builder copy(UpdateNotificationRuleRequest o) {
            aiDataPlatformId(o.getAiDataPlatformId());notificationRuleKey(o.getNotificationRuleKey());updateNotificationRuleDetails(o.getUpdateNotificationRuleDetails());opcRequestId(o.getOpcRequestId());
            invocationCallback(o.getInvocationCallback());
            retryConfiguration(o.getRetryConfiguration());
            return this;
        }

        /**
         * Build the instance of UpdateNotificationRuleRequest as configured by this builder
         *
         * Note that this method takes calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * This is the preferred method to build an instance.
         *
         * @return instance of UpdateNotificationRuleRequest
         */
        public UpdateNotificationRuleRequest build() {
            UpdateNotificationRuleRequest request = buildWithoutInvocationCallback();
            request.setInvocationCallback(invocationCallback);
            request.setRetryConfiguration(retryConfiguration);
            return request;
        }

        /**
         * Alternative setter for the body parameter.
         * @param body the body parameter
         * @return this builder instance
         */
        @com.oracle.bmc.InternalSdk
        public Builder body$(com.oracle.aidataplatform.dp.model.UpdateNotificationRuleDetails body) {
            updateNotificationRuleDetails(body);
            return this;
        }

        /**
         * Build the instance of UpdateNotificationRuleRequest as configured by this builder
         *
         * Note that this method does not take calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of UpdateNotificationRuleRequest
         */
        public UpdateNotificationRuleRequest buildWithoutInvocationCallback() {
            UpdateNotificationRuleRequest request = new UpdateNotificationRuleRequest();
            request.aiDataPlatformId = aiDataPlatformId;
            request.notificationRuleKey = notificationRuleKey;
            request.updateNotificationRuleDetails = updateNotificationRuleDetails;
            request.opcRequestId = opcRequestId;
            return request;
            // new UpdateNotificationRuleRequest(aiDataPlatformId, notificationRuleKey, updateNotificationRuleDetails, opcRequestId);
        }
    }

    /**
     * Return an instance of {@link Builder} that allows you to modify request properties.
     * @return instance of {@link Builder} that allows you to modify request properties.
     */
    public Builder toBuilder() {
        return new Builder()
            .aiDataPlatformId(aiDataPlatformId)
            .notificationRuleKey(notificationRuleKey)
            .updateNotificationRuleDetails(updateNotificationRuleDetails)
            .opcRequestId(opcRequestId);
    }

    /**
     * Return a new builder for this request object.
     * @return builder for the request object
     */
    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("(");
        sb.append("super=").append(super.toString());
        sb.append(",aiDataPlatformId=").append(String.valueOf(this.aiDataPlatformId));
        sb.append(",notificationRuleKey=").append(String.valueOf(this.notificationRuleKey));
        sb.append(",updateNotificationRuleDetails=").append(String.valueOf(this.updateNotificationRuleDetails));
        sb.append(",opcRequestId=").append(String.valueOf(this.opcRequestId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateNotificationRuleRequest)) {
            return false;
        }

        UpdateNotificationRuleRequest other = (UpdateNotificationRuleRequest) o;
        return super.equals(o)
            && java.util.Objects.equals(this.aiDataPlatformId, other.aiDataPlatformId)
            && java.util.Objects.equals(this.notificationRuleKey, other.notificationRuleKey)
            && java.util.Objects.equals(this.updateNotificationRuleDetails, other.updateNotificationRuleDetails)
            && java.util.Objects.equals(this.opcRequestId, other.opcRequestId);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.aiDataPlatformId == null ? 43 : this.aiDataPlatformId.hashCode());
        result = (result * PRIME) + (this.notificationRuleKey == null ? 43 : this.notificationRuleKey.hashCode());
        result = (result * PRIME) + (this.updateNotificationRuleDetails == null ? 43 : this.updateNotificationRuleDetails.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}