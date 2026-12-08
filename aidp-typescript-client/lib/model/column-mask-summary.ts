// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Response-only discovery metadata for a protected table column.
*/
export interface ColumnMaskSummary {
    /**
    * The canonical name of the protected column.
    */
    'columnName': string;
    /**
    * The opaque, stable mask key used to correlate the lifecycle resource.
    */
    'maskKey': string;

}

export namespace ColumnMaskSummary {



    export function getJsonObj(obj: ColumnMaskSummary): object {
        const jsonObj = {...obj, ...{
            


        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: ColumnMaskSummary): object {
        const jsonObj = {...obj, ...{
            


         }};

        
        
        return jsonObj;
    }
}
