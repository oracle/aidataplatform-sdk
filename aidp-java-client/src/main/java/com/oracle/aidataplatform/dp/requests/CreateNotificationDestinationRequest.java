// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.requests;

import com.oracle.aidataplatform.dp.model.*;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public class CreateNotificationDestinationRequest extends com.oracle.bmc.requests.BmcRequest<com.oracle.aidataplatform.dp.model.CreateNotificationDestinationDetails> {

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
     * Details for the notification destination to create.
     */
    private com.oracle.aidataplatform.dp.model.CreateNotificationDestinationDetails createNotificationDestinationDetails;

    

        /**
     * Details for the notification destination to create.
     */
    public com.oracle.aidataplatform.dp.model.CreateNotificationDestinationDetails getCreateNotificationDestinationDetails() {
        return createNotificationDestinationDetails;
    }
        /**
     * Optional create retry token, at most 200 UTF-8 bytes. Blank tokens are treated as absent.
* Tokens are scoped to the caller and AIDP. While the destination exists, reuse returns its
* current stored state without comparing or applying the repeated request body. Deleting the
* destination releases the token for reuse. Create retries never replace an existing
* Slack credential reference or modify the referenced credential.
* 
     */
    private String opcRetryToken;

    

        /**
     * Optional create retry token, at most 200 UTF-8 bytes. Blank tokens are treated as absent.
* Tokens are scoped to the caller and AIDP. While the destination exists, reuse returns its
* current stored state without comparing or applying the repeated request body. Deleting the
* destination releases the token for reuse. Create retries never replace an existing
* Slack credential reference or modify the referenced credential.
* 
     */
    public String getOpcRetryToken() {
        return opcRetryToken;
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
    public com.oracle.aidataplatform.dp.model.CreateNotificationDestinationDetails getBody$() {
        return createNotificationDestinationDetails;
    }

    public static class Builder implements com.oracle.bmc.requests.BmcRequest.Builder<CreateNotificationDestinationRequest, com.oracle.aidataplatform.dp.model.CreateNotificationDestinationDetails> {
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
     * Details for the notification destination to create.
     */
        private com.oracle.aidataplatform.dp.model.CreateNotificationDestinationDetails createNotificationDestinationDetails = null;

        /**
         * Details for the notification destination to create.
         * @param createNotificationDestinationDetails the value to set
         * @return this builder instance
         */
        public Builder createNotificationDestinationDetails(com.oracle.aidataplatform.dp.model.CreateNotificationDestinationDetails createNotificationDestinationDetails) {
            this.createNotificationDestinationDetails = createNotificationDestinationDetails;
            return this;
        }

            /**
     * Optional create retry token, at most 200 UTF-8 bytes. Blank tokens are treated as absent.
* Tokens are scoped to the caller and AIDP. While the destination exists, reuse returns its
* current stored state without comparing or applying the repeated request body. Deleting the
* destination releases the token for reuse. Create retries never replace an existing
* Slack credential reference or modify the referenced credential.
* 
     */
        private String opcRetryToken = null;

        /**
         * Optional create retry token, at most 200 UTF-8 bytes. Blank tokens are treated as absent.
* Tokens are scoped to the caller and AIDP. While the destination exists, reuse returns its
* current stored state without comparing or applying the repeated request body. Deleting the
* destination releases the token for reuse. Create retries never replace an existing
* Slack credential reference or modify the referenced credential.
* 
         * @param opcRetryToken the value to set
         * @return this builder instance
         */
        public Builder opcRetryToken(String opcRetryToken) {
            this.opcRetryToken = opcRetryToken;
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
        public Builder copy(CreateNotificationDestinationRequest o) {
            aiDataPlatformId(o.getAiDataPlatformId());createNotificationDestinationDetails(o.getCreateNotificationDestinationDetails());opcRetryToken(o.getOpcRetryToken());opcRequestId(o.getOpcRequestId());
            invocationCallback(o.getInvocationCallback());
            retryConfiguration(o.getRetryConfiguration());
            return this;
        }

        /**
         * Build the instance of CreateNotificationDestinationRequest as configured by this builder
         *
         * Note that this method takes calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * This is the preferred method to build an instance.
         *
         * @return instance of CreateNotificationDestinationRequest
         */
        public CreateNotificationDestinationRequest build() {
            CreateNotificationDestinationRequest request = buildWithoutInvocationCallback();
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
        public Builder body$(com.oracle.aidataplatform.dp.model.CreateNotificationDestinationDetails body) {
            createNotificationDestinationDetails(body);
            return this;
        }

        /**
         * Build the instance of CreateNotificationDestinationRequest as configured by this builder
         *
         * Note that this method does not take calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of CreateNotificationDestinationRequest
         */
        public CreateNotificationDestinationRequest buildWithoutInvocationCallback() {
            CreateNotificationDestinationRequest request = new CreateNotificationDestinationRequest();
            request.aiDataPlatformId = aiDataPlatformId;
            request.createNotificationDestinationDetails = createNotificationDestinationDetails;
            request.opcRetryToken = opcRetryToken;
            request.opcRequestId = opcRequestId;
            return request;
            // new CreateNotificationDestinationRequest(aiDataPlatformId, createNotificationDestinationDetails, opcRetryToken, opcRequestId);
        }
    }

    /**
     * Return an instance of {@link Builder} that allows you to modify request properties.
     * @return instance of {@link Builder} that allows you to modify request properties.
     */
    public Builder toBuilder() {
        return new Builder()
            .aiDataPlatformId(aiDataPlatformId)
            .createNotificationDestinationDetails(createNotificationDestinationDetails)
            .opcRetryToken(opcRetryToken)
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
        sb.append(",createNotificationDestinationDetails=").append(String.valueOf(this.createNotificationDestinationDetails));
        sb.append(",opcRetryToken=").append(String.valueOf(this.opcRetryToken));
        sb.append(",opcRequestId=").append(String.valueOf(this.opcRequestId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CreateNotificationDestinationRequest)) {
            return false;
        }

        CreateNotificationDestinationRequest other = (CreateNotificationDestinationRequest) o;
        return super.equals(o)
            && java.util.Objects.equals(this.aiDataPlatformId, other.aiDataPlatformId)
            && java.util.Objects.equals(this.createNotificationDestinationDetails, other.createNotificationDestinationDetails)
            && java.util.Objects.equals(this.opcRetryToken, other.opcRetryToken)
            && java.util.Objects.equals(this.opcRequestId, other.opcRequestId);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.aiDataPlatformId == null ? 43 : this.aiDataPlatformId.hashCode());
        result = (result * PRIME) + (this.createNotificationDestinationDetails == null ? 43 : this.createNotificationDestinationDetails.hashCode());
        result = (result * PRIME) + (this.opcRetryToken == null ? 43 : this.opcRetryToken.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}