// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * Notification category. Supported categories depend on the selected resource and operation.
**/
export enum NotificationRuleNotificationType {
    Job = "JOB",
    Usage = "USAGE",
    Threshold = "THRESHOLD",
    Resource = "RESOURCE",
    
    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownValue = "UNKNOWN_VALUE"
}

export namespace NotificationRuleNotificationType {
    export function getJsonObj(obj: NotificationRuleNotificationType): NotificationRuleNotificationType {
        return obj;
    }
    export function getDeserializedJsonObj(obj: NotificationRuleNotificationType): NotificationRuleNotificationType {
        return obj;
    }
}

