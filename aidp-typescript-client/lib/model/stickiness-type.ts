// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * A Transient notification gets closed automatically after some time.
**/
export enum StickinessType {
    Transient = "TRANSIENT"
    
}

export namespace StickinessType {
    export function getJsonObj(obj: StickinessType): StickinessType {
        return obj;
    }
    export function getDeserializedJsonObj(obj: StickinessType): StickinessType {
        return obj;
    }
}

