// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * Delivery channel for a reusable notification destination. IN_APP delivers to the
* owner's Notification Center through the existing in-app notification flow.
* 
**/
export enum NotificationDestinationChannelType {
    Email = "EMAIL",
    Slack = "SLACK",
    InApp = "IN_APP",
    
    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownValue = "UNKNOWN_VALUE"
}

export namespace NotificationDestinationChannelType {
    export function getJsonObj(obj: NotificationDestinationChannelType): NotificationDestinationChannelType {
        return obj;
    }
    export function getDeserializedJsonObj(obj: NotificationDestinationChannelType): NotificationDestinationChannelType {
        return obj;
    }
}

