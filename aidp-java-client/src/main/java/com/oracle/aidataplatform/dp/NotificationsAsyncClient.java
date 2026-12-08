// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp;

import com.oracle.bmc.util.internal.Validate;
import com.oracle.aidataplatform.dp.requests.*;
import com.oracle.aidataplatform.dp.responses.*;

import java.util.Objects;

/**
* Async client implementation for Notifications service. <br/>
* There are two ways to use async client:
* 1. Use AsyncHandler: using AsyncHandler, if the response to the call is an {@link java.io.InputStream}, like
* getObject Api in object storage service, developers need to process the stream in AsyncHandler, and not anywhere else, 
* because the stream will be closed right after the AsyncHandler is invoked. <br/>
* 2. Use Java Future: using Java Future, developers need to close the stream after they are done with the Java Future.<br/>
* Accessing the result should be done in a mutually exclusive manner, either through the Future or the AsyncHandler,
* but not both.  If the Future is used, the caller should pass in null as the AsyncHandler.  If the AsyncHandler
* is used, it is still safe to use the Future to determine whether or not the request was completed via
* Future.isDone/isCancelled.<br/>
* Please refer to https://github.com/oracle/oci-java-sdk/blob/master/bmc-examples/src/main/java/ResteasyClientWithObjectStorageExample.java
*/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public class NotificationsAsyncClient extends com.oracle.bmc.http.internal.BaseAsyncClient implements NotificationsAsync {
    /**
     * Service instance for Notifications.
     */
    public static final com.oracle.bmc.Service SERVICE = com.oracle.bmc.Services.serviceBuilder().serviceName("NOTIFICATIONS").serviceEndpointPrefix("datahub-dp").serviceEndpointTemplate("https://datalake.{region}.oci.{secondLevelDomain}").build();

    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(NotificationsAsyncClient.class);

    NotificationsAsyncClient (
            com.oracle.bmc.common.ClientBuilderBase<?, ?> builder,
            com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider) {
        super(
            builder,
            authenticationDetailsProvider
        );
    }


    
    /**
     * Create a builder for this client.
     * @return builder
     */
    public static Builder builder() {
        return new Builder(SERVICE);
    }

    /**
     * Builder class for this client. The "authenticationDetailsProvider" is required and must be passed to the
     * {@link #build(AbstractAuthenticationDetailsProvider)} method.
     */
    public static class Builder extends com.oracle.bmc.common.RegionalClientBuilder<Builder, NotificationsAsyncClient> {
        private Builder(com.oracle.bmc.Service service) {
            super(service);
            final String packageName = "dp";
com.oracle.bmc.internal.Alloy.throwDisabledServiceExceptionIfAppropriate(packageName);
            requestSignerFactory = new com.oracle.bmc.http.signing.internal.DefaultRequestSignerFactory(com.oracle.bmc.http.signing.SigningStrategy.STANDARD);
        }

        /**
         * Build the client.
         * @param authenticationDetailsProvider authentication details provider
         * @return the client
         */
        public NotificationsAsyncClient build(@jakarta.annotation.Nonnull com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider) {
            return new NotificationsAsyncClient(this, authenticationDetailsProvider);
        }
    }

    @Override
    public void setRegion(com.oracle.bmc.Region region) {
        super.setRegion(region);
    }

    @Override
    public void setRegion(String regionId) {
        super.setRegion(regionId);
    }

    @Override
    
    public java.util.concurrent.Future<CreateNotificationDestinationResponse> createNotificationDestination(CreateNotificationDestinationRequest request, final com.oracle.bmc.responses.AsyncHandler<CreateNotificationDestinationRequest, CreateNotificationDestinationResponse> handler) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        Objects.requireNonNull(request.getCreateNotificationDestinationDetails(), "createNotificationDestinationDetails is required");
        


return clientCall(request, CreateNotificationDestinationResponse::builder)
        .logger(LOG, "createNotificationDestination")
        .serviceDetails("Notifications", "CreateNotificationDestination", "")
        .method(com.oracle.bmc.http.client.Method.POST)
        .requestBuilder(CreateNotificationDestinationRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("notificationDestinations")
        .accept("application/json")
                
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        
        .hasBody()
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationDestination.class, CreateNotificationDestinationResponse.Builder::notificationDestination)
                .handleResponseHeaderString("opc-request-id", 
            CreateNotificationDestinationResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            CreateNotificationDestinationResponse.Builder::etag)
.callAsync(handler);
    }

    @Override
    
    public java.util.concurrent.Future<CreateNotificationRuleResponse> createNotificationRule(CreateNotificationRuleRequest request, final com.oracle.bmc.responses.AsyncHandler<CreateNotificationRuleRequest, CreateNotificationRuleResponse> handler) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        Objects.requireNonNull(request.getCreateNotificationRuleDetails(), "createNotificationRuleDetails is required");
        


return clientCall(request, CreateNotificationRuleResponse::builder)
        .logger(LOG, "createNotificationRule")
        .serviceDetails("Notifications", "CreateNotificationRule", "")
        .method(com.oracle.bmc.http.client.Method.POST)
        .requestBuilder(CreateNotificationRuleRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("notificationRules")
        .accept("application/json")
                
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        
        .hasBody()
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationRule.class, CreateNotificationRuleResponse.Builder::notificationRule)
                .handleResponseHeaderString("opc-request-id", 
            CreateNotificationRuleResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            CreateNotificationRuleResponse.Builder::etag)
.callAsync(handler);
    }

    @Override
    
    public java.util.concurrent.Future<DeleteNotificationDestinationResponse> deleteNotificationDestination(DeleteNotificationDestinationRequest request, final com.oracle.bmc.responses.AsyncHandler<DeleteNotificationDestinationRequest, DeleteNotificationDestinationResponse> handler) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getNotificationDestinationKey(), "notificationDestinationKey must not be blank");


return clientCall(request, DeleteNotificationDestinationResponse::builder)
        .logger(LOG, "deleteNotificationDestination")
        .serviceDetails("Notifications", "DeleteNotificationDestination", "")
        .method(com.oracle.bmc.http.client.Method.DELETE)
        .requestBuilder(DeleteNotificationDestinationRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("notificationDestinations").appendPathParam(request.getNotificationDestinationKey())
        .accept("application/json")
                
                .appendHeader("if-match", request.getIfMatch())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        
        
                .handleResponseHeaderString("opc-request-id", 
            DeleteNotificationDestinationResponse.Builder::opcRequestId)
.callAsync(handler);
    }

    @Override
    
    public java.util.concurrent.Future<DeleteNotificationRuleResponse> deleteNotificationRule(DeleteNotificationRuleRequest request, final com.oracle.bmc.responses.AsyncHandler<DeleteNotificationRuleRequest, DeleteNotificationRuleResponse> handler) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getNotificationRuleKey(), "notificationRuleKey must not be blank");


return clientCall(request, DeleteNotificationRuleResponse::builder)
        .logger(LOG, "deleteNotificationRule")
        .serviceDetails("Notifications", "DeleteNotificationRule", "")
        .method(com.oracle.bmc.http.client.Method.DELETE)
        .requestBuilder(DeleteNotificationRuleRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("notificationRules").appendPathParam(request.getNotificationRuleKey())
        .accept("application/json")
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        
        
                .handleResponseHeaderString("opc-request-id", 
            DeleteNotificationRuleResponse.Builder::opcRequestId)
.callAsync(handler);
    }

    @Override
    
    public java.util.concurrent.Future<GetNotificationDestinationResponse> getNotificationDestination(GetNotificationDestinationRequest request, final com.oracle.bmc.responses.AsyncHandler<GetNotificationDestinationRequest, GetNotificationDestinationResponse> handler) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getNotificationDestinationKey(), "notificationDestinationKey must not be blank");


return clientCall(request, GetNotificationDestinationResponse::builder)
        .logger(LOG, "getNotificationDestination")
        .serviceDetails("Notifications", "GetNotificationDestination", "")
        .method(com.oracle.bmc.http.client.Method.GET)
        .requestBuilder(GetNotificationDestinationRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("notificationDestinations").appendPathParam(request.getNotificationDestinationKey())
        .accept("application/json")
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        
        
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationDestination.class, GetNotificationDestinationResponse.Builder::notificationDestination)
                .handleResponseHeaderString("opc-request-id", 
            GetNotificationDestinationResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            GetNotificationDestinationResponse.Builder::etag)
.callAsync(handler);
    }

    @Override
    
    public java.util.concurrent.Future<GetNotificationRuleResponse> getNotificationRule(GetNotificationRuleRequest request, final com.oracle.bmc.responses.AsyncHandler<GetNotificationRuleRequest, GetNotificationRuleResponse> handler) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getNotificationRuleKey(), "notificationRuleKey must not be blank");


return clientCall(request, GetNotificationRuleResponse::builder)
        .logger(LOG, "getNotificationRule")
        .serviceDetails("Notifications", "GetNotificationRule", "")
        .method(com.oracle.bmc.http.client.Method.GET)
        .requestBuilder(GetNotificationRuleRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("notificationRules").appendPathParam(request.getNotificationRuleKey())
        .accept("application/json")
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        
        
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationRule.class, GetNotificationRuleResponse.Builder::notificationRule)
                .handleResponseHeaderString("opc-request-id", 
            GetNotificationRuleResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            GetNotificationRuleResponse.Builder::etag)
.callAsync(handler);
    }

    @Override
    
    public java.util.concurrent.Future<ListNotificationDestinationsResponse> listNotificationDestinations(ListNotificationDestinationsRequest request, final com.oracle.bmc.responses.AsyncHandler<ListNotificationDestinationsRequest, ListNotificationDestinationsResponse> handler) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");


return clientCall(request, ListNotificationDestinationsResponse::builder)
        .logger(LOG, "listNotificationDestinations")
        .serviceDetails("Notifications", "ListNotificationDestinations", "")
        .method(com.oracle.bmc.http.client.Method.GET)
        .requestBuilder(ListNotificationDestinationsRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("notificationDestinations")
            
                
                    
                    .appendQueryParam("workspaceKey", request.getWorkspaceKey())
            
                
                    .appendEnumQueryParam("visibilityScope", request.getVisibilityScope())
                    
            
                
                    .appendEnumQueryParam("channelType", request.getChannelType())
                    
            
                
                    
                    .appendQueryParam("isEnabled", request.getIsEnabled())
            
                
                    
                    .appendQueryParam("displayName", request.getDisplayName())
            
                
                    
                    .appendQueryParam("displayNameContains", request.getDisplayNameContains())
            
                
                    
                    .appendQueryParam("limit", request.getLimit())
            
                
                    .appendEnumQueryParam("sortBy", request.getSortBy())
                    
            
                
                    .appendEnumQueryParam("sortOrder", request.getSortOrder())
                    
            
                
                    
                    .appendQueryParam("page", request.getPage())
        .accept("application/json")
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        
        
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationDestinationCollection.class, ListNotificationDestinationsResponse.Builder::notificationDestinationCollection)
                .handleResponseHeaderString("opc-request-id", 
            ListNotificationDestinationsResponse.Builder::opcRequestId)
                .handleResponseHeaderString("opc-next-page", 
            ListNotificationDestinationsResponse.Builder::opcNextPage)
                .handleResponseHeaderString("opc-prev-page", 
            ListNotificationDestinationsResponse.Builder::opcPrevPage)
                .handleResponseHeaderInteger("opc-total-items", 
            ListNotificationDestinationsResponse.Builder::opcTotalItems)
.callAsync(handler);
    }

    @Override
    
    public java.util.concurrent.Future<ListNotificationRulesResponse> listNotificationRules(ListNotificationRulesRequest request, final com.oracle.bmc.responses.AsyncHandler<ListNotificationRulesRequest, ListNotificationRulesResponse> handler) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");


return clientCall(request, ListNotificationRulesResponse::builder)
        .logger(LOG, "listNotificationRules")
        .serviceDetails("Notifications", "ListNotificationRules", "")
        .method(com.oracle.bmc.http.client.Method.GET)
        .requestBuilder(ListNotificationRulesRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("notificationRules")
            
                
                    .appendEnumQueryParam("notificationType", request.getNotificationType())
                    
            
                
                    
                    .appendQueryParam("resourceType", request.getResourceType())
            
                
                    
                    .appendQueryParam("operationType", request.getOperationType())
            
                
                    .appendEnumQueryParam("destinationType", request.getDestinationType())
                    
            
                
                    .appendEnumQueryParam("status", request.getStatus())
                    
            
                
                    
                    .appendQueryParam("displayNameContains", request.getDisplayNameContains())
            
                
                    
                    .appendQueryParam("page", request.getPage())
            
                
                    
                    .appendQueryParam("limit", request.getLimit())
        .accept("application/json")
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        
        
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationRuleCollection.class, ListNotificationRulesResponse.Builder::notificationRuleCollection)
                .handleResponseHeaderString("opc-request-id", 
            ListNotificationRulesResponse.Builder::opcRequestId)
                .handleResponseHeaderString("opc-next-page", 
            ListNotificationRulesResponse.Builder::opcNextPage)
                .handleResponseHeaderString("opc-prev-page", 
            ListNotificationRulesResponse.Builder::opcPrevPage)
                .handleResponseHeaderInteger("opc-total-items", 
            ListNotificationRulesResponse.Builder::opcTotalItems)
.callAsync(handler);
    }

    @Override
    
    public java.util.concurrent.Future<UpdateNotificationDestinationResponse> updateNotificationDestination(UpdateNotificationDestinationRequest request, final com.oracle.bmc.responses.AsyncHandler<UpdateNotificationDestinationRequest, UpdateNotificationDestinationResponse> handler) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getNotificationDestinationKey(), "notificationDestinationKey must not be blank");
        Objects.requireNonNull(request.getUpdateNotificationDestinationDetails(), "updateNotificationDestinationDetails is required");
        


return clientCall(request, UpdateNotificationDestinationResponse::builder)
        .logger(LOG, "updateNotificationDestination")
        .serviceDetails("Notifications", "UpdateNotificationDestination", "")
        .method(com.oracle.bmc.http.client.Method.PUT)
        .requestBuilder(UpdateNotificationDestinationRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("notificationDestinations").appendPathParam(request.getNotificationDestinationKey())
        .accept("application/json")
                
                .appendHeader("if-match", request.getIfMatch())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        
        .hasBody()
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationDestination.class, UpdateNotificationDestinationResponse.Builder::notificationDestination)
                .handleResponseHeaderString("opc-request-id", 
            UpdateNotificationDestinationResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            UpdateNotificationDestinationResponse.Builder::etag)
.callAsync(handler);
    }

    @Override
    
    public java.util.concurrent.Future<UpdateNotificationRuleResponse> updateNotificationRule(UpdateNotificationRuleRequest request, final com.oracle.bmc.responses.AsyncHandler<UpdateNotificationRuleRequest, UpdateNotificationRuleResponse> handler) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getNotificationRuleKey(), "notificationRuleKey must not be blank");
        Objects.requireNonNull(request.getUpdateNotificationRuleDetails(), "updateNotificationRuleDetails is required");
        


return clientCall(request, UpdateNotificationRuleResponse::builder)
        .logger(LOG, "updateNotificationRule")
        .serviceDetails("Notifications", "UpdateNotificationRule", "")
        .method(com.oracle.bmc.http.client.Method.PUT)
        .requestBuilder(UpdateNotificationRuleRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("notificationRules").appendPathParam(request.getNotificationRuleKey())
        .accept("application/json")
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        
        .hasBody()
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationRule.class, UpdateNotificationRuleResponse.Builder::notificationRule)
                .handleResponseHeaderString("opc-request-id", 
            UpdateNotificationRuleResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            UpdateNotificationRuleResponse.Builder::etag)
.callAsync(handler);
    }


    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public NotificationsAsyncClient(com.oracle.bmc.auth.BasicAuthenticationDetailsProvider authenticationDetailsProvider) {
        this(
            builder(),
            authenticationDetailsProvider
        );
    }


    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @param configuration {@link Builder#configuration}
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public NotificationsAsyncClient(com.oracle.bmc.auth.BasicAuthenticationDetailsProvider authenticationDetailsProvider, com.oracle.bmc.ClientConfiguration configuration) {
        this(
            builder()
                .configuration(configuration),
            authenticationDetailsProvider
        );
    }

    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @param configuration {@link Builder#configuration}
     * @param clientConfigurator {@link Builder#clientConfigurator}
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public NotificationsAsyncClient(com.oracle.bmc.auth.BasicAuthenticationDetailsProvider authenticationDetailsProvider, com.oracle.bmc.ClientConfiguration configuration, com.oracle.bmc.http.ClientConfigurator clientConfigurator) {
        this(
            builder()
                .configuration(configuration)
                .clientConfigurator(clientConfigurator),
            authenticationDetailsProvider
        );
    }

    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @param configuration {@link Builder#configuration}
     * @param clientConfigurator {@link Builder#clientConfigurator}
     * @param defaultRequestSignerFactory {@link Builder#requestSignerFactory}
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public NotificationsAsyncClient(
        com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider,
        com.oracle.bmc.ClientConfiguration configuration,
        com.oracle.bmc.http.ClientConfigurator clientConfigurator,
        com.oracle.bmc.http.signing.RequestSignerFactory defaultRequestSignerFactory) {
        this(
            builder()
                .configuration(configuration)
                .clientConfigurator(clientConfigurator)
                .requestSignerFactory(defaultRequestSignerFactory),
            authenticationDetailsProvider
        );
    }

    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @param configuration {@link Builder#configuration}
     * @param clientConfigurator {@link Builder#clientConfigurator}
     * @param defaultRequestSignerFactory {@link Builder#requestSignerFactory}
     * @param additionalClientConfigurators {@link Builder#additionalClientConfigurators}
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public NotificationsAsyncClient (
        com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider,
        com.oracle.bmc.ClientConfiguration configuration,
        com.oracle.bmc.http.ClientConfigurator clientConfigurator,
        com.oracle.bmc.http.signing.RequestSignerFactory defaultRequestSignerFactory,
        java.util.List<com.oracle.bmc.http.ClientConfigurator> additionalClientConfigurators) {
        this(
            builder()
                .configuration(configuration)
                .clientConfigurator(clientConfigurator)
                .requestSignerFactory(defaultRequestSignerFactory)
                .additionalClientConfigurators(additionalClientConfigurators),
            authenticationDetailsProvider
        );
    }

    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @param configuration {@link Builder#configuration}
     * @param clientConfigurator {@link Builder#clientConfigurator}
     * @param defaultRequestSignerFactory {@link Builder#requestSignerFactory}
     * @param additionalClientConfigurators {@link Builder#additionalClientConfigurators}
     * @param endpoint {@link Builder#endpoint}
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public NotificationsAsyncClient (
        com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider,
        com.oracle.bmc.ClientConfiguration configuration,
        com.oracle.bmc.http.ClientConfigurator clientConfigurator,
        com.oracle.bmc.http.signing.RequestSignerFactory defaultRequestSignerFactory,
        java.util.List<com.oracle.bmc.http.ClientConfigurator> additionalClientConfigurators,
        String endpoint) {
        this(
            builder()
                .configuration(configuration)
                .clientConfigurator(clientConfigurator)
                .requestSignerFactory(defaultRequestSignerFactory)
                .additionalClientConfigurators(additionalClientConfigurators)
                .endpoint(endpoint),
            authenticationDetailsProvider
        );
    }

    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @param configuration {@link Builder#configuration}
     * @param clientConfigurator {@link Builder#clientConfigurator}
     * @param defaultRequestSignerFactory {@link Builder#requestSignerFactory}
     * @param additionalClientConfigurators {@link Builder#additionalClientConfigurators}
     * @param endpoint {@link Builder#endpoint}
     * @param signingStrategyRequestSignerFactories {@link Builder#signingStrategyRequestSignerFactories}
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public NotificationsAsyncClient (
        com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider,
        com.oracle.bmc.ClientConfiguration configuration,
        com.oracle.bmc.http.ClientConfigurator clientConfigurator,
        com.oracle.bmc.http.signing.RequestSignerFactory defaultRequestSignerFactory,
        java.util.Map<com.oracle.bmc.http.signing.SigningStrategy, com.oracle.bmc.http.signing.RequestSignerFactory> signingStrategyRequestSignerFactories,
        java.util.List<com.oracle.bmc.http.ClientConfigurator> additionalClientConfigurators,
        String endpoint) {
        this(
            builder()
                .configuration(configuration)
                .clientConfigurator(clientConfigurator)
                .requestSignerFactory(defaultRequestSignerFactory)
                .additionalClientConfigurators(additionalClientConfigurators)
                .endpoint(endpoint)
                .signingStrategyRequestSignerFactories(signingStrategyRequestSignerFactories),
            authenticationDetailsProvider
        );
    }
}
