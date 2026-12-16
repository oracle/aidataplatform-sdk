// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp;

import com.oracle.bmc.util.internal.Validate;
import com.oracle.aidataplatform.dp.requests.*;
import com.oracle.aidataplatform.dp.responses.*;
import com.oracle.bmc.circuitbreaker.CircuitBreakerConfiguration;
import com.oracle.bmc.util.CircuitBreakerUtils;

import java.util.Objects;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public class NotificationsClient extends com.oracle.bmc.http.internal.BaseSyncClient implements Notifications {
    /**
     * Service instance for Notifications.
     */
    public static final com.oracle.bmc.Service SERVICE = com.oracle.bmc.Services.serviceBuilder().serviceName("NOTIFICATIONS").serviceEndpointPrefix("datahub-dp").serviceEndpointTemplate("https://datalake.{region}.oci.{secondLevelDomain}").build();

    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(NotificationsClient.class);


    private final NotificationsWaiters waiters;

    NotificationsClient(
            com.oracle.bmc.common.ClientBuilderBase<?, ?> builder,
            com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider
            , java.util.concurrent.ExecutorService executorService) {
        super(
            builder,
            authenticationDetailsProvider,
            CircuitBreakerUtils.DEFAULT_CIRCUIT_BREAKER_CONFIGURATION
            
        );

        if (executorService == null) {
            // up to 50 (core) threads, time out after 60s idle, all daemon
            java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(50, 50, 60L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.LinkedBlockingQueue<Runnable>(), com.oracle.bmc.internal.ClientThreadFactory.builder().isDaemon(true).nameFormat("Notifications-waiters-%d").build());
            threadPoolExecutor.allowCoreThreadTimeOut(true);

            executorService = threadPoolExecutor;
        }
        this.waiters = new NotificationsWaiters(executorService, this);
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
    public static class Builder extends com.oracle.bmc.common.RegionalClientBuilder<Builder, NotificationsClient> {
        private java.util.concurrent.ExecutorService executorService;

        private Builder(com.oracle.bmc.Service service) {
            super(service);
            final String packageName = "dp";
com.oracle.bmc.internal.Alloy.throwDisabledServiceExceptionIfAppropriate(packageName);
            requestSignerFactory = new com.oracle.bmc.http.signing.internal.DefaultRequestSignerFactory(com.oracle.bmc.http.signing.SigningStrategy.STANDARD);
        }

        /**
        * Set the ExecutorService for the client to be created.
        * @param executorService executorService
        * @return this builder
        */
        public Builder executorService(java.util.concurrent.ExecutorService executorService) {
        this.executorService = executorService;
        return this;
        }

        /**
         * Build the client.
         * @param authenticationDetailsProvider authentication details provider
         * @return the client
         */
        public NotificationsClient build(@jakarta.annotation.Nonnull com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider) {
            return new NotificationsClient(this, authenticationDetailsProvider, executorService);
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
    
    public CreateNotificationDestinationResponse createNotificationDestination(CreateNotificationDestinationRequest request) {
                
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
        .operationUsesDefaultRetries()
        
        .hasBody()
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationDestination.class, CreateNotificationDestinationResponse.Builder::notificationDestination)
                .handleResponseHeaderString("opc-request-id", 
            CreateNotificationDestinationResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            CreateNotificationDestinationResponse.Builder::etag)

                .callSync();
    }

    @Override
    
    public CreateNotificationRuleResponse createNotificationRule(CreateNotificationRuleRequest request) {
                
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
        .operationUsesDefaultRetries()
        
        .hasBody()
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationRule.class, CreateNotificationRuleResponse.Builder::notificationRule)
                .handleResponseHeaderString("opc-request-id", 
            CreateNotificationRuleResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            CreateNotificationRuleResponse.Builder::etag)

                .callSync();
    }

    @Override
    
    public DeleteNotificationDestinationResponse deleteNotificationDestination(DeleteNotificationDestinationRequest request) {
                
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
        .operationUsesDefaultRetries()
        
        
                .handleResponseHeaderString("opc-request-id", 
            DeleteNotificationDestinationResponse.Builder::opcRequestId)

                .callSync();
    }

    @Override
    
    public DeleteNotificationRuleResponse deleteNotificationRule(DeleteNotificationRuleRequest request) {
                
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
        .operationUsesDefaultRetries()
        
        
                .handleResponseHeaderString("opc-request-id", 
            DeleteNotificationRuleResponse.Builder::opcRequestId)

                .callSync();
    }

    @Override
    
    public GetNotificationDestinationResponse getNotificationDestination(GetNotificationDestinationRequest request) {
                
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
        .operationUsesDefaultRetries()
        
        
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationDestination.class, GetNotificationDestinationResponse.Builder::notificationDestination)
                .handleResponseHeaderString("opc-request-id", 
            GetNotificationDestinationResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            GetNotificationDestinationResponse.Builder::etag)

                .callSync();
    }

    @Override
    
    public GetNotificationRuleResponse getNotificationRule(GetNotificationRuleRequest request) {
                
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
        .operationUsesDefaultRetries()
        
        
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationRule.class, GetNotificationRuleResponse.Builder::notificationRule)
                .handleResponseHeaderString("opc-request-id", 
            GetNotificationRuleResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            GetNotificationRuleResponse.Builder::etag)

                .callSync();
    }

    @Override
    
    public ListNotificationDestinationsResponse listNotificationDestinations(ListNotificationDestinationsRequest request) {
                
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
        .operationUsesDefaultRetries()
        
        
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationDestinationCollection.class, ListNotificationDestinationsResponse.Builder::notificationDestinationCollection)
                .handleResponseHeaderString("opc-request-id", 
            ListNotificationDestinationsResponse.Builder::opcRequestId)
                .handleResponseHeaderString("opc-next-page", 
            ListNotificationDestinationsResponse.Builder::opcNextPage)
                .handleResponseHeaderString("opc-prev-page", 
            ListNotificationDestinationsResponse.Builder::opcPrevPage)
                .handleResponseHeaderInteger("opc-total-items", 
            ListNotificationDestinationsResponse.Builder::opcTotalItems)

                .callSync();
    }

    @Override
    
    public ListNotificationRulesResponse listNotificationRules(ListNotificationRulesRequest request) {
                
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
        .operationUsesDefaultRetries()
        
        
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationRuleCollection.class, ListNotificationRulesResponse.Builder::notificationRuleCollection)
                .handleResponseHeaderString("opc-request-id", 
            ListNotificationRulesResponse.Builder::opcRequestId)
                .handleResponseHeaderString("opc-next-page", 
            ListNotificationRulesResponse.Builder::opcNextPage)
                .handleResponseHeaderString("opc-prev-page", 
            ListNotificationRulesResponse.Builder::opcPrevPage)
                .handleResponseHeaderInteger("opc-total-items", 
            ListNotificationRulesResponse.Builder::opcTotalItems)

                .callSync();
    }

    @Override
    
    public UpdateNotificationDestinationResponse updateNotificationDestination(UpdateNotificationDestinationRequest request) {
                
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
        .operationUsesDefaultRetries()
        
        .hasBody()
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationDestination.class, UpdateNotificationDestinationResponse.Builder::notificationDestination)
                .handleResponseHeaderString("opc-request-id", 
            UpdateNotificationDestinationResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            UpdateNotificationDestinationResponse.Builder::etag)

                .callSync();
    }

    @Override
    
    public UpdateNotificationRuleResponse updateNotificationRule(UpdateNotificationRuleRequest request) {
                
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
        .operationUsesDefaultRetries()
        
        .hasBody()
            .handleBody(com.oracle.aidataplatform.dp.model.NotificationRule.class, UpdateNotificationRuleResponse.Builder::notificationRule)
                .handleResponseHeaderString("opc-request-id", 
            UpdateNotificationRuleResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            UpdateNotificationRuleResponse.Builder::etag)

                .callSync();
    }

    @Override
    public NotificationsWaiters getWaiters() {
        return waiters;
    }



    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public NotificationsClient(com.oracle.bmc.auth.BasicAuthenticationDetailsProvider authenticationDetailsProvider) {
        this(
            builder(),
            authenticationDetailsProvider,
            null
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
    public NotificationsClient(com.oracle.bmc.auth.BasicAuthenticationDetailsProvider authenticationDetailsProvider, com.oracle.bmc.ClientConfiguration configuration) {
        this(
            builder()
                .configuration(configuration),
            authenticationDetailsProvider,
            null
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
    public NotificationsClient(com.oracle.bmc.auth.BasicAuthenticationDetailsProvider authenticationDetailsProvider, com.oracle.bmc.ClientConfiguration configuration, com.oracle.bmc.http.ClientConfigurator clientConfigurator) {
        this(
            builder()
                .configuration(configuration)
                .clientConfigurator(clientConfigurator),
            authenticationDetailsProvider,
            null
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
    public NotificationsClient(
            com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider,
            com.oracle.bmc.ClientConfiguration configuration,
            com.oracle.bmc.http.ClientConfigurator clientConfigurator,
            com.oracle.bmc.http.signing.RequestSignerFactory defaultRequestSignerFactory) {
        this(
            builder()
                .configuration(configuration)
                .clientConfigurator(clientConfigurator)
                .requestSignerFactory(defaultRequestSignerFactory),
            authenticationDetailsProvider,
            null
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
    public NotificationsClient(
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
            authenticationDetailsProvider,
            null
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
    public NotificationsClient(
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
            authenticationDetailsProvider,
            null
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
    public NotificationsClient(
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
            authenticationDetailsProvider,
            null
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
     * @param executorService {@link Builder#executorService}
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public NotificationsClient(
            com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider,
            com.oracle.bmc.ClientConfiguration configuration,
            com.oracle.bmc.http.ClientConfigurator clientConfigurator,
            com.oracle.bmc.http.signing.RequestSignerFactory defaultRequestSignerFactory,
            java.util.Map<com.oracle.bmc.http.signing.SigningStrategy, com.oracle.bmc.http.signing.RequestSignerFactory> signingStrategyRequestSignerFactories,
            java.util.List<com.oracle.bmc.http.ClientConfigurator> additionalClientConfigurators,
            String endpoint,
            java.util.concurrent.ExecutorService executorService) {
        this(
            builder()
                .configuration(configuration)
                .clientConfigurator(clientConfigurator)
                .requestSignerFactory(defaultRequestSignerFactory)
                .additionalClientConfigurators(additionalClientConfigurators)
                .endpoint(endpoint)
                .signingStrategyRequestSignerFactories(signingStrategyRequestSignerFactories),
            authenticationDetailsProvider,
            executorService
        );
    }
}
