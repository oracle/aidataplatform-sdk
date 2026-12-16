// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.requests;

import com.oracle.aidataplatform.dp.model.*;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public class ListNotificationDestinationsRequest extends com.oracle.bmc.requests.BmcRequest<java.lang.Void> {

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
     * Optional selected workspace. It must be accessible to the caller and narrows only
* WORKSPACE destinations. USER-owned and AIDP destinations remain eligible.
* Without a selection, all authorized workspaces are included.
* 
     */
    private String workspaceKey;

    

        /**
     * Optional selected workspace. It must be accessible to the caller and narrows only
* WORKSPACE destinations. USER-owned and AIDP destinations remain eligible.
* Without a selection, all authorized workspaces are included.
* 
     */
    public String getWorkspaceKey() {
        return workspaceKey;
    }
        /**
     * Optional visibility-scope filter, applied within the caller's access.
     */
    private com.oracle.aidataplatform.dp.model.NotificationDestinationVisibilityScope visibilityScope;

        

        /**
     * Optional visibility-scope filter, applied within the caller's access.
     */
    public com.oracle.aidataplatform.dp.model.NotificationDestinationVisibilityScope getVisibilityScope() {
        return visibilityScope;
    }
        /**
     * Optional delivery-channel filter.
     */
    private com.oracle.aidataplatform.dp.model.NotificationDestinationChannelType channelType;

        

        /**
     * Optional delivery-channel filter.
     */
    public com.oracle.aidataplatform.dp.model.NotificationDestinationChannelType getChannelType() {
        return channelType;
    }
        /**
     * Optional enabled-state filter.
     */
    private Boolean isEnabled;

    

        /**
     * Optional enabled-state filter.
     */
    public Boolean getIsEnabled() {
        return isEnabled;
    }
        /**
     * Exact display-name filter.
     */
    private String displayName;

    

        /**
     * Exact display-name filter.
     */
    public String getDisplayName() {
        return displayName;
    }
        /**
     * Case-insensitive display-name substring filter.
     */
    private String displayNameContains;

    

        /**
     * Case-insensitive display-name substring filter.
     */
    public String getDisplayNameContains() {
        return displayNameContains;
    }
        /**
     * Maximum number of summaries returned in a page.
     */
    private Integer limit;

    

        /**
     * Maximum number of summaries returned in a page.
     */
    public Integer getLimit() {
        return limit;
    }
        /**
     * Sort field; destination key is a deterministic tie breaker.
     */
    private SortBy sortBy;

        /**
     * Sort field; destination key is a deterministic tie breaker.
     **/
    public enum SortBy implements com.oracle.bmc.http.internal.BmcEnum {
        TimeCreated("timeCreated"),
        DisplayName("displayName"),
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
     * Sort field; destination key is a deterministic tie breaker.
     */
    public SortBy getSortBy() {
        return sortBy;
    }
        /**
     * Defaults to DESC for timeCreated and ASC for displayName.
     */
    private SortOrder sortOrder;

        /**
     * Defaults to DESC for timeCreated and ASC for displayName.
     **/
    public enum SortOrder implements com.oracle.bmc.http.internal.BmcEnum {
        Asc("ASC"),
        Desc("DESC"),
        ;

        

        private final String value;
        private static java.util.Map<String, SortOrder> map;

        static {
            map = new java.util.HashMap<>();
            for (SortOrder v : SortOrder.values()) {
                    map.put(v.getValue(), v);
                
            }
        }

        SortOrder(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static SortOrder create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            throw new IllegalArgumentException("Invalid SortOrder: " + key);
        }
    };

        /**
     * Defaults to DESC for timeCreated and ASC for displayName.
     */
    public SortOrder getSortOrder() {
        return sortOrder;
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
    

    public static class Builder implements com.oracle.bmc.requests.BmcRequest.Builder<ListNotificationDestinationsRequest, java.lang.Void> {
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
     * Optional selected workspace. It must be accessible to the caller and narrows only
* WORKSPACE destinations. USER-owned and AIDP destinations remain eligible.
* Without a selection, all authorized workspaces are included.
* 
     */
        private String workspaceKey = null;

        /**
         * Optional selected workspace. It must be accessible to the caller and narrows only
* WORKSPACE destinations. USER-owned and AIDP destinations remain eligible.
* Without a selection, all authorized workspaces are included.
* 
         * @param workspaceKey the value to set
         * @return this builder instance
         */
        public Builder workspaceKey(String workspaceKey) {
            this.workspaceKey = workspaceKey;
            return this;
        }

            /**
     * Optional visibility-scope filter, applied within the caller's access.
     */
        private com.oracle.aidataplatform.dp.model.NotificationDestinationVisibilityScope visibilityScope = null;

        /**
         * Optional visibility-scope filter, applied within the caller's access.
         * @param visibilityScope the value to set
         * @return this builder instance
         */
        public Builder visibilityScope(com.oracle.aidataplatform.dp.model.NotificationDestinationVisibilityScope visibilityScope) {
            this.visibilityScope = visibilityScope;
            return this;
        }

            /**
     * Optional delivery-channel filter.
     */
        private com.oracle.aidataplatform.dp.model.NotificationDestinationChannelType channelType = null;

        /**
         * Optional delivery-channel filter.
         * @param channelType the value to set
         * @return this builder instance
         */
        public Builder channelType(com.oracle.aidataplatform.dp.model.NotificationDestinationChannelType channelType) {
            this.channelType = channelType;
            return this;
        }

            /**
     * Optional enabled-state filter.
     */
        private Boolean isEnabled = null;

        /**
         * Optional enabled-state filter.
         * @param isEnabled the value to set
         * @return this builder instance
         */
        public Builder isEnabled(Boolean isEnabled) {
            this.isEnabled = isEnabled;
            return this;
        }

            /**
     * Exact display-name filter.
     */
        private String displayName = null;

        /**
         * Exact display-name filter.
         * @param displayName the value to set
         * @return this builder instance
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

            /**
     * Case-insensitive display-name substring filter.
     */
        private String displayNameContains = null;

        /**
         * Case-insensitive display-name substring filter.
         * @param displayNameContains the value to set
         * @return this builder instance
         */
        public Builder displayNameContains(String displayNameContains) {
            this.displayNameContains = displayNameContains;
            return this;
        }

            /**
     * Maximum number of summaries returned in a page.
     */
        private Integer limit = null;

        /**
         * Maximum number of summaries returned in a page.
         * @param limit the value to set
         * @return this builder instance
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

            /**
     * Sort field; destination key is a deterministic tie breaker.
     */
        private SortBy sortBy = null;

        /**
         * Sort field; destination key is a deterministic tie breaker.
         * @param sortBy the value to set
         * @return this builder instance
         */
        public Builder sortBy(SortBy sortBy) {
            this.sortBy = sortBy;
            return this;
        }

            /**
     * Defaults to DESC for timeCreated and ASC for displayName.
     */
        private SortOrder sortOrder = null;

        /**
         * Defaults to DESC for timeCreated and ASC for displayName.
         * @param sortOrder the value to set
         * @return this builder instance
         */
        public Builder sortOrder(SortOrder sortOrder) {
            this.sortOrder = sortOrder;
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
        public Builder copy(ListNotificationDestinationsRequest o) {
            aiDataPlatformId(o.getAiDataPlatformId());workspaceKey(o.getWorkspaceKey());visibilityScope(o.getVisibilityScope());channelType(o.getChannelType());isEnabled(o.getIsEnabled());displayName(o.getDisplayName());displayNameContains(o.getDisplayNameContains());limit(o.getLimit());sortBy(o.getSortBy());sortOrder(o.getSortOrder());page(o.getPage());opcRequestId(o.getOpcRequestId());
            invocationCallback(o.getInvocationCallback());
            retryConfiguration(o.getRetryConfiguration());
            return this;
        }

        /**
         * Build the instance of ListNotificationDestinationsRequest as configured by this builder
         *
         * Note that this method takes calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * This is the preferred method to build an instance.
         *
         * @return instance of ListNotificationDestinationsRequest
         */
        public ListNotificationDestinationsRequest build() {
            ListNotificationDestinationsRequest request = buildWithoutInvocationCallback();
            request.setInvocationCallback(invocationCallback);
            request.setRetryConfiguration(retryConfiguration);
            return request;
        }

        /**
         * Build the instance of ListNotificationDestinationsRequest as configured by this builder
         *
         * Note that this method does not take calls to {@link Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of ListNotificationDestinationsRequest
         */
        public ListNotificationDestinationsRequest buildWithoutInvocationCallback() {
            ListNotificationDestinationsRequest request = new ListNotificationDestinationsRequest();
            request.aiDataPlatformId = aiDataPlatformId;
            request.workspaceKey = workspaceKey;
            request.visibilityScope = visibilityScope;
            request.channelType = channelType;
            request.isEnabled = isEnabled;
            request.displayName = displayName;
            request.displayNameContains = displayNameContains;
            request.limit = limit;
            request.sortBy = sortBy;
            request.sortOrder = sortOrder;
            request.page = page;
            request.opcRequestId = opcRequestId;
            return request;
            // new ListNotificationDestinationsRequest(aiDataPlatformId, workspaceKey, visibilityScope, channelType, isEnabled, displayName, displayNameContains, limit, sortBy, sortOrder, page, opcRequestId);
        }
    }

    /**
     * Return an instance of {@link Builder} that allows you to modify request properties.
     * @return instance of {@link Builder} that allows you to modify request properties.
     */
    public Builder toBuilder() {
        return new Builder()
            .aiDataPlatformId(aiDataPlatformId)
            .workspaceKey(workspaceKey)
            .visibilityScope(visibilityScope)
            .channelType(channelType)
            .isEnabled(isEnabled)
            .displayName(displayName)
            .displayNameContains(displayNameContains)
            .limit(limit)
            .sortBy(sortBy)
            .sortOrder(sortOrder)
            .page(page)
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
        sb.append(",workspaceKey=").append(String.valueOf(this.workspaceKey));
        sb.append(",visibilityScope=").append(String.valueOf(this.visibilityScope));
        sb.append(",channelType=").append(String.valueOf(this.channelType));
        sb.append(",isEnabled=").append(String.valueOf(this.isEnabled));
        sb.append(",displayName=").append(String.valueOf(this.displayName));
        sb.append(",displayNameContains=").append(String.valueOf(this.displayNameContains));
        sb.append(",limit=").append(String.valueOf(this.limit));
        sb.append(",sortBy=").append(String.valueOf(this.sortBy));
        sb.append(",sortOrder=").append(String.valueOf(this.sortOrder));
        sb.append(",page=").append(String.valueOf(this.page));
        sb.append(",opcRequestId=").append(String.valueOf(this.opcRequestId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ListNotificationDestinationsRequest)) {
            return false;
        }

        ListNotificationDestinationsRequest other = (ListNotificationDestinationsRequest) o;
        return super.equals(o)
            && java.util.Objects.equals(this.aiDataPlatformId, other.aiDataPlatformId)
            && java.util.Objects.equals(this.workspaceKey, other.workspaceKey)
            && java.util.Objects.equals(this.visibilityScope, other.visibilityScope)
            && java.util.Objects.equals(this.channelType, other.channelType)
            && java.util.Objects.equals(this.isEnabled, other.isEnabled)
            && java.util.Objects.equals(this.displayName, other.displayName)
            && java.util.Objects.equals(this.displayNameContains, other.displayNameContains)
            && java.util.Objects.equals(this.limit, other.limit)
            && java.util.Objects.equals(this.sortBy, other.sortBy)
            && java.util.Objects.equals(this.sortOrder, other.sortOrder)
            && java.util.Objects.equals(this.page, other.page)
            && java.util.Objects.equals(this.opcRequestId, other.opcRequestId);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.aiDataPlatformId == null ? 43 : this.aiDataPlatformId.hashCode());
        result = (result * PRIME) + (this.workspaceKey == null ? 43 : this.workspaceKey.hashCode());
        result = (result * PRIME) + (this.visibilityScope == null ? 43 : this.visibilityScope.hashCode());
        result = (result * PRIME) + (this.channelType == null ? 43 : this.channelType.hashCode());
        result = (result * PRIME) + (this.isEnabled == null ? 43 : this.isEnabled.hashCode());
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result = (result * PRIME) + (this.displayNameContains == null ? 43 : this.displayNameContains.hashCode());
        result = (result * PRIME) + (this.limit == null ? 43 : this.limit.hashCode());
        result = (result * PRIME) + (this.sortBy == null ? 43 : this.sortBy.hashCode());
        result = (result * PRIME) + (this.sortOrder == null ? 43 : this.sortOrder.hashCode());
        result = (result * PRIME) + (this.page == null ? 43 : this.page.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}