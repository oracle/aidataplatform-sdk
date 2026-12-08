// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* The column-mask definition stored in Ranger. Actor information is recorded in
* API audit events. This response does not report query-engine refresh status.
* 
*/
export interface ColumnMask {
    /**
    * The opaque, stable mask identity returned by the authoritative policy writer.
    */
    'key': string;
    /**
    * A user-friendly name for the column mask.
    */
    'displayName': string;
    /**
    * The purpose of the column mask.
    */
    'description': string;
    'target': model.ColumnMaskTarget;
    'definition': model.MaskDefinition;
    'authorizationCondition': model.ColumnMaskAuthorizationCondition;
    /**
    * The authoritative policy version used for optimistic concurrency. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'version': number;

}

export namespace ColumnMask {








    export function getJsonObj(obj: ColumnMask): object {
        const jsonObj = {...obj, ...{
            



                'target': obj.target ?
                
                
                model.ColumnMaskTarget.getJsonObj(obj.target) : undefined,
                'definition': obj.definition ?
                
                
                model.MaskDefinition.getJsonObj(obj.definition) : undefined,
                'authorizationCondition': obj.authorizationCondition ?
                
                
                model.ColumnMaskAuthorizationCondition.getJsonObj(obj.authorizationCondition) : undefined,

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: ColumnMask): object {
        const jsonObj = {...obj, ...{
            



                    'target': obj.target ?
                
                
                model.ColumnMaskTarget.getDeserializedJsonObj(obj.target) : undefined,
                    'definition': obj.definition ?
                
                
                model.MaskDefinition.getDeserializedJsonObj(obj.definition) : undefined,
                    'authorizationCondition': obj.authorizationCondition ?
                
                
                model.ColumnMaskAuthorizationCondition.getDeserializedJsonObj(obj.authorizationCondition) : undefined,

         }};

        
        
        return jsonObj;
    }
}
