// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * @example Click {@link https://docs.oracle.com/en-us/iaas/tools/typescript-sdk-examples/latest/aidp/ListNotificationDestinations.ts.html |here} to see how to use ListNotificationDestinationsRequest.
 */
export interface ListNotificationDestinationsRequest extends common.BaseRequest {
/**
 * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
 */
 'aiDataPlatformId': string;
/**
 * Optional selected workspace. It must be accessible to the caller and narrows only
* WORKSPACE destinations. USER-owned and AIDP destinations remain eligible.
* Without a selection, all authorized workspaces are included.
* 
 */
 'workspaceKey'?: string;
/**
 * Optional visibility-scope filter, applied within the caller's access.
 */
 'visibilityScope'?: model.NotificationDestinationVisibilityScope;
/**
 * Optional delivery-channel filter.
 */
 'channelType'?: model.NotificationDestinationChannelType;
/**
 * Optional enabled-state filter.
 */
 'isEnabled'?: boolean;
/**
 * Exact display-name filter.
 */
 'displayName'?: string;
/**
 * Case-insensitive display-name substring filter.
 */
 'displayNameContains'?: string;
/**
 * Maximum number of summaries returned in a page.
 */
 'limit'?: number;
/**
 * Sort field; destination key is a deterministic tie breaker.
 */
 'sortBy'?: ListNotificationDestinationsRequest.SortBy;
/**
 * Defaults to DESC for timeCreated and ASC for displayName.
 */
 'sortOrder'?: ListNotificationDestinationsRequest.SortOrder;
/**
 * For list pagination. The value of the opc-next-page response header from the previous
* \"List\" call. For important details about how pagination works, see
* [List Pagination]({{DOC_SERVER_URL}}/iaas/Content/API/Concepts/usingapi.htm#nine).
* 
 */
 'page'?: string;
/**
 * Unique Oracle-assigned identifier for the request. If you need to contact
* Oracle about a particular request, please provide the request ID.
* The only valid characters for request IDs are letters, numbers,
* underscore, and dash.
* 
 */
 'opcRequestId'?: string;
}

export namespace ListNotificationDestinationsRequest {

  export enum SortBy {
    TimeCreated = ("timeCreated"),
    DisplayName = ("displayName")
  }

  export enum SortOrder {
    Asc = ("ASC"),
    Desc = ("DESC")
  }

}
