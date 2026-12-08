// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * @example Click {@link https://docs.oracle.com/en-us/iaas/tools/typescript-sdk-examples/latest/aidp/CreateNotificationRule.ts.html |here} to see how to use CreateNotificationRuleRequest.
 */
export interface CreateNotificationRuleRequest extends common.BaseRequest {
/**
 * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
 */
 'aiDataPlatformId': string;
/**
 * Notification rule configuration.
 */
 'createNotificationRuleDetails':  model.CreateNotificationRuleDetails;
/**
 * Optional create retry token, at most 200 UTF-8 bytes. Blank tokens are treated as absent.
* Scoped to the data lake and workspace, or data-lake-wide scope when workspaceKey is absent.
* Reuse returns the existing rule without comparing request bodies. No time-based expiry;
* the association remains until the rule is deleted. Access must be authorized on retries too.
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

