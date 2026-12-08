// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* A prospective Phase One guided mask to validate without reading target-table data.
*/
export interface ValidateColumnMaskDetails {
    /**
    * The canonical name of the protected column.
    */
    'columnName': string;
    'definition': model.MaskDefinition;
    'authorizationCondition': model.ColumnMaskAuthorizationCondition;

}

export namespace ValidateColumnMaskDetails {




    export function getJsonObj(obj: ValidateColumnMaskDetails): object {
        const jsonObj = {...obj, ...{
            

                'definition': obj.definition ?
                
                
                model.MaskDefinition.getJsonObj(obj.definition) : undefined,
                'authorizationCondition': obj.authorizationCondition ?
                
                
                model.ColumnMaskAuthorizationCondition.getJsonObj(obj.authorizationCondition) : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: ValidateColumnMaskDetails): object {
        const jsonObj = {...obj, ...{
            

                    'definition': obj.definition ?
                
                
                model.MaskDefinition.getDeserializedJsonObj(obj.definition) : undefined,
                    'authorizationCondition': obj.authorizationCondition ?
                
                
                model.ColumnMaskAuthorizationCondition.getDeserializedJsonObj(obj.authorizationCondition) : undefined,
         }};

        
        
        return jsonObj;
    }
}
