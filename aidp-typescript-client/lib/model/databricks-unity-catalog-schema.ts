// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Schema of a Databricks Unity Catalog external catalog.
*/
export interface DatabricksUnityCatalogSchema extends model.Schema {

   "entityType": string;
}

export namespace DatabricksUnityCatalogSchema {

    export function getJsonObj(obj: DatabricksUnityCatalogSchema, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Schema.getJsonObj(obj) as DatabricksUnityCatalogSchema, ...{
            
        }};

        
        
        return jsonObj;
    }
    export const entityType = 'DATABRICKS_UNITY_CATALOG';
    export function getDeserializedJsonObj(obj: DatabricksUnityCatalogSchema, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Schema.getDeserializedJsonObj(obj) as DatabricksUnityCatalogSchema, ...{
            
         }};

        
        
        return jsonObj;
    }
}
