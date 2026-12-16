// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Derived model for table of a standard catalog.
*/
export interface StandardTable extends model.Table {
    /**
    * Response-only mask identities for columns visible in this table response.
* Present only for table administrators when authoritative management metadata
* is available. Omitted means unknown or unavailable; an empty list means no masks.
* This metadata never grants SELECT or bypasses runtime masking.
* 
    */
    'columnMaskSummaries'?: Array<model.ColumnMaskSummary>;

   "entityType": string;
}

export namespace StandardTable {


    export function getJsonObj(obj: StandardTable, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Table.getJsonObj(obj) as StandardTable, ...{
            
                'columnMaskSummaries': obj.columnMaskSummaries ?
                
                obj.columnMaskSummaries.map((item)=>{return model.ColumnMaskSummary.getJsonObj(item)})
                
                 : undefined,
        }};

        
        
        return jsonObj;
    }
    export const entityType = 'STANDARD';
    export function getDeserializedJsonObj(obj: StandardTable, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Table.getDeserializedJsonObj(obj) as StandardTable, ...{
            
                    'columnMaskSummaries': obj.columnMaskSummaries ?
                
                obj.columnMaskSummaries.map((item)=>{return model.ColumnMaskSummary.getDeserializedJsonObj(item)})
                
                 : undefined,
         }};

        
        
        return jsonObj;
    }
}
