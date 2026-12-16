// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp;

import com.oracle.bmc.util.internal.Validate;
import com.oracle.aidataplatform.dp.requests.*;
import com.oracle.aidataplatform.dp.responses.*;
import com.oracle.bmc.circuitbreaker.CircuitBreakerConfiguration;
import com.oracle.bmc.util.CircuitBreakerUtils;

import java.util.Objects;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public class BundleClient extends com.oracle.bmc.http.internal.BaseSyncClient implements Bundle {
    /**
     * Service instance for Bundle.
     */
    public static final com.oracle.bmc.Service SERVICE = com.oracle.bmc.Services.serviceBuilder().serviceName("BUNDLE").serviceEndpointPrefix("datahub-dp").serviceEndpointTemplate("https://datalake.{region}.oci.{secondLevelDomain}").build();

    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(BundleClient.class);


    private final BundleWaiters waiters;

    BundleClient(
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
            java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(50, 50, 60L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.LinkedBlockingQueue<Runnable>(), com.oracle.bmc.internal.ClientThreadFactory.builder().isDaemon(true).nameFormat("Bundle-waiters-%d").build());
            threadPoolExecutor.allowCoreThreadTimeOut(true);

            executorService = threadPoolExecutor;
        }
        this.waiters = new BundleWaiters(executorService, this);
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
    public static class Builder extends com.oracle.bmc.common.RegionalClientBuilder<Builder, BundleClient> {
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
        public BundleClient build(@jakarta.annotation.Nonnull com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider) {
            return new BundleClient(this, authenticationDetailsProvider, executorService);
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
    
    public CreateBundleResponse createBundle(CreateBundleRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        Objects.requireNonNull(request.getCreateBundleDetails(), "createBundleDetails is required");
        


return clientCall(request, CreateBundleResponse::builder)
        .logger(LOG, "createBundle")
        .serviceDetails("Bundle", "CreateBundle", "")
        .method(com.oracle.bmc.http.client.Method.POST)
        .requestBuilder(CreateBundleRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("bundles")
        .accept("application/json")
                
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        .hasBody()
            .handleBody(com.oracle.aidataplatform.dp.model.Bundle.class, CreateBundleResponse.Builder::bundle)
                .handleResponseHeaderString("opc-request-id", 
            CreateBundleResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            CreateBundleResponse.Builder::etag)
                .handleResponseHeaderString("aidp-async-operation-key", 
            CreateBundleResponse.Builder::aidpAsyncOperationKey)

                .callSync();
    }

    @Override
    @Deprecated
    public CreateBundleActionResponse createBundleAction(CreateBundleActionRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        Objects.requireNonNull(request.getCreateBundleDetails(), "createBundleDetails is required");
        


return clientCall(request, CreateBundleActionResponse::builder)
        .logger(LOG, "createBundleAction")
        .serviceDetails("Bundle", "CreateBundleAction", "")
        .method(com.oracle.bmc.http.client.Method.POST)
        .requestBuilder(CreateBundleActionRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("actions").appendPathParam("createBundle")
        .accept("application/json")
                
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        .hasBody()
                .handleResponseHeaderString("opc-request-id", 
            CreateBundleActionResponse.Builder::opcRequestId)
                .handleResponseHeaderString("aidp-async-operation-key", 
            CreateBundleActionResponse.Builder::aidpAsyncOperationKey)

                .callSync();
    }

    @Override
    
    public DeleteBundleResponse deleteBundle(DeleteBundleRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        
        Validate.notBlank(request.getBundleKey(), "bundleKey must not be blank");


return clientCall(request, DeleteBundleResponse::builder)
        .logger(LOG, "deleteBundle")
        .serviceDetails("Bundle", "DeleteBundle", "")
        .method(com.oracle.bmc.http.client.Method.DELETE)
        .requestBuilder(DeleteBundleRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("bundles").appendPathParam(request.getBundleKey())
        .accept("application/json")
                
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        
                .handleResponseHeaderString("opc-request-id", 
            DeleteBundleResponse.Builder::opcRequestId)

                .callSync();
    }

    @Override
    @Deprecated
    public DeployBundleActionResponse deployBundleAction(DeployBundleActionRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        Objects.requireNonNull(request.getDeployBundleDetails(), "deployBundleDetails is required");
        


return clientCall(request, DeployBundleActionResponse::builder)
        .logger(LOG, "deployBundleAction")
        .serviceDetails("Bundle", "DeployBundleAction", "")
        .method(com.oracle.bmc.http.client.Method.POST)
        .requestBuilder(DeployBundleActionRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("actions").appendPathParam("deployBundle")
        .accept("application/json")
                
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        .hasBody()
                .handleResponseHeaderString("opc-request-id", 
            DeployBundleActionResponse.Builder::opcRequestId)
                .handleResponseHeaderString("aidp-async-operation-key", 
            DeployBundleActionResponse.Builder::aidpAsyncOperationKey)

                .callSync();
    }

    @Override
    @Deprecated
    public FetchBundleDeploymentStatusActionResponse fetchBundleDeploymentStatusAction(FetchBundleDeploymentStatusActionRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        Objects.requireNonNull(request.getFetchBundleDeploymentStatusDetails(), "fetchBundleDeploymentStatusDetails is required");
        


return clientCall(request, FetchBundleDeploymentStatusActionResponse::builder)
        .logger(LOG, "fetchBundleDeploymentStatusAction")
        .serviceDetails("Bundle", "FetchBundleDeploymentStatusAction", "")
        .method(com.oracle.bmc.http.client.Method.POST)
        .requestBuilder(FetchBundleDeploymentStatusActionRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("actions").appendPathParam("getBundleDeploymentStatus")
        .accept("application/json")
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        .hasBody()
            .handleBody(com.oracle.aidataplatform.dp.model.BundleDeploymentStatus.class, FetchBundleDeploymentStatusActionResponse.Builder::bundleDeploymentStatus)
                .handleResponseHeaderString("opc-request-id", 
            FetchBundleDeploymentStatusActionResponse.Builder::opcRequestId)

                .callSync();
    }

    @Override
    @Deprecated
    public FetchBundlePublishStatusActionResponse fetchBundlePublishStatusAction(FetchBundlePublishStatusActionRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        Objects.requireNonNull(request.getFetchBundlePublishStatusDetails(), "fetchBundlePublishStatusDetails is required");
        


return clientCall(request, FetchBundlePublishStatusActionResponse::builder)
        .logger(LOG, "fetchBundlePublishStatusAction")
        .serviceDetails("Bundle", "FetchBundlePublishStatusAction", "")
        .method(com.oracle.bmc.http.client.Method.POST)
        .requestBuilder(FetchBundlePublishStatusActionRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("actions").appendPathParam("getBundlePublishStatus")
        .accept("application/json")
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        .hasBody()
            .handleBody(com.oracle.aidataplatform.dp.model.BundlePublishStatus.class, FetchBundlePublishStatusActionResponse.Builder::bundlePublishStatus)
                .handleResponseHeaderString("opc-request-id", 
            FetchBundlePublishStatusActionResponse.Builder::opcRequestId)

                .callSync();
    }

    @Override
    
    public GetBundleResponse getBundle(GetBundleRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        
        Validate.notBlank(request.getBundleKey(), "bundleKey must not be blank");


return clientCall(request, GetBundleResponse::builder)
        .logger(LOG, "getBundle")
        .serviceDetails("Bundle", "GetBundle", "")
        .method(com.oracle.bmc.http.client.Method.GET)
        .requestBuilder(GetBundleRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("bundles").appendPathParam(request.getBundleKey())
        .accept("application/json")
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        
            .handleBody(com.oracle.aidataplatform.dp.model.Bundle.class, GetBundleResponse.Builder::bundle)
                .handleResponseHeaderString("opc-request-id", 
            GetBundleResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            GetBundleResponse.Builder::etag)

                .callSync();
    }

    @Override
    
    public GetBundlePublishStatusResponse getBundlePublishStatus(GetBundlePublishStatusRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        
        Validate.notBlank(request.getBundleKey(), "bundleKey must not be blank");


return clientCall(request, GetBundlePublishStatusResponse::builder)
        .logger(LOG, "getBundlePublishStatus")
        .serviceDetails("Bundle", "GetBundlePublishStatus", "")
        .method(com.oracle.bmc.http.client.Method.GET)
        .requestBuilder(GetBundlePublishStatusRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("bundles").appendPathParam(request.getBundleKey()).appendPathParam("actions").appendPathParam("getPublishStatus")
        .accept("application/json")
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        
            .handleBody(com.oracle.aidataplatform.dp.model.BundlePublishStatus.class, GetBundlePublishStatusResponse.Builder::bundlePublishStatus)
                .handleResponseHeaderString("opc-request-id", 
            GetBundlePublishStatusResponse.Builder::opcRequestId)

                .callSync();
    }

    @Override
    
    public ListBundlesResponse listBundles(ListBundlesRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");


return clientCall(request, ListBundlesResponse::builder)
        .logger(LOG, "listBundles")
        .serviceDetails("Bundle", "ListBundles", "")
        .method(com.oracle.bmc.http.client.Method.GET)
        .requestBuilder(ListBundlesRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("bundles")
            
                
                    
                    .appendQueryParam("path", request.getPath())
            
                
                    
                    .appendQueryParam("isRecursive", request.getIsRecursive())
            
                
                    
                    .appendQueryParam("limit", request.getLimit())
            
                
                    
                    .appendQueryParam("page", request.getPage())
        .accept("application/json")
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        
            .handleBody(com.oracle.aidataplatform.dp.model.BundleCollection.class, ListBundlesResponse.Builder::bundleCollection)
                .handleResponseHeaderString("opc-request-id", 
            ListBundlesResponse.Builder::opcRequestId)
                .handleResponseHeaderString("opc-next-page", 
            ListBundlesResponse.Builder::opcNextPage)

                .callSync();
    }

    @Override
    
    public PublishBundleResponse publishBundle(PublishBundleRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        
        Validate.notBlank(request.getBundleKey(), "bundleKey must not be blank");


return clientCall(request, PublishBundleResponse::builder)
        .logger(LOG, "publishBundle")
        .serviceDetails("Bundle", "PublishBundle", "")
        .method(com.oracle.bmc.http.client.Method.POST)
        .requestBuilder(PublishBundleRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("bundles").appendPathParam(request.getBundleKey()).appendPathParam("actions").appendPathParam("publish")
        .accept("application/json")
                
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        
                .handleResponseHeaderString("opc-request-id", 
            PublishBundleResponse.Builder::opcRequestId)
                .handleResponseHeaderString("aidp-async-operation-key", 
            PublishBundleResponse.Builder::aidpAsyncOperationKey)

                .callSync();
    }

    @Override
    @Deprecated
    public PublishBundleActionResponse publishBundleAction(PublishBundleActionRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        Objects.requireNonNull(request.getPublishBundleDetails(), "publishBundleDetails is required");
        


return clientCall(request, PublishBundleActionResponse::builder)
        .logger(LOG, "publishBundleAction")
        .serviceDetails("Bundle", "PublishBundleAction", "")
        .method(com.oracle.bmc.http.client.Method.POST)
        .requestBuilder(PublishBundleActionRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("actions").appendPathParam("publishBundle")
        .accept("application/json")
                
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        .hasBody()
                .handleResponseHeaderString("opc-request-id", 
            PublishBundleActionResponse.Builder::opcRequestId)
                .handleResponseHeaderString("aidp-async-operation-key", 
            PublishBundleActionResponse.Builder::aidpAsyncOperationKey)

                .callSync();
    }

    @Override
    
    public PurgeBundleResponse purgeBundle(PurgeBundleRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        
        Validate.notBlank(request.getBundleKey(), "bundleKey must not be blank");


return clientCall(request, PurgeBundleResponse::builder)
        .logger(LOG, "purgeBundle")
        .serviceDetails("Bundle", "PurgeBundle", "")
        .method(com.oracle.bmc.http.client.Method.POST)
        .requestBuilder(PurgeBundleRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("bundles").appendPathParam(request.getBundleKey()).appendPathParam("actions").appendPathParam("purge")
        .accept("application/json")
                
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        
                .handleResponseHeaderString("opc-request-id", 
            PurgeBundleResponse.Builder::opcRequestId)
                .handleResponseHeaderString("aidp-async-operation-key", 
            PurgeBundleResponse.Builder::aidpAsyncOperationKey)

                .callSync();
    }

    @Override
    @Deprecated
    public PurgeBundleActionResponse purgeBundleAction(PurgeBundleActionRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        Objects.requireNonNull(request.getPurgeBundleDetails(), "purgeBundleDetails is required");
        


return clientCall(request, PurgeBundleActionResponse::builder)
        .logger(LOG, "purgeBundleAction")
        .serviceDetails("Bundle", "PurgeBundleAction", "")
        .method(com.oracle.bmc.http.client.Method.POST)
        .requestBuilder(PurgeBundleActionRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("actions").appendPathParam("purgeBundle")
        .accept("application/json")
                
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        .hasBody()
                .handleResponseHeaderString("opc-request-id", 
            PurgeBundleActionResponse.Builder::opcRequestId)
                .handleResponseHeaderString("aidp-async-operation-key", 
            PurgeBundleActionResponse.Builder::aidpAsyncOperationKey)

                .callSync();
    }

    @Override
    
    public SyncBundleResponse syncBundle(SyncBundleRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        
        Validate.notBlank(request.getBundleKey(), "bundleKey must not be blank");


return clientCall(request, SyncBundleResponse::builder)
        .logger(LOG, "syncBundle")
        .serviceDetails("Bundle", "SyncBundle", "")
        .method(com.oracle.bmc.http.client.Method.POST)
        .requestBuilder(SyncBundleRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("bundles").appendPathParam(request.getBundleKey()).appendPathParam("actions").appendPathParam("sync")
        .accept("application/json")
                
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        
                .handleResponseHeaderString("opc-request-id", 
            SyncBundleResponse.Builder::opcRequestId)
                .handleResponseHeaderString("aidp-async-operation-key", 
            SyncBundleResponse.Builder::aidpAsyncOperationKey)

                .callSync();
    }

    @Override
    @Deprecated
    public SyncBundleActionResponse syncBundleAction(SyncBundleActionRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        Objects.requireNonNull(request.getSyncBundleDetails(), "syncBundleDetails is required");
        


return clientCall(request, SyncBundleActionResponse::builder)
        .logger(LOG, "syncBundleAction")
        .serviceDetails("Bundle", "SyncBundleAction", "")
        .method(com.oracle.bmc.http.client.Method.POST)
        .requestBuilder(SyncBundleActionRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("actions").appendPathParam("syncBundle")
        .accept("application/json")
                
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        .hasBody()
                .handleResponseHeaderString("opc-request-id", 
            SyncBundleActionResponse.Builder::opcRequestId)
                .handleResponseHeaderString("aidp-async-operation-key", 
            SyncBundleActionResponse.Builder::aidpAsyncOperationKey)

                .callSync();
    }

    @Override
    
    public UpdateBundleResponse updateBundle(UpdateBundleRequest request) {
                
        Validate.notBlank(request.getAiDataPlatformId(), "aiDataPlatformId must not be blank");
        
        Validate.notBlank(request.getWorkspaceKey(), "workspaceKey must not be blank");
        
        Validate.notBlank(request.getBundleKey(), "bundleKey must not be blank");
        Objects.requireNonNull(request.getUpdateBundleDetails(), "updateBundleDetails is required");
        


return clientCall(request, UpdateBundleResponse::builder)
        .logger(LOG, "updateBundle")
        .serviceDetails("Bundle", "UpdateBundle", "")
        .method(com.oracle.bmc.http.client.Method.PUT)
        .requestBuilder(UpdateBundleRequest::builder)
        
        
        .basePath("/20260430")
        .appendPathParam("aiDataPlatforms").appendPathParam(request.getAiDataPlatformId()).appendPathParam("workspaces").appendPathParam(request.getWorkspaceKey()).appendPathParam("bundles").appendPathParam(request.getBundleKey())
        .accept("application/json")
                
                .appendHeader("opc-request-id", request.getOpcRequestId())
        .operationUsesDefaultRetries()
        
        .hasBody()
            .handleBody(com.oracle.aidataplatform.dp.model.Bundle.class, UpdateBundleResponse.Builder::bundle)
                .handleResponseHeaderString("opc-request-id", 
            UpdateBundleResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", 
            UpdateBundleResponse.Builder::etag)

                .callSync();
    }

    @Override
    public BundleWaiters getWaiters() {
        return waiters;
    }



    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public BundleClient(com.oracle.bmc.auth.BasicAuthenticationDetailsProvider authenticationDetailsProvider) {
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
    public BundleClient(com.oracle.bmc.auth.BasicAuthenticationDetailsProvider authenticationDetailsProvider, com.oracle.bmc.ClientConfiguration configuration) {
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
    public BundleClient(com.oracle.bmc.auth.BasicAuthenticationDetailsProvider authenticationDetailsProvider, com.oracle.bmc.ClientConfiguration configuration, com.oracle.bmc.http.ClientConfigurator clientConfigurator) {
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
    public BundleClient(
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
    public BundleClient(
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
    public BundleClient(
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
    public BundleClient(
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
    public BundleClient(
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
