// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* A page of column-mask summaries for one table.
*/
export interface ColumnMaskCollection {
    /**
    * Column-mask summaries in this page.
    */
    'items': Array<model.ColumnMaskSummary>;

}

export namespace ColumnMaskCollection {


    export function getJsonObj(obj: ColumnMaskCollection): object {
        const jsonObj = {...obj, ...{
            
                'items': obj.items ?
                
                obj.items.map((item)=>{return model.ColumnMaskSummary.getJsonObj(item)})
                
                 : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: ColumnMaskCollection): object {
        const jsonObj = {...obj, ...{
            
                    'items': obj.items ?
                
                obj.items.map((item)=>{return model.ColumnMaskSummary.getDeserializedJsonObj(item)})
                
                 : undefined,
         }};

        
        
        return jsonObj;
    }
}
