// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * Status of the operation.
**/
export enum OperationStatus {
    Success = "SUCCESS",
    Failed = "FAILED",
    Warning = "WARNING",
    Error = "ERROR"
    
}

export namespace OperationStatus {
    export function getJsonObj(obj: OperationStatus): OperationStatus {
        return obj;
    }
    export function getDeserializedJsonObj(obj: OperationStatus): OperationStatus {
        return obj;
    }
}

