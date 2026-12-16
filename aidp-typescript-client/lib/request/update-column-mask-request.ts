// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * @example Click {@link https://docs.oracle.com/en-us/iaas/tools/typescript-sdk-examples/latest/aidp/UpdateColumnMask.ts.html |here} to see how to use UpdateColumnMaskRequest.
 */
export interface UpdateColumnMaskRequest extends common.BaseRequest {
/**
 * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
 */
 'aiDataPlatformId': string;
/**
 * The fully qualified name of the table in the format <catalog_name>.<schema_name>.<table_name>.
 */
 'tableKey': string;
/**
 * The raw target column name after strict UTF-8 percent-decoding. The service
* canonicalizes the decoded name using the catalog's identifier rules and rejects
* duplicate, ambiguous, or malformed encodings.
* 
 */
 'columnName': string;
/**
 * The complete mutable column-mask properties to validate and replace.
 */
 'updateColumnMaskDetails':  model.UpdateColumnMaskDetails;
/**
 * The ETag of the current column-mask resource for optimistic concurrency control.
 */
 'ifMatch': string;
/**
 * Identifies a request. Reuse the same token only when retrying the same request.
* 
 */
 'opcRetryToken': string;
/**
 * Unique Oracle-assigned identifier for the request. If you need to contact
* Oracle about a particular request, please provide the request ID.
* The only valid characters for request IDs are letters, numbers,
* underscore, and dash.
* 
 */
 'opcRequestId'?: string;
}

