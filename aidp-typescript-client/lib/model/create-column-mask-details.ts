// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Details used to create a Phase One column mask on a managed or external Standard Catalog table.
*/
export interface CreateColumnMaskDetails {
    /**
    * A user-friendly name for the column mask.
    */
    'displayName': string;
    /**
    * The purpose of the column mask.
    */
    'description': string;
    /**
    * The canonical name of the protected column.
    */
    'columnName': string;
    'definition': model.MaskDefinition;
    'authorizationCondition': model.ColumnMaskAuthorizationCondition;

}

export namespace CreateColumnMaskDetails {






    export function getJsonObj(obj: CreateColumnMaskDetails): object {
        const jsonObj = {...obj, ...{
            



                'definition': obj.definition ?
                
                
                model.MaskDefinition.getJsonObj(obj.definition) : undefined,
                'authorizationCondition': obj.authorizationCondition ?
                
                
                model.ColumnMaskAuthorizationCondition.getJsonObj(obj.authorizationCondition) : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: CreateColumnMaskDetails): object {
        const jsonObj = {...obj, ...{
            



                    'definition': obj.definition ?
                
                
                model.MaskDefinition.getDeserializedJsonObj(obj.definition) : undefined,
                    'authorizationCondition': obj.authorizationCondition ?
                
                
                model.ColumnMaskAuthorizationCondition.getDeserializedJsonObj(obj.authorizationCondition) : undefined,
         }};

        
        
        return jsonObj;
    }
}
