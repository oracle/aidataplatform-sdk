// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * Type of audience for the notification.
**/
export enum AudienceType {
    User = "USER",
    Admin = "ADMIN",
    
    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownValue = "UNKNOWN_VALUE"
}

export namespace AudienceType {
    export function getJsonObj(obj: AudienceType): AudienceType {
        return obj;
    }
    export function getDeserializedJsonObj(obj: AudienceType): AudienceType {
        return obj;
    }
}

