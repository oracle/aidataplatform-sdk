// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * The supported Phase One masking behavior.
**/
export enum ColumnMaskType {
    Full = "FULL",
    Partial = "PARTIAL",
    
    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownValue = "UNKNOWN_VALUE"
}

export namespace ColumnMaskType {
    export function getJsonObj(obj: ColumnMaskType): ColumnMaskType {
        return obj;
    }
    export function getDeserializedJsonObj(obj: ColumnMaskType): ColumnMaskType {
        return obj;
    }
}

