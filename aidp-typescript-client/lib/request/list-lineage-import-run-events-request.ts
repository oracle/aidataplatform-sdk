// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * @example Click {@link https://docs.oracle.com/en-us/iaas/tools/typescript-sdk-examples/latest/aidp/ListLineageImportRunEvents.ts.html |here} to see how to use ListLineageImportRunEventsRequest.
 */
export interface ListLineageImportRunEventsRequest extends common.BaseRequest {
/**
 * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
 */
 'aiDataPlatformId': string;
/**
 * Generated lineage import key.
 */
 'lineageImportKey': string;
/**
 * Maximum number of lineage import run events to return in a single response.
 */
 'limit'?: number;
/**
 * The value of the {@code opc-next-page} response header from the previous list request.
 */
 'page'?: string;
/**
 * The sort order to use, either ascending ({@code ASC}) or descending ({@code DESC}).
 */
 'sortOrder'?: model.SortOrder;
/**
 * Field used to order returned lineage import run events.
 */
 'sortBy'?: ListLineageImportRunEventsRequest.SortBy;
/**
 * Unique Oracle-assigned identifier for the request. If you need to contact
* Oracle about a particular request, please provide the request ID.
* The only valid characters for request IDs are letters, numbers,
* underscore, and dash.
* 
 */
 'opcRequestId'?: string;
}

export namespace ListLineageImportRunEventsRequest {

  export enum SortBy {
    EventTime = ("eventTime")
  }

}
