// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.requests;

import com.oracle.aidataplatform.dp.model.*;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public class UpdateNotificationDestinationRequest extends com.oracle.bmc.requests.BmcRequest<com.oracle.aidataplatform.dp.model.UpdateNotificationDestinationDetails> {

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
     * The notification destination key.
     */
    private String notificationDestinationKey;

    

        /**
     * The notification destination key.
     */
    public String getNotificationDestinationKey() {
        return notificationDestinationKey;
    }
        /**
     * Details for the notification destination update.
     */
    private com.oracle.aidataplatform.dp.model.UpdateNotificationDestinationDetails updateNotificationDestinationDetails;

    

        /**
     * Details for the notification destination update.
     */
    public com.oracle.aidataplatform.dp.model.UpdateNotificationDestinationDetails getUpdateNotificationDestinationDetails() {
        return updateNotificationDestinationDetails;
    }
        /**
     * Optional ETag from create, get or update. If supplied on update or delete,
* a stale value returns 412. Omit this header to skip the client ETag precondition.
* 
     */
    private String ifMatch;

    

        /**
     * Optional ETag from create, get or update. If supplied on update or delete,
* a stale value returns 412. Omit this header to skip the client ETag precondition.
* 
     */
    public String getIfMatch() {
        return ifMatch;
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
    public com.oracle.aidataplatform.dp.model.UpdateNotificationDestinationDetails getBody$() {
        return updateNotificationDestinationDetails;
    }

    public static class Builder implements com.oracle.bmc.requests.BmcRequest.Builder<UpdateNotificationDestinationRequest, com.oracle.aidataplatform.dp.model.UpdateNotificationDestinationDetails> {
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
     * The notification destination key.
     */
        private String notificationDestinationKey = null;

        /**
         * The notification destination key.
         * @param notificationDestinationKey the value to set
         * @return this builder instance
         */
        public Builder notificationDestinationKey(String notificationDestinationKey) {
            this.notificationDestinationKey = notificationDestinationKey;
            return this;
        }

            /**
     * Details for the notification destination update.
     */
        private com.oracle.aidataplatform.dp.model.UpdateNotificationDestinationDetails updateNotificationDestinationDetails = null;

        /**
         * Details for the notification destination update.
         * @param updateNotificationDestinationDetails the value to set
         * @return this builder instance
         */
        public Builder updateNotificationDestinationDetails(com.oracle.aidataplatform.dp.model.UpdateNotificationDestinationDetails updateNotificationDestinationDetails) {
            this.updateNotificationDestinationDetails = updateNotificationDestinationDetails;
            return this;
        }

            /**
     * Optional ETag from create, get or update. If supplied on update or delete,
* a stale value returns 412. Omit this header to skip the client ETag precondition.
* 
     */
        private String ifMatch = null;

        /**
         * Optional ETag from create, get or update. If supplied on update or delete,
* a stale value returns 412. Omit this header to skip the client ETag precondition.
* 
         * @param ifMatch the value to set
         * @return this builder instance
         */
        public Builder ifMatch(String ifMatch) {
            this.ifMatch = ifMatch;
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
        public Builder copy(UpdateNotificationDestinationRequest o) {
            aiDataPlatformId(o.getAiDataPlatformId());notificationDestinationKey(o.getNotificationDestinationKey());updateNotificationDestinationDetails(o.getUpdateNotificationDestinationDetails());ifMatch(o.getIfMatch());opcRequestId(o.getOpcRequestId());
            invocationCallback(o.getInvocationCallback());
            retryConfiguration(o.getRetryConfiguration());
            return this;
        }

        /**
         * Build the instance of UpdateNotificationDestinationRequest as configured by this builder
         *
         * Note that this method takes calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * This is the preferred method to build an instance.
         *
         * @return instance of UpdateNotificationDestinationRequest
         */
        public UpdateNotificationDestinationRequest build() {
            UpdateNotificationDestinationRequest request = buildWithoutInvocationCallback();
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
        public Builder body$(com.oracle.aidataplatform.dp.model.UpdateNotificationDestinationDetails body) {
            updateNotificationDestinationDetails(body);
            return this;
        }

        /**
         * Build the instance of UpdateNotificationDestinationRequest as configured by this builder
         *
         * Note that this method does not take calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of UpdateNotificationDestinationRequest
         */
        public UpdateNotificationDestinationRequest buildWithoutInvocationCallback() {
            UpdateNotificationDestinationRequest request = new UpdateNotificationDestinationRequest();
            request.aiDataPlatformId = aiDataPlatformId;
            request.notificationDestinationKey = notificationDestinationKey;
            request.updateNotificationDestinationDetails = updateNotificationDestinationDetails;
            request.ifMatch = ifMatch;
            request.opcRequestId = opcRequestId;
            return request;
            // new UpdateNotificationDestinationRequest(aiDataPlatformId, notificationDestinationKey, updateNotificationDestinationDetails, ifMatch, opcRequestId);
        }
    }

    /**
     * Return an instance of {@link Builder} that allows you to modify request properties.
     * @return instance of {@link Builder} that allows you to modify request properties.
     */
    public Builder toBuilder() {
        return new Builder()
            .aiDataPlatformId(aiDataPlatformId)
            .notificationDestinationKey(notificationDestinationKey)
            .updateNotificationDestinationDetails(updateNotificationDestinationDetails)
            .ifMatch(ifMatch)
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
        sb.append(",notificationDestinationKey=").append(String.valueOf(this.notificationDestinationKey));
        sb.append(",updateNotificationDestinationDetails=").append(String.valueOf(this.updateNotificationDestinationDetails));
        sb.append(",ifMatch=").append(String.valueOf(this.ifMatch));
        sb.append(",opcRequestId=").append(String.valueOf(this.opcRequestId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateNotificationDestinationRequest)) {
            return false;
        }

        UpdateNotificationDestinationRequest other = (UpdateNotificationDestinationRequest) o;
        return super.equals(o)
            && java.util.Objects.equals(this.aiDataPlatformId, other.aiDataPlatformId)
            && java.util.Objects.equals(this.notificationDestinationKey, other.notificationDestinationKey)
            && java.util.Objects.equals(this.updateNotificationDestinationDetails, other.updateNotificationDestinationDetails)
            && java.util.Objects.equals(this.ifMatch, other.ifMatch)
            && java.util.Objects.equals(this.opcRequestId, other.opcRequestId);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.aiDataPlatformId == null ? 43 : this.aiDataPlatformId.hashCode());
        result = (result * PRIME) + (this.notificationDestinationKey == null ? 43 : this.notificationDestinationKey.hashCode());
        result = (result * PRIME) + (this.updateNotificationDestinationDetails == null ? 43 : this.updateNotificationDestinationDetails.hashCode());
        result = (result * PRIME) + (this.ifMatch == null ? 43 : this.ifMatch.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}