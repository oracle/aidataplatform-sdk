// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * @example Click {@link https://docs.oracle.com/en-us/iaas/tools/typescript-sdk-examples/latest/aidp/ListLineageImportLogs.ts.html |here} to see how to use ListLineageImportLogsRequest.
 */
export interface ListLineageImportLogsRequest extends common.BaseRequest {
/**
 * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
 */
 'aiDataPlatformId': string;
/**
 * Generated lineage import key.
 */
 'lineageImportKey': string;
/**
 * Maximum number of lineage import logs to return in a single response.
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
 * Field used to order returned lineage import logs.
 */
 'sortBy'?: ListLineageImportLogsRequest.SortBy;
/**
 * Unique Oracle-assigned identifier for the request. If you need to contact
* Oracle about a particular request, please provide the request ID.
* The only valid characters for request IDs are letters, numbers,
* underscore, and dash.
* 
 */
 'opcRequestId'?: string;
}

export namespace ListLineageImportLogsRequest {

  export enum SortBy {
    TimeCreated = ("timeCreated")
  }

}
