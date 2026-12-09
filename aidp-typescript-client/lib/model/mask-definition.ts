// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* A closed, versioned Phase One guided-mask definition. {@code FULL} requires exactly
* {@code fullMaskConfig}; {@code PARTIAL} requires exactly {@code partialMaskConfig}. Pattern, regex,
* null, expression, and customer-authored SQL masks are not accepted in Phase One.
* 
*/
export interface MaskDefinition {
    /**
    * The column-mask definition schema version.
    */
    'schemaVersion': string;
    /**
    * The guided mask type.
    */
    'type': model.ColumnMaskType;
    'fullMaskConfig'?: model.FullColumnMaskConfig;
    'partialMaskConfig'?: model.PartialColumnMaskConfig;

}

export namespace MaskDefinition {





    export function getJsonObj(obj: MaskDefinition): object {
        const jsonObj = {...obj, ...{
            


                'fullMaskConfig': obj.fullMaskConfig ?
                
                
                model.FullColumnMaskConfig.getJsonObj(obj.fullMaskConfig) : undefined,
                'partialMaskConfig': obj.partialMaskConfig ?
                
                
                model.PartialColumnMaskConfig.getJsonObj(obj.partialMaskConfig) : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: MaskDefinition): object {
        const jsonObj = {...obj, ...{
            


                    'fullMaskConfig': obj.fullMaskConfig ?
                
                
                model.FullColumnMaskConfig.getDeserializedJsonObj(obj.fullMaskConfig) : undefined,
                    'partialMaskConfig': obj.partialMaskConfig ?
                
                
                model.PartialColumnMaskConfig.getDeserializedJsonObj(obj.partialMaskConfig) : undefined,
         }};

        
        
        return jsonObj;
    }
}
