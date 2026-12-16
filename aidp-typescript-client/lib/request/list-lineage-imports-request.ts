// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * @example Click {@link https://docs.oracle.com/en-us/iaas/tools/typescript-sdk-examples/latest/aidp/ListLineageImports.ts.html |here} to see how to use ListLineageImportsRequest.
 */
export interface ListLineageImportsRequest extends common.BaseRequest {
/**
 * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
 */
 'aiDataPlatformId': string;
/**
 * Filter imports by lifecycle state.
 */
 'lifecycleState'?: model.LineageImportLifecycleState;
/**
 * Filter imports by producer name substring.
 */
 'producerNameContains'?: string;
/**
 * Filter imports by producer URI.
 */
 'producerUri'?: string;
/**
 * Filter imports by OpenLineage job namespace.
 */
 'jobNamespace'?: string;
/**
 * Inclusive lower bound on timeCreated in RFC 3339 format. If omitted, no lower time bound is applied.
 */
 'timeBegin'?: Date;
/**
 * Inclusive upper bound on timeCreated in RFC 3339 format. If omitted, no upper time bound is applied.
 */
 'timeEnd'?: Date;
/**
 * Maximum number of lineage import results to return in a single response.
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
 * Field used to order returned lineage imports.
 */
 'sortBy'?: ListLineageImportsRequest.SortBy;
/**
 * Unique Oracle-assigned identifier for the request. If you need to contact
* Oracle about a particular request, please provide the request ID.
* The only valid characters for request IDs are letters, numbers,
* underscore, and dash.
* 
 */
 'opcRequestId'?: string;
}

export namespace ListLineageImportsRequest {

  export enum SortBy {
    TimeCreated = ("timeCreated")
  }

}
