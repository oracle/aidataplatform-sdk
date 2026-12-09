// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Compute identity, display name and type captured at the latest successful publish. Status reads do not refresh this historical snapshot from live compute resources.
* 
*/
export interface BundleComputeReference {
    /**
    * Stable workspace compute key/OCID used for subsequent compute lookups.
    */
    'id': string;
    /**
    * Display name captured at publish time. Omitted if unavailable in that snapshot.
    */
    'name'?: string;
    /**
    * Compute category captured from the bundle dependency graph.
    */
    'type'?: BundleComputeReference.Type;

}

export namespace BundleComputeReference {



    export enum Type {
    
    JobCompute = "JOB_COMPUTE",
    AiCompute = "AI_COMPUTE",
    /**
    * This value is used if a service returns a value for this enum that is not recognized by this
    * version of the SDK.
    */
    UnknownValue = "UNKNOWN_VALUE"
}


    export function getJsonObj(obj: BundleComputeReference): object {
        const jsonObj = {...obj, ...{
            



        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: BundleComputeReference): object {
        const jsonObj = {...obj, ...{
            



         }};

        
        
        return jsonObj;
    }
}
