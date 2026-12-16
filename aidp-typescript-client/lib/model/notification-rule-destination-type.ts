// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * Delivery channel of a configured notification destination.
**/
export enum NotificationRuleDestinationType {
    InApp = "IN_APP",
    Email = "EMAIL",
    Slack = "SLACK"
    
}

export namespace NotificationRuleDestinationType {
    export function getJsonObj(obj: NotificationRuleDestinationType): NotificationRuleDestinationType {
        return obj;
    }
    export function getDeserializedJsonObj(obj: NotificationRuleDestinationType): NotificationRuleDestinationType {
        return obj;
    }
}

