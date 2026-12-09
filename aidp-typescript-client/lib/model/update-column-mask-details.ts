// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Complete mutable details used to replace an existing column-mask definition.
*/
export interface UpdateColumnMaskDetails {
    /**
    * A user-friendly name for the column mask.
    */
    'displayName': string;
    /**
    * The purpose of the column mask.
    */
    'description': string;
    'definition': model.MaskDefinition;
    'authorizationCondition': model.ColumnMaskAuthorizationCondition;

}

export namespace UpdateColumnMaskDetails {





    export function getJsonObj(obj: UpdateColumnMaskDetails): object {
        const jsonObj = {...obj, ...{
            


                'definition': obj.definition ?
                
                
                model.MaskDefinition.getJsonObj(obj.definition) : undefined,
                'authorizationCondition': obj.authorizationCondition ?
                
                
                model.ColumnMaskAuthorizationCondition.getJsonObj(obj.authorizationCondition) : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: UpdateColumnMaskDetails): object {
        const jsonObj = {...obj, ...{
            


                    'definition': obj.definition ?
                
                
                model.MaskDefinition.getDeserializedJsonObj(obj.definition) : undefined,
                    'authorizationCondition': obj.authorizationCondition ?
                
                
                model.ColumnMaskAuthorizationCondition.getDeserializedJsonObj(obj.authorizationCondition) : undefined,
         }};

        
        
        return jsonObj;
    }
}
