// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * @example Click {@link https://docs.oracle.com/en-us/iaas/tools/typescript-sdk-examples/latest/aidp/ListNotificationRules.ts.html |here} to see how to use ListNotificationRulesRequest.
 */
export interface ListNotificationRulesRequest extends common.BaseRequest {
/**
 * The [OCID]({{DOC_SERVER_URL}}/iaas/Content/General/Concepts/identifiers.htm) of the AI Data Platform (Data Lake) instance.
 */
 'aiDataPlatformId': string;
/**
 * Exact notification category filter.
 */
 'notificationType'?: model.NotificationRuleNotificationType;
/**
 * Matches the parent resourceType in the resource selectors. For example, WORKSPACE matches workspace job and cluster rules. Does not match subResourceType implicitly.
 */
 'resourceType'?: string;
/**
 * Matches an operationType in the action triggers.
 */
 'operationType'?: string;
/**
 * Matches rules referencing at least one destination of this channel type.
 */
 'destinationType'?: model.NotificationRuleDestinationType;
/**
 * ENABLED matches isEnabled=true; DISABLED matches isEnabled=false. This is not lifecycleState.
 */
 'status'?: model.NotificationRuleStatus;
/**
 * Case-insensitive literal substring filter for the rule display name.
 */
 'displayNameContains'?: string;
/**
 * For list pagination. The value of the opc-next-page response header from the previous
* \"List\" call. For important details about how pagination works, see
* [List Pagination]({{DOC_SERVER_URL}}/iaas/Content/API/Concepts/usingapi.htm#nine).
* 
 */
 'page'?: string;
/**
 * Maximum number of rules in a page.
 */
 'limit'?: number;
/**
 * Unique Oracle-assigned identifier for the request. If you need to contact
* Oracle about a particular request, please provide the request ID.
* The only valid characters for request IDs are letters, numbers,
* underscore, and dash.
* 
 */
 'opcRequestId'?: string;
}

