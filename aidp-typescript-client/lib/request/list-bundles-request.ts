// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * @example Click {@link https://docs.oracle.com/en-us/iaas/tools/typescript-sdk-examples/latest/aidp/ListBundles.ts.html |here} to see how to use ListBundlesRequest.
 */
export interface ListBundlesRequest extends common.BaseRequest {
/**
 * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
 */
 'aiDataPlatformId': string;
/**
 * The key of the Workspace
 */
 'workspaceKey': string;
/**
 * Return bundles at this path or directly inside it, for example /Workspace/team. Use isRecursive=true to include all descendants. Omit path to list all visible bundles. Keep path and isRecursive unchanged when following a page token.
 */
 'path'?: string;
/**
 * Include all bundles beneath path, at any depth. Has no effect when path is omitted.
 */
 'isRecursive'?: boolean;
/**
 * Maximum number of visible bundles in this page, from 1 to 100; defaults to 50. Follow opc-next-page even if this page has no items.
 */
 'limit'?: number;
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

