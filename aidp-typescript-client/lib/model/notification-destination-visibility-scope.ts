// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * USER destinations are visible and manageable only by their owner.
* WORKSPACE destinations are visible to authorized workspace users and manageable by
* privileged users and administrators of the owning workspace.
* AIDP destinations are visible to authorized AIDP users and manageable by AIDP administrators.
* IN_APP supports only USER scope.
* 
**/
export enum NotificationDestinationVisibilityScope {
    User = "USER",
    Workspace = "WORKSPACE",
    Aidp = "AIDP",
    
    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownValue = "UNKNOWN_VALUE"
}

export namespace NotificationDestinationVisibilityScope {
    export function getJsonObj(obj: NotificationDestinationVisibilityScope): NotificationDestinationVisibilityScope {
        return obj;
    }
    export function getDeserializedJsonObj(obj: NotificationDestinationVisibilityScope): NotificationDestinationVisibilityScope {
        return obj;
    }
}

