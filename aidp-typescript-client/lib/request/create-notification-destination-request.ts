// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * @example Click {@link https://docs.oracle.com/en-us/iaas/tools/typescript-sdk-examples/latest/aidp/CreateNotificationDestination.ts.html |here} to see how to use CreateNotificationDestinationRequest.
 */
export interface CreateNotificationDestinationRequest extends common.BaseRequest {
/**
 * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
 */
 'aiDataPlatformId': string;
/**
 * Details for the notification destination to create.
 */
 'createNotificationDestinationDetails':  model.CreateNotificationDestinationDetails;
/**
 * Optional create retry token, at most 200 UTF-8 bytes. Blank tokens are treated as absent.
* Tokens are scoped to the caller and AIDP. While the destination exists, reuse returns its
* current stored state without comparing or applying the repeated request body. Deleting the
* destination releases the token for reuse. Create retries never replace an existing
* Slack credential reference or modify the referenced credential.
* 
 */
 'opcRetryToken'?: string;
/**
 * Unique Oracle-assigned identifier for the request. If you need to contact
* Oracle about a particular request, please provide the request ID.
* The only valid characters for request IDs are letters, numbers,
* underscore, and dash.
* 
 */
 'opcRequestId'?: string;
}

