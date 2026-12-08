// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * Whether a rule is enabled. Independent of its persistence lifecycle state.
**/
export enum NotificationRuleStatus {
    Enabled = "ENABLED",
    Disabled = "DISABLED"
    
}

export namespace NotificationRuleStatus {
    export function getJsonObj(obj: NotificationRuleStatus): NotificationRuleStatus {
        return obj;
    }
    export function getDeserializedJsonObj(obj: NotificationRuleStatus): NotificationRuleStatus {
        return obj;
    }
}

