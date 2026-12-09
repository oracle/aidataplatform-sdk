// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp;

import com.oracle.aidataplatform.dp.requests.*;
import com.oracle.aidataplatform.dp.responses.*;

    /**
    * Use the AI Data Platform Data Plane API to manage workspaces and objects in the workspace.
    */

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public interface BundleAsync extends AutoCloseable {

    /**
     * Rebuilds the client from scratch.
     * Useful to refresh certificates.
     */
    void refreshClient();

    /**
     * Sets the endpoint to call (ex, https://www.example.com).
     * @param endpoint The endpoint of the serice.
     */
    void setEndpoint(String endpoint);

    /**
     * Gets the set endpoint for REST call (ex, https://www.example.com)
     */
    String getEndpoint();

    /**
     * Sets the region to call (ex, Region.US_PHOENIX_1).
     * <p>
     * Note, this will call {@link #setEndpoint(String) setEndpoint} after resolving the endpoint.  If the service is not available in this region, however, an IllegalArgumentException will be raised.
     * @param region The region of the service.
     */
    void setRegion(com.oracle.bmc.Region region);

    /**
     * Sets the region to call (ex, 'us-phoenix-1').
     * <p>
     * Note, this will first try to map the region ID to a known Region and call
     * {@link #setRegion(Region) setRegion}.
     * <p>
     * If no known Region could be determined, it will create an endpoint based on the 
     * default endpoint format ({@link com.oracle.bmc.Region#formatDefaultRegionEndpoint(Service, String)}
     * and then call {@link #setEndpoint(String) setEndpoint}.
     * @param regionId The public region ID.
     */
    void setRegion(String regionId);

    /**
    * Determines whether realm specific endpoint should be used or not.
    * Set realmSpecificEndpointTemplateEnabled to "true" if the user wants to enable use of realm specific endpoint template, otherwise set it to "false"
    * @param realmSpecificEndpointTemplateEnabled flag to enable the use of realm specific endpoint template
    */
    void useRealmSpecificEndpointTemplate(boolean realmSpecificEndpointTemplateEnabled);

    /**
     * (Preview) Creates a bundle folder named name inside the parent folder specified by path.
* For example, path /Workspace/team and name demo create /Workspace/team/demo.
* The 202 response contains the stable bundle key and an aidp-async-operation-key header.
* Poll GetAsyncOperation with that operation key until SUCCEEDED before using the bundle.
* Save the bundle key for later reads and actions; moving the folder within this workspace
* preserves its key. Reuse the same retry token and request body when retrying this request.
* Requires ADMIN access to the parent folder.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<CreateBundleResponse> createBundle(CreateBundleRequest request, com.oracle.bmc.responses.AsyncHandler<CreateBundleRequest, CreateBundleResponse> handler);
    
    /**
     * (Deprecated) Creates a new bundle.
* <p>
This operation is asynchronous. The service validates the request, starts bundle
* creation, and returns an async operation key in the response headers. Use the async
* operation APIs to track completion.
* <p>
Typical use cases:
* - capture selected workspace resources into a version-controlled bundle
* - prepare a bundle for later deployment or promotion
* - establish a bundle root that can later be inspected, updated, or deployed
* <p>
Request notes:
* - `path` identifies the parent folder in the workspace volume where the bundle should be created
* - `name` identifies the bundle folder name
* - `bundledResources` identifies which workspace resources should be included
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<CreateBundleActionResponse> createBundleAction(CreateBundleActionRequest request, com.oracle.bmc.responses.AsyncHandler<CreateBundleActionRequest, CreateBundleActionResponse> handler);
    
    /**
     * (Preview) Deletes a ready bundle package when no bundle operation is active. Published jobs and
* agents remain. To remove them as well, purge the bundle and wait for the purge operation
* to succeed before deleting the package. The deleted key is no longer available through
* GetBundle or ListBundles. Requires ADMIN access to the bundle folder.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<DeleteBundleResponse> deleteBundle(DeleteBundleRequest request, com.oracle.bmc.responses.AsyncHandler<DeleteBundleRequest, DeleteBundleResponse> handler);
    
    /**
     * (Deprecated) Use the keyed publish API at POST /bundles/{bundleKey}/actions/publish in this workspace.
* Find bundleKey with ListBundles using the path filter.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<DeployBundleActionResponse> deployBundleAction(DeployBundleActionRequest request, com.oracle.bmc.responses.AsyncHandler<DeployBundleActionRequest, DeployBundleActionResponse> handler);
    
    /**
     * (Deprecated) Use GetBundlePublishStatus at GET /bundles/{bundleKey}/actions/getPublishStatus in this workspace.
* Find bundleKey with ListBundles using the path filter.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<FetchBundleDeploymentStatusActionResponse> fetchBundleDeploymentStatusAction(FetchBundleDeploymentStatusActionRequest request, com.oracle.bmc.responses.AsyncHandler<FetchBundleDeploymentStatusActionRequest, FetchBundleDeploymentStatusActionResponse> handler);
    
    /**
     * (Deprecated) Returns the latest publish summary.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<FetchBundlePublishStatusActionResponse> fetchBundlePublishStatusAction(FetchBundlePublishStatusActionRequest request, com.oracle.bmc.responses.AsyncHandler<FetchBundlePublishStatusActionRequest, FetchBundlePublishStatusActionResponse> handler);
    
    /**
     * (Preview) Returns bundle metadata and its current root path. Use the key returned by CreateBundle
* or ListBundles. A move within this workspace preserves the key; a copy has a separate key.
* ACTIVE means the package is ready for use, not that publication succeeded. Use
* GetBundlePublishStatus to inspect publication. Requires READ access to the bundle folder.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<GetBundleResponse> getBundle(GetBundleRequest request, com.oracle.bmc.responses.AsyncHandler<GetBundleRequest, GetBundleResponse> handler);
    
    /**
     * (Preview) Returns the latest publish or purge status and recorded resource keys.
* NOT_PUBLISHED means no publish or purge operation has been recorded, or the latest purge
* succeeded. This status is independent of the package lifecycleState. Poll the async
* operation returned by publish or purge to track that specific request.
* Requires MANAGE access to the bundle folder.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<GetBundlePublishStatusResponse> getBundlePublishStatus(GetBundlePublishStatusRequest request, com.oracle.bmc.responses.AsyncHandler<GetBundlePublishStatusRequest, GetBundlePublishStatusResponse> handler);
    
    /**
     * (Preview) Returns bundles you can read in this workspace. Continue with opc-next-page until that header is absent, even when a page has no items. Match the returned path to find the key for an existing bundle; keep that key for subsequent operations.
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<ListBundlesResponse> listBundles(ListBundlesRequest request, com.oracle.bmc.responses.AsyncHandler<ListBundlesRequest, ListBundlesResponse> handler);
    
    /**
     * (Preview) Creates or updates jobs and agents from the bundle contents. The 202 response accepts
* background work; poll GetAsyncOperation with aidp-async-operation-key until SUCCEEDED.
* Then use GetBundlePublishStatus to inspect the published resource keys. ACTIVE package
* state alone does not prove publication succeeded. Requires MANAGE access to the bundle
* folder. For a retry of the same request, reuse its retry token and bundle key.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<PublishBundleResponse> publishBundle(PublishBundleRequest request, com.oracle.bmc.responses.AsyncHandler<PublishBundleRequest, PublishBundleResponse> handler);
    
    /**
     * (Deprecated) Publishes the specified bundle, creating or updating jobs and agent flows according to the bundle manifest.
* Returns an async job key for tracking publish progress.
* <p>
This operation is asynchronous. The request is accepted for background execution and
* returns an async operation key in the response headers.
* <p>
Publishing typically uses:
* - the bundle manifest at the bundle root
* - top-level resource descriptors in the bundle
* - dependency descriptors referenced by those top-level resources
* - default or override variable values when present
* <p>
Use this operation when you want to apply the bundle contents into the target
* workspace state.
* <p>
Request notes:
* - `path` identifies the bundle root folder in the workspace volume
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<PublishBundleActionResponse> publishBundleAction(PublishBundleActionRequest request, com.oracle.bmc.responses.AsyncHandler<PublishBundleActionRequest, PublishBundleActionResponse> handler);
    
    /**
     * (Preview) Removes resources published from this bundle and keeps the bundle package files.
* The 202 response accepts background work; poll GetAsyncOperation with
* aidp-async-operation-key until SUCCEEDED before deleting or publishing the package again.
* If the operation fails, inspect its error before retrying. Requires ADMIN access to the
* bundle folder. For a retry of the same request, reuse its retry token and bundle key.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<PurgeBundleResponse> purgeBundle(PurgeBundleRequest request, com.oracle.bmc.responses.AsyncHandler<PurgeBundleRequest, PurgeBundleResponse> handler);
    
    /**
     * (Deprecated) Tears down all resources deployed by the specified bundle in the workspace.
* <p>
This operation is intended to tear down resources that were created or managed through
* bundle deployment. It does not delete the bundle files themselves from the workspace
* volume.
* <p>
This operation is asynchronous. The service accepts the purge request, starts the
* background teardown workflow, and returns async operation headers.
* <p>
Typical use cases:
* - remove resources that were previously deployed from a bundle
* - clean up a workspace before re-deploying or retiring a bundle
* <p>
Request notes:
* - `path` identifies the bundle root folder in the workspace volume
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<PurgeBundleActionResponse> purgeBundleAction(PurgeBundleActionRequest request, com.oracle.bmc.responses.AsyncHandler<PurgeBundleActionRequest, PurgeBundleActionResponse> handler);
    
    /**
     * (Preview) Refreshes this bundle from its original source jobs and agents. Sync pulls source changes
* into the package; it does not publish the package. Sync is supported only in the AIDP
* instance and workspace where the bundle was created and requires accessible source
* resources. A bundle copied to another workspace can be published there but cannot sync
* from its former workspace. Existing environment overrides are preserved.
* The 202 response accepts background work; poll GetAsyncOperation with
* aidp-async-operation-key until SUCCEEDED. Requires ADMIN access to the bundle folder.
* For a retry of the same request, reuse its retry token and bundle key.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<SyncBundleResponse> syncBundle(SyncBundleRequest request, com.oracle.bmc.responses.AsyncHandler<SyncBundleRequest, SyncBundleResponse> handler);
    
    /**
     * (Deprecated) Synchronizes the code, descriptors, and mapping in the bundle by reconciling the contents with the resource origins.
* Returns an async job key for tracking sync progress.
* <p>
This operation is intended for cases where the bundle should be refreshed to reflect
* newer source changes while preserving the bundle structure and identity.
* <p>
This operation is asynchronous and returns async operation headers when accepted.
* <p>
Typical use cases:
* - refresh bundle contents after upstream workspace resources have changed
* - reconcile descriptor or artifact content with current resource origins
* - preserve local bundle overrides while pulling in source resource updates
* - keep a bundle current before promoting it
* <p>
Request notes:
* - `path` identifies the bundle root folder in the workspace volume
* - the bundle must contain a valid `aidp_workbench.yaml`
* - the bundle must contain `.aidp/resource_origins.yaml`
* - origin metadata must refer to the same AIDP/Data Lake and workspace as the request
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<SyncBundleActionResponse> syncBundleAction(SyncBundleActionRequest request, com.oracle.bmc.responses.AsyncHandler<SyncBundleActionRequest, SyncBundleActionResponse> handler);
    
    /**
     * (Preview) Updates the bundle name or description and optionally moves its folder. Name changes
* update bundle metadata; path identifies the complete destination root, not its parent.
* For example, path /Workspace/shared/demo moves the folder to that exact path while
* preserving the bundle key. Omitted fields retain their values. Requires MANAGE access
* for metadata changes and ADMIN access to the source and destination for a move.
* Bundle APIs do not support caller If-Match preconditions.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<UpdateBundleResponse> updateBundle(UpdateBundleRequest request, com.oracle.bmc.responses.AsyncHandler<UpdateBundleRequest, UpdateBundleResponse> handler);
    
}
