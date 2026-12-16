// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.requests;

import com.oracle.aidataplatform.dp.model.*;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public class ListNotificationRulesRequest extends com.oracle.bmc.requests.BmcRequest<java.lang.Void> {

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
     * Exact notification category filter.
     */
    private com.oracle.aidataplatform.dp.model.NotificationRuleNotificationType notificationType;

        

        /**
     * Exact notification category filter.
     */
    public com.oracle.aidataplatform.dp.model.NotificationRuleNotificationType getNotificationType() {
        return notificationType;
    }
        /**
     * Matches the parent resourceType in the resource selectors. For example, WORKSPACE matches workspace job and cluster rules. Does not match subResourceType implicitly.
     */
    private String resourceType;

    

        /**
     * Matches the parent resourceType in the resource selectors. For example, WORKSPACE matches workspace job and cluster rules. Does not match subResourceType implicitly.
     */
    public String getResourceType() {
        return resourceType;
    }
        /**
     * Matches an operationType in the action triggers.
     */
    private String operationType;

    

        /**
     * Matches an operationType in the action triggers.
     */
    public String getOperationType() {
        return operationType;
    }
        /**
     * Matches rules referencing at least one destination of this channel type.
     */
    private com.oracle.aidataplatform.dp.model.NotificationRuleDestinationType destinationType;

        

        /**
     * Matches rules referencing at least one destination of this channel type.
     */
    public com.oracle.aidataplatform.dp.model.NotificationRuleDestinationType getDestinationType() {
        return destinationType;
    }
        /**
     * ENABLED matches isEnabled=true; DISABLED matches isEnabled=false. This is not lifecycleState.
     */
    private com.oracle.aidataplatform.dp.model.NotificationRuleStatus status;

        

        /**
     * ENABLED matches isEnabled=true; DISABLED matches isEnabled=false. This is not lifecycleState.
     */
    public com.oracle.aidataplatform.dp.model.NotificationRuleStatus getStatus() {
        return status;
    }
        /**
     * Case-insensitive literal substring filter for the rule display name.
     */
    private String displayNameContains;

    

        /**
     * Case-insensitive literal substring filter for the rule display name.
     */
    public String getDisplayNameContains() {
        return displayNameContains;
    }
        /**
     * For list pagination. The value of the opc-next-page response header from the previous
* "List" call. For important details about how pagination works, see
* [List Pagination]({{DOC_SERVER_URL}}/iaas/Content/API/Concepts/usingapi.htm#nine).
* 
     */
    private String page;

    

        /**
     * For list pagination. The value of the opc-next-page response header from the previous
* "List" call. For important details about how pagination works, see
* [List Pagination]({{DOC_SERVER_URL}}/iaas/Content/API/Concepts/usingapi.htm#nine).
* 
     */
    public String getPage() {
        return page;
    }
        /**
     * Maximum number of rules in a page.
     */
    private Integer limit;

    

        /**
     * Maximum number of rules in a page.
     */
    public Integer getLimit() {
        return limit;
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
    

    public static class Builder implements com.oracle.bmc.requests.BmcRequest.Builder<ListNotificationRulesRequest, java.lang.Void> {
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
     * Exact notification category filter.
     */
        private com.oracle.aidataplatform.dp.model.NotificationRuleNotificationType notificationType = null;

        /**
         * Exact notification category filter.
         * @param notificationType the value to set
         * @return this builder instance
         */
        public Builder notificationType(com.oracle.aidataplatform.dp.model.NotificationRuleNotificationType notificationType) {
            this.notificationType = notificationType;
            return this;
        }

            /**
     * Matches the parent resourceType in the resource selectors. For example, WORKSPACE matches workspace job and cluster rules. Does not match subResourceType implicitly.
     */
        private String resourceType = null;

        /**
         * Matches the parent resourceType in the resource selectors. For example, WORKSPACE matches workspace job and cluster rules. Does not match subResourceType implicitly.
         * @param resourceType the value to set
         * @return this builder instance
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

            /**
     * Matches an operationType in the action triggers.
     */
        private String operationType = null;

        /**
         * Matches an operationType in the action triggers.
         * @param operationType the value to set
         * @return this builder instance
         */
        public Builder operationType(String operationType) {
            this.operationType = operationType;
            return this;
        }

            /**
     * Matches rules referencing at least one destination of this channel type.
     */
        private com.oracle.aidataplatform.dp.model.NotificationRuleDestinationType destinationType = null;

        /**
         * Matches rules referencing at least one destination of this channel type.
         * @param destinationType the value to set
         * @return this builder instance
         */
        public Builder destinationType(com.oracle.aidataplatform.dp.model.NotificationRuleDestinationType destinationType) {
            this.destinationType = destinationType;
            return this;
        }

            /**
     * ENABLED matches isEnabled=true; DISABLED matches isEnabled=false. This is not lifecycleState.
     */
        private com.oracle.aidataplatform.dp.model.NotificationRuleStatus status = null;

        /**
         * ENABLED matches isEnabled=true; DISABLED matches isEnabled=false. This is not lifecycleState.
         * @param status the value to set
         * @return this builder instance
         */
        public Builder status(com.oracle.aidataplatform.dp.model.NotificationRuleStatus status) {
            this.status = status;
            return this;
        }

            /**
     * Case-insensitive literal substring filter for the rule display name.
     */
        private String displayNameContains = null;

        /**
         * Case-insensitive literal substring filter for the rule display name.
         * @param displayNameContains the value to set
         * @return this builder instance
         */
        public Builder displayNameContains(String displayNameContains) {
            this.displayNameContains = displayNameContains;
            return this;
        }

            /**
     * For list pagination. The value of the opc-next-page response header from the previous
* "List" call. For important details about how pagination works, see
* [List Pagination]({{DOC_SERVER_URL}}/iaas/Content/API/Concepts/usingapi.htm#nine).
* 
     */
        private String page = null;

        /**
         * For list pagination. The value of the opc-next-page response header from the previous
* "List" call. For important details about how pagination works, see
* [List Pagination]({{DOC_SERVER_URL}}/iaas/Content/API/Concepts/usingapi.htm#nine).
* 
         * @param page the value to set
         * @return this builder instance
         */
        public Builder page(String page) {
            this.page = page;
            return this;
        }

            /**
     * Maximum number of rules in a page.
     */
        private Integer limit = null;

        /**
         * Maximum number of rules in a page.
         * @param limit the value to set
         * @return this builder instance
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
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
        public Builder copy(ListNotificationRulesRequest o) {
            aiDataPlatformId(o.getAiDataPlatformId());notificationType(o.getNotificationType());resourceType(o.getResourceType());operationType(o.getOperationType());destinationType(o.getDestinationType());status(o.getStatus());displayNameContains(o.getDisplayNameContains());page(o.getPage());limit(o.getLimit());opcRequestId(o.getOpcRequestId());
            invocationCallback(o.getInvocationCallback());
            retryConfiguration(o.getRetryConfiguration());
            return this;
        }

        /**
         * Build the instance of ListNotificationRulesRequest as configured by this builder
         *
         * Note that this method takes calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * This is the preferred method to build an instance.
         *
         * @return instance of ListNotificationRulesRequest
         */
        public ListNotificationRulesRequest build() {
            ListNotificationRulesRequest request = buildWithoutInvocationCallback();
            request.setInvocationCallback(invocationCallback);
            request.setRetryConfiguration(retryConfiguration);
            return request;
        }

        /**
         * Build the instance of ListNotificationRulesRequest as configured by this builder
         *
         * Note that this method does not take calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of ListNotificationRulesRequest
         */
        public ListNotificationRulesRequest buildWithoutInvocationCallback() {
            ListNotificationRulesRequest request = new ListNotificationRulesRequest();
            request.aiDataPlatformId = aiDataPlatformId;
            request.notificationType = notificationType;
            request.resourceType = resourceType;
            request.operationType = operationType;
            request.destinationType = destinationType;
            request.status = status;
            request.displayNameContains = displayNameContains;
            request.page = page;
            request.limit = limit;
            request.opcRequestId = opcRequestId;
            return request;
            // new ListNotificationRulesRequest(aiDataPlatformId, notificationType, resourceType, operationType, destinationType, status, displayNameContains, page, limit, opcRequestId);
        }
    }

    /**
     * Return an instance of {@link Builder} that allows you to modify request properties.
     * @return instance of {@link Builder} that allows you to modify request properties.
     */
    public Builder toBuilder() {
        return new Builder()
            .aiDataPlatformId(aiDataPlatformId)
            .notificationType(notificationType)
            .resourceType(resourceType)
            .operationType(operationType)
            .destinationType(destinationType)
            .status(status)
            .displayNameContains(displayNameContains)
            .page(page)
            .limit(limit)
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
        sb.append(",notificationType=").append(String.valueOf(this.notificationType));
        sb.append(",resourceType=").append(String.valueOf(this.resourceType));
        sb.append(",operationType=").append(String.valueOf(this.operationType));
        sb.append(",destinationType=").append(String.valueOf(this.destinationType));
        sb.append(",status=").append(String.valueOf(this.status));
        sb.append(",displayNameContains=").append(String.valueOf(this.displayNameContains));
        sb.append(",page=").append(String.valueOf(this.page));
        sb.append(",limit=").append(String.valueOf(this.limit));
        sb.append(",opcRequestId=").append(String.valueOf(this.opcRequestId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ListNotificationRulesRequest)) {
            return false;
        }

        ListNotificationRulesRequest other = (ListNotificationRulesRequest) o;
        return super.equals(o)
            && java.util.Objects.equals(this.aiDataPlatformId, other.aiDataPlatformId)
            && java.util.Objects.equals(this.notificationType, other.notificationType)
            && java.util.Objects.equals(this.resourceType, other.resourceType)
            && java.util.Objects.equals(this.operationType, other.operationType)
            && java.util.Objects.equals(this.destinationType, other.destinationType)
            && java.util.Objects.equals(this.status, other.status)
            && java.util.Objects.equals(this.displayNameContains, other.displayNameContains)
            && java.util.Objects.equals(this.page, other.page)
            && java.util.Objects.equals(this.limit, other.limit)
            && java.util.Objects.equals(this.opcRequestId, other.opcRequestId);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.aiDataPlatformId == null ? 43 : this.aiDataPlatformId.hashCode());
        result = (result * PRIME) + (this.notificationType == null ? 43 : this.notificationType.hashCode());
        result = (result * PRIME) + (this.resourceType == null ? 43 : this.resourceType.hashCode());
        result = (result * PRIME) + (this.operationType == null ? 43 : this.operationType.hashCode());
        result = (result * PRIME) + (this.destinationType == null ? 43 : this.destinationType.hashCode());
        result = (result * PRIME) + (this.status == null ? 43 : this.status.hashCode());
        result = (result * PRIME) + (this.displayNameContains == null ? 43 : this.displayNameContains.hashCode());
        result = (result * PRIME) + (this.page == null ? 43 : this.page.hashCode());
        result = (result * PRIME) + (this.limit == null ? 43 : this.limit.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}