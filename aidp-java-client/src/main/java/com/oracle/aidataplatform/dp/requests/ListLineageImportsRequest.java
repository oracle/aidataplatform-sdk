// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.requests;

import com.oracle.aidataplatform.dp.model.*;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public class ListLineageImportsRequest extends com.oracle.bmc.requests.BmcRequest<java.lang.Void> {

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
     * Filter imports by lifecycle state.
     */
    private com.oracle.aidataplatform.dp.model.LineageImportLifecycleState lifecycleState;

        

        /**
     * Filter imports by lifecycle state.
     */
    public com.oracle.aidataplatform.dp.model.LineageImportLifecycleState getLifecycleState() {
        return lifecycleState;
    }
        /**
     * Filter imports by producer name substring.
     */
    private String producerNameContains;

    

        /**
     * Filter imports by producer name substring.
     */
    public String getProducerNameContains() {
        return producerNameContains;
    }
        /**
     * Filter imports by producer URI.
     */
    private String producerUri;

    

        /**
     * Filter imports by producer URI.
     */
    public String getProducerUri() {
        return producerUri;
    }
        /**
     * Filter imports by OpenLineage job namespace.
     */
    private String jobNamespace;

    

        /**
     * Filter imports by OpenLineage job namespace.
     */
    public String getJobNamespace() {
        return jobNamespace;
    }
        /**
     * Inclusive lower bound on timeCreated in RFC 3339 format. If omitted, no lower time bound is applied.
     */
    private java.util.Date timeBegin;

    

        /**
     * Inclusive lower bound on timeCreated in RFC 3339 format. If omitted, no lower time bound is applied.
     */
    public java.util.Date getTimeBegin() {
        return timeBegin;
    }
        /**
     * Inclusive upper bound on timeCreated in RFC 3339 format. If omitted, no upper time bound is applied.
     */
    private java.util.Date timeEnd;

    

        /**
     * Inclusive upper bound on timeCreated in RFC 3339 format. If omitted, no upper time bound is applied.
     */
    public java.util.Date getTimeEnd() {
        return timeEnd;
    }
        /**
     * Maximum number of lineage import results to return in a single response.
     */
    private Integer limit;

    

        /**
     * Maximum number of lineage import results to return in a single response.
     */
    public Integer getLimit() {
        return limit;
    }
        /**
     * The value of the {@code opc-next-page} response header from the previous list request.
     */
    private String page;

    

        /**
     * The value of the {@code opc-next-page} response header from the previous list request.
     */
    public String getPage() {
        return page;
    }
        /**
     * The sort order to use, either ascending ({@code ASC}) or descending ({@code DESC}).
     */
    private com.oracle.aidataplatform.dp.model.SortOrder sortOrder;

        

        /**
     * The sort order to use, either ascending ({@code ASC}) or descending ({@code DESC}).
     */
    public com.oracle.aidataplatform.dp.model.SortOrder getSortOrder() {
        return sortOrder;
    }
        /**
     * Field used to order returned lineage imports.
     */
    private SortBy sortBy;

        /**
     * Field used to order returned lineage imports.
     **/
    public enum SortBy implements com.oracle.bmc.http.internal.BmcEnum {
        TimeCreated("timeCreated"),
        ;

        

        private final String value;
        private static java.util.Map<String, SortBy> map;

        static {
            map = new java.util.HashMap<>();
            for (SortBy v : SortBy.values()) {
                    map.put(v.getValue(), v);
                
            }
        }

        SortBy(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static SortBy create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            throw new IllegalArgumentException("Invalid SortBy: " + key);
        }
    };

        /**
     * Field used to order returned lineage imports.
     */
    public SortBy getSortBy() {
        return sortBy;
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
    

    public static class Builder implements com.oracle.bmc.requests.BmcRequest.Builder<ListLineageImportsRequest, java.lang.Void> {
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
     * Filter imports by lifecycle state.
     */
        private com.oracle.aidataplatform.dp.model.LineageImportLifecycleState lifecycleState = null;

        /**
         * Filter imports by lifecycle state.
         * @param lifecycleState the value to set
         * @return this builder instance
         */
        public Builder lifecycleState(com.oracle.aidataplatform.dp.model.LineageImportLifecycleState lifecycleState) {
            this.lifecycleState = lifecycleState;
            return this;
        }

            /**
     * Filter imports by producer name substring.
     */
        private String producerNameContains = null;

        /**
         * Filter imports by producer name substring.
         * @param producerNameContains the value to set
         * @return this builder instance
         */
        public Builder producerNameContains(String producerNameContains) {
            this.producerNameContains = producerNameContains;
            return this;
        }

            /**
     * Filter imports by producer URI.
     */
        private String producerUri = null;

        /**
         * Filter imports by producer URI.
         * @param producerUri the value to set
         * @return this builder instance
         */
        public Builder producerUri(String producerUri) {
            this.producerUri = producerUri;
            return this;
        }

            /**
     * Filter imports by OpenLineage job namespace.
     */
        private String jobNamespace = null;

        /**
         * Filter imports by OpenLineage job namespace.
         * @param jobNamespace the value to set
         * @return this builder instance
         */
        public Builder jobNamespace(String jobNamespace) {
            this.jobNamespace = jobNamespace;
            return this;
        }

            /**
     * Inclusive lower bound on timeCreated in RFC 3339 format. If omitted, no lower time bound is applied.
     */
        private java.util.Date timeBegin = null;

        /**
         * Inclusive lower bound on timeCreated in RFC 3339 format. If omitted, no lower time bound is applied.
         * @param timeBegin the value to set
         * @return this builder instance
         */
        public Builder timeBegin(java.util.Date timeBegin) {
            this.timeBegin = timeBegin;
            return this;
        }

            /**
     * Inclusive upper bound on timeCreated in RFC 3339 format. If omitted, no upper time bound is applied.
     */
        private java.util.Date timeEnd = null;

        /**
         * Inclusive upper bound on timeCreated in RFC 3339 format. If omitted, no upper time bound is applied.
         * @param timeEnd the value to set
         * @return this builder instance
         */
        public Builder timeEnd(java.util.Date timeEnd) {
            this.timeEnd = timeEnd;
            return this;
        }

            /**
     * Maximum number of lineage import results to return in a single response.
     */
        private Integer limit = null;

        /**
         * Maximum number of lineage import results to return in a single response.
         * @param limit the value to set
         * @return this builder instance
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

            /**
     * The value of the {@code opc-next-page} response header from the previous list request.
     */
        private String page = null;

        /**
         * The value of the {@code opc-next-page} response header from the previous list request.
         * @param page the value to set
         * @return this builder instance
         */
        public Builder page(String page) {
            this.page = page;
            return this;
        }

            /**
     * The sort order to use, either ascending ({@code ASC}) or descending ({@code DESC}).
     */
        private com.oracle.aidataplatform.dp.model.SortOrder sortOrder = null;

        /**
         * The sort order to use, either ascending ({@code ASC}) or descending ({@code DESC}).
         * @param sortOrder the value to set
         * @return this builder instance
         */
        public Builder sortOrder(com.oracle.aidataplatform.dp.model.SortOrder sortOrder) {
            this.sortOrder = sortOrder;
            return this;
        }

            /**
     * Field used to order returned lineage imports.
     */
        private SortBy sortBy = null;

        /**
         * Field used to order returned lineage imports.
         * @param sortBy the value to set
         * @return this builder instance
         */
        public Builder sortBy(SortBy sortBy) {
            this.sortBy = sortBy;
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
        public Builder copy(ListLineageImportsRequest o) {
            aiDataPlatformId(o.getAiDataPlatformId());lifecycleState(o.getLifecycleState());producerNameContains(o.getProducerNameContains());producerUri(o.getProducerUri());jobNamespace(o.getJobNamespace());timeBegin(o.getTimeBegin());timeEnd(o.getTimeEnd());limit(o.getLimit());page(o.getPage());sortOrder(o.getSortOrder());sortBy(o.getSortBy());opcRequestId(o.getOpcRequestId());
            invocationCallback(o.getInvocationCallback());
            retryConfiguration(o.getRetryConfiguration());
            return this;
        }

        /**
         * Build the instance of ListLineageImportsRequest as configured by this builder
         *
         * Note that this method takes calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * This is the preferred method to build an instance.
         *
         * @return instance of ListLineageImportsRequest
         */
        public ListLineageImportsRequest build() {
            ListLineageImportsRequest request = buildWithoutInvocationCallback();
            request.setInvocationCallback(invocationCallback);
            request.setRetryConfiguration(retryConfiguration);
            return request;
        }

        /**
         * Build the instance of ListLineageImportsRequest as configured by this builder
         *
         * Note that this method does not take calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of ListLineageImportsRequest
         */
        public ListLineageImportsRequest buildWithoutInvocationCallback() {
            ListLineageImportsRequest request = new ListLineageImportsRequest();
            request.aiDataPlatformId = aiDataPlatformId;
            request.lifecycleState = lifecycleState;
            request.producerNameContains = producerNameContains;
            request.producerUri = producerUri;
            request.jobNamespace = jobNamespace;
            request.timeBegin = timeBegin;
            request.timeEnd = timeEnd;
            request.limit = limit;
            request.page = page;
            request.sortOrder = sortOrder;
            request.sortBy = sortBy;
            request.opcRequestId = opcRequestId;
            return request;
            // new ListLineageImportsRequest(aiDataPlatformId, lifecycleState, producerNameContains, producerUri, jobNamespace, timeBegin, timeEnd, limit, page, sortOrder, sortBy, opcRequestId);
        }
    }

    /**
     * Return an instance of {@link Builder} that allows you to modify request properties.
     * @return instance of {@link Builder} that allows you to modify request properties.
     */
    public Builder toBuilder() {
        return new Builder()
            .aiDataPlatformId(aiDataPlatformId)
            .lifecycleState(lifecycleState)
            .producerNameContains(producerNameContains)
            .producerUri(producerUri)
            .jobNamespace(jobNamespace)
            .timeBegin(timeBegin)
            .timeEnd(timeEnd)
            .limit(limit)
            .page(page)
            .sortOrder(sortOrder)
            .sortBy(sortBy)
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
        sb.append(",lifecycleState=").append(String.valueOf(this.lifecycleState));
        sb.append(",producerNameContains=").append(String.valueOf(this.producerNameContains));
        sb.append(",producerUri=").append(String.valueOf(this.producerUri));
        sb.append(",jobNamespace=").append(String.valueOf(this.jobNamespace));
        sb.append(",timeBegin=").append(String.valueOf(this.timeBegin));
        sb.append(",timeEnd=").append(String.valueOf(this.timeEnd));
        sb.append(",limit=").append(String.valueOf(this.limit));
        sb.append(",page=").append(String.valueOf(this.page));
        sb.append(",sortOrder=").append(String.valueOf(this.sortOrder));
        sb.append(",sortBy=").append(String.valueOf(this.sortBy));
        sb.append(",opcRequestId=").append(String.valueOf(this.opcRequestId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ListLineageImportsRequest)) {
            return false;
        }

        ListLineageImportsRequest other = (ListLineageImportsRequest) o;
        return super.equals(o)
            && java.util.Objects.equals(this.aiDataPlatformId, other.aiDataPlatformId)
            && java.util.Objects.equals(this.lifecycleState, other.lifecycleState)
            && java.util.Objects.equals(this.producerNameContains, other.producerNameContains)
            && java.util.Objects.equals(this.producerUri, other.producerUri)
            && java.util.Objects.equals(this.jobNamespace, other.jobNamespace)
            && java.util.Objects.equals(this.timeBegin, other.timeBegin)
            && java.util.Objects.equals(this.timeEnd, other.timeEnd)
            && java.util.Objects.equals(this.limit, other.limit)
            && java.util.Objects.equals(this.page, other.page)
            && java.util.Objects.equals(this.sortOrder, other.sortOrder)
            && java.util.Objects.equals(this.sortBy, other.sortBy)
            && java.util.Objects.equals(this.opcRequestId, other.opcRequestId);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.aiDataPlatformId == null ? 43 : this.aiDataPlatformId.hashCode());
        result = (result * PRIME) + (this.lifecycleState == null ? 43 : this.lifecycleState.hashCode());
        result = (result * PRIME) + (this.producerNameContains == null ? 43 : this.producerNameContains.hashCode());
        result = (result * PRIME) + (this.producerUri == null ? 43 : this.producerUri.hashCode());
        result = (result * PRIME) + (this.jobNamespace == null ? 43 : this.jobNamespace.hashCode());
        result = (result * PRIME) + (this.timeBegin == null ? 43 : this.timeBegin.hashCode());
        result = (result * PRIME) + (this.timeEnd == null ? 43 : this.timeEnd.hashCode());
        result = (result * PRIME) + (this.limit == null ? 43 : this.limit.hashCode());
        result = (result * PRIME) + (this.page == null ? 43 : this.page.hashCode());
        result = (result * PRIME) + (this.sortOrder == null ? 43 : this.sortOrder.hashCode());
        result = (result * PRIME) + (this.sortBy == null ? 43 : this.sortBy.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}