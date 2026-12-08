// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * @example Click {@link https://docs.oracle.com/en-us/iaas/tools/typescript-sdk-examples/latest/aidp/UpdateNotificationDestination.ts.html |here} to see how to use UpdateNotificationDestinationRequest.
 */
export interface UpdateNotificationDestinationRequest extends common.BaseRequest {
/**
 * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
 */
 'aiDataPlatformId': string;
/**
 * The notification destination key.
 */
 'notificationDestinationKey': string;
/**
 * Details for the notification destination update.
 */
 'updateNotificationDestinationDetails':  model.UpdateNotificationDestinationDetails;
/**
 * Optional ETag from create, get or update. If supplied on update or delete,
* a stale value returns 412. Omit this header to skip the client ETag precondition.
* 
 */
 'ifMatch'?: string;
/**
 * Unique Oracle-assigned identifier for the request. If you need to contact
* Oracle about a particular request, please provide the request ID.
* The only valid characters for request IDs are letters, numbers,
* underscore, and dash.
* 
 */
 'opcRequestId'?: string;
}

