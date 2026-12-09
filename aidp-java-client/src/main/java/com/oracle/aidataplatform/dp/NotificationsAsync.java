// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp;

import com.oracle.aidataplatform.dp.requests.*;
import com.oracle.aidataplatform.dp.responses.*;

    /**
    * Use the AI Data Platform Data Plane API to manage workspaces and objects in the workspace.
    */

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public interface NotificationsAsync extends AutoCloseable {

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
     * Creates an Email, Slack, or In App notification destination. IN_APP requires USER scope,
* an absent workspaceKey, and an empty destinationConfig object. Its recipient is the
* authenticated creator. Slack destinations accept an existing credential key in
* destinationConfig.webhookCredentialKey and require USE permission on that credential,
* including when created disabled. The key is not returned in responses.
* Creating a destination does not send a notification. To retry an
* uncertain result, reuse the same retry token for the same logical create. The token is
* scoped to the caller and AIDP. While the destination exists, repeating the token returns
* that destination as currently stored; the server does not compare or apply the repeated
* request body. Deleting the destination releases the token for reuse. Referenced Slack
* credentials are caller-managed and are not deleted with the destination.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<CreateNotificationDestinationResponse> createNotificationDestination(CreateNotificationDestinationRequest request, com.oracle.bmc.responses.AsyncHandler<CreateNotificationDestinationRequest, CreateNotificationDestinationResponse> handler);
    
    /**
     * Creates a notification rule. Workspace scope is optional. The caller owns the rule, and isEnabled defaults to true.
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<CreateNotificationRuleResponse> createNotificationRule(CreateNotificationRuleRequest request, com.oracle.bmc.responses.AsyncHandler<CreateNotificationRuleRequest, CreateNotificationRuleResponse> handler);
    
    /**
     * Deletes a notification destination. A destination referenced by any notification rule,
* including a disabled rule, cannot be deleted; remove those references first. This operation
* accepts an optional If-Match header; when supplied, it must match the current ETag.
* Historical delivery records do not prevent deletion.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<DeleteNotificationDestinationResponse> deleteNotificationDestination(DeleteNotificationDestinationRequest request, com.oracle.bmc.responses.AsyncHandler<DeleteNotificationDestinationRequest, DeleteNotificationDestinationResponse> handler);
    
    /**
     * Permanently deletes an authorized rule and releases its retry token. No client version or if-match header is required.
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<DeleteNotificationRuleResponse> deleteNotificationRule(DeleteNotificationRuleRequest request, com.oracle.bmc.responses.AsyncHandler<DeleteNotificationRuleRequest, DeleteNotificationRuleResponse> handler);
    
    /**
     * Gets a notification destination that the caller can access. Email destinations include
* recipient addresses. Slack destinations indicate whether a webhook is configured but do
* not return the webhook URL.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<GetNotificationDestinationResponse> getNotificationDestination(GetNotificationDestinationRequest request, com.oracle.bmc.responses.AsyncHandler<GetNotificationDestinationRequest, GetNotificationDestinationResponse> handler);
    
    /**
     * Gets the complete authorized rule, including its version for subsequent updates.
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<GetNotificationRuleResponse> getNotificationRule(GetNotificationRuleRequest request, com.oracle.bmc.responses.AsyncHandler<GetNotificationRuleRequest, GetNotificationRuleResponse> handler);
    
    /**
     * Lists notification destinations that the caller can access. A selected workspace filters
* WORKSPACE destinations only. Results do not include Slack webhook URLs or Email recipient
* addresses. Access is checked for every page; restart pagination if the caller's access
* changes. If the caller can access more than 1000 workspaces, specify workspaceKey.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<ListNotificationDestinationsResponse> listNotificationDestinations(ListNotificationDestinationsRequest request, com.oracle.bmc.responses.AsyncHandler<ListNotificationDestinationsRequest, ListNotificationDestinationsResponse> handler);
    
    /**
     * Lists authorized rules. All supplied filters are combined with AND; pages and total counts reflect the matching rules. Results are ordered by timeCreated DESC with key DESC as a tie-breaker. Reuse the same filters when following page tokens. An omitted filter does not restrict that dimension.
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<ListNotificationRulesResponse> listNotificationRules(ListNotificationRulesRequest request, com.oracle.bmc.responses.AsyncHandler<ListNotificationRulesRequest, ListNotificationRulesResponse> handler);
    
    /**
     * Updates mutable fields of a notification destination. Omitted or null fields are unchanged,
* and an empty description clears it. Channel, visibility scope, workspace, and owner cannot
* be changed. Supply webhookCredentialKey to replace the Slack credential reference;
* omitting it preserves the existing reference. Replacing a Slack credential requires USE
* permission on the replacement. Re-enabling a disabled Slack destination requires USE on
* the effective credential, including the stored credential when the key is omitted.
* Renaming or disabling without replacing the credential does not require credential USE.
* Referenced credentials are not modified or
* deleted. If-Match is optional; when supplied, it must match the current ETag.
* 
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<UpdateNotificationDestinationResponse> updateNotificationDestination(UpdateNotificationDestinationRequest request, com.oracle.bmc.responses.AsyncHandler<UpdateNotificationDestinationRequest, UpdateNotificationDestinationResponse> handler);
    
    /**
     * Updates an authorized rule. Body version is required; a stale version returns 412. Omitted mutable fields remain unchanged. Scope and ownership cannot change. Use isEnabled to enable or disable a rule. The authenticated caller supplies the audit identity.
     * 
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was
     *         provided. Note, if you provide an AsyncHandler and use the Future, some
     *         types of responses (like java.io.InputStream) may not be able to be read in 
     *         both places as the underlying stream may only be consumed once.
     */
    java.util.concurrent.Future<UpdateNotificationRuleResponse> updateNotificationRule(UpdateNotificationRuleRequest request, com.oracle.bmc.responses.AsyncHandler<UpdateNotificationRuleRequest, UpdateNotificationRuleResponse> handler);
    
}
