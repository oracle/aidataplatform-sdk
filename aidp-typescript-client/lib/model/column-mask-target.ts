// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* The table and named column protected by a column mask.
*/
export interface ColumnMaskTarget {
    /**
    * The fully qualified table name in the format catalog.schema.table.
    */
    'tableKey': string;
    /**
    * The canonical name of the protected column.
    */
    'columnName': string;
    /**
    * The canonical logical type of the protected column.
    */
    'columnType': string;

}

export namespace ColumnMaskTarget {




    export function getJsonObj(obj: ColumnMaskTarget): object {
        const jsonObj = {...obj, ...{
            



        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: ColumnMaskTarget): object {
        const jsonObj = {...obj, ...{
            



         }};

        
        
        return jsonObj;
    }
}
