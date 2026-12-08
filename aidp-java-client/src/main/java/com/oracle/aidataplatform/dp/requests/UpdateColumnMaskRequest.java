// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.requests;

import com.oracle.aidataplatform.dp.model.*;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public class UpdateColumnMaskRequest extends com.oracle.bmc.requests.BmcRequest<com.oracle.aidataplatform.dp.model.UpdateColumnMaskDetails> {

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
     * The fully qualified name of the table in the format <catalog_name>.<schema_name>.<table_name>.
     */
    private String tableKey;

    

        /**
     * The fully qualified name of the table in the format <catalog_name>.<schema_name>.<table_name>.
     */
    public String getTableKey() {
        return tableKey;
    }
        /**
     * The raw target column name after strict UTF-8 percent-decoding. The service
* canonicalizes the decoded name using the catalog's identifier rules and rejects
* duplicate, ambiguous, or malformed encodings.
* 
     */
    private String columnName;

    

        /**
     * The raw target column name after strict UTF-8 percent-decoding. The service
* canonicalizes the decoded name using the catalog's identifier rules and rejects
* duplicate, ambiguous, or malformed encodings.
* 
     */
    public String getColumnName() {
        return columnName;
    }
        /**
     * The complete mutable column-mask properties to validate and replace.
     */
    private com.oracle.aidataplatform.dp.model.UpdateColumnMaskDetails updateColumnMaskDetails;

    

        /**
     * The complete mutable column-mask properties to validate and replace.
     */
    public com.oracle.aidataplatform.dp.model.UpdateColumnMaskDetails getUpdateColumnMaskDetails() {
        return updateColumnMaskDetails;
    }
        /**
     * The ETag of the current column-mask resource for optimistic concurrency control.
     */
    private String ifMatch;

    

        /**
     * The ETag of the current column-mask resource for optimistic concurrency control.
     */
    public String getIfMatch() {
        return ifMatch;
    }
        /**
     * Identifies a request. Reuse the same token only when retrying the same request.
* 
     */
    private String opcRetryToken;

    

        /**
     * Identifies a request. Reuse the same token only when retrying the same request.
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
    public com.oracle.aidataplatform.dp.model.UpdateColumnMaskDetails getBody$() {
        return updateColumnMaskDetails;
    }

    public static class Builder implements com.oracle.bmc.requests.BmcRequest.Builder<UpdateColumnMaskRequest, com.oracle.aidataplatform.dp.model.UpdateColumnMaskDetails> {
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
     * The fully qualified name of the table in the format <catalog_name>.<schema_name>.<table_name>.
     */
        private String tableKey = null;

        /**
         * The fully qualified name of the table in the format <catalog_name>.<schema_name>.<table_name>.
         * @param tableKey the value to set
         * @return this builder instance
         */
        public Builder tableKey(String tableKey) {
            this.tableKey = tableKey;
            return this;
        }

            /**
     * The raw target column name after strict UTF-8 percent-decoding. The service
* canonicalizes the decoded name using the catalog's identifier rules and rejects
* duplicate, ambiguous, or malformed encodings.
* 
     */
        private String columnName = null;

        /**
         * The raw target column name after strict UTF-8 percent-decoding. The service
* canonicalizes the decoded name using the catalog's identifier rules and rejects
* duplicate, ambiguous, or malformed encodings.
* 
         * @param columnName the value to set
         * @return this builder instance
         */
        public Builder columnName(String columnName) {
            this.columnName = columnName;
            return this;
        }

            /**
     * The complete mutable column-mask properties to validate and replace.
     */
        private com.oracle.aidataplatform.dp.model.UpdateColumnMaskDetails updateColumnMaskDetails = null;

        /**
         * The complete mutable column-mask properties to validate and replace.
         * @param updateColumnMaskDetails the value to set
         * @return this builder instance
         */
        public Builder updateColumnMaskDetails(com.oracle.aidataplatform.dp.model.UpdateColumnMaskDetails updateColumnMaskDetails) {
            this.updateColumnMaskDetails = updateColumnMaskDetails;
            return this;
        }

            /**
     * The ETag of the current column-mask resource for optimistic concurrency control.
     */
        private String ifMatch = null;

        /**
         * The ETag of the current column-mask resource for optimistic concurrency control.
         * @param ifMatch the value to set
         * @return this builder instance
         */
        public Builder ifMatch(String ifMatch) {
            this.ifMatch = ifMatch;
            return this;
        }

            /**
     * Identifies a request. Reuse the same token only when retrying the same request.
* 
     */
        private String opcRetryToken = null;

        /**
         * Identifies a request. Reuse the same token only when retrying the same request.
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
        public Builder copy(UpdateColumnMaskRequest o) {
            aiDataPlatformId(o.getAiDataPlatformId());tableKey(o.getTableKey());columnName(o.getColumnName());updateColumnMaskDetails(o.getUpdateColumnMaskDetails());ifMatch(o.getIfMatch());opcRetryToken(o.getOpcRetryToken());opcRequestId(o.getOpcRequestId());
            invocationCallback(o.getInvocationCallback());
            retryConfiguration(o.getRetryConfiguration());
            return this;
        }

        /**
         * Build the instance of UpdateColumnMaskRequest as configured by this builder
         *
         * Note that this method takes calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * This is the preferred method to build an instance.
         *
         * @return instance of UpdateColumnMaskRequest
         */
        public UpdateColumnMaskRequest build() {
            UpdateColumnMaskRequest request = buildWithoutInvocationCallback();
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
        public Builder body$(com.oracle.aidataplatform.dp.model.UpdateColumnMaskDetails body) {
            updateColumnMaskDetails(body);
            return this;
        }

        /**
         * Build the instance of UpdateColumnMaskRequest as configured by this builder
         *
         * Note that this method does not take calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of UpdateColumnMaskRequest
         */
        public UpdateColumnMaskRequest buildWithoutInvocationCallback() {
            UpdateColumnMaskRequest request = new UpdateColumnMaskRequest();
            request.aiDataPlatformId = aiDataPlatformId;
            request.tableKey = tableKey;
            request.columnName = columnName;
            request.updateColumnMaskDetails = updateColumnMaskDetails;
            request.ifMatch = ifMatch;
            request.opcRetryToken = opcRetryToken;
            request.opcRequestId = opcRequestId;
            return request;
            // new UpdateColumnMaskRequest(aiDataPlatformId, tableKey, columnName, updateColumnMaskDetails, ifMatch, opcRetryToken, opcRequestId);
        }
    }

    /**
     * Return an instance of {@link Builder} that allows you to modify request properties.
     * @return instance of {@link Builder} that allows you to modify request properties.
     */
    public Builder toBuilder() {
        return new Builder()
            .aiDataPlatformId(aiDataPlatformId)
            .tableKey(tableKey)
            .columnName(columnName)
            .updateColumnMaskDetails(updateColumnMaskDetails)
            .ifMatch(ifMatch)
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
        sb.append(",tableKey=").append(String.valueOf(this.tableKey));
        sb.append(",columnName=").append(String.valueOf(this.columnName));
        sb.append(",updateColumnMaskDetails=").append(String.valueOf(this.updateColumnMaskDetails));
        sb.append(",ifMatch=").append(String.valueOf(this.ifMatch));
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
        if (!(o instanceof UpdateColumnMaskRequest)) {
            return false;
        }

        UpdateColumnMaskRequest other = (UpdateColumnMaskRequest) o;
        return super.equals(o)
            && java.util.Objects.equals(this.aiDataPlatformId, other.aiDataPlatformId)
            && java.util.Objects.equals(this.tableKey, other.tableKey)
            && java.util.Objects.equals(this.columnName, other.columnName)
            && java.util.Objects.equals(this.updateColumnMaskDetails, other.updateColumnMaskDetails)
            && java.util.Objects.equals(this.ifMatch, other.ifMatch)
            && java.util.Objects.equals(this.opcRetryToken, other.opcRetryToken)
            && java.util.Objects.equals(this.opcRequestId, other.opcRequestId);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.aiDataPlatformId == null ? 43 : this.aiDataPlatformId.hashCode());
        result = (result * PRIME) + (this.tableKey == null ? 43 : this.tableKey.hashCode());
        result = (result * PRIME) + (this.columnName == null ? 43 : this.columnName.hashCode());
        result = (result * PRIME) + (this.updateColumnMaskDetails == null ? 43 : this.updateColumnMaskDetails.hashCode());
        result = (result * PRIME) + (this.ifMatch == null ? 43 : this.ifMatch.hashCode());
        result = (result * PRIME) + (this.opcRetryToken == null ? 43 : this.opcRetryToken.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}