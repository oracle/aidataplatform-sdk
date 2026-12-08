// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Table of a Databricks Unity Catalog external catalog.
*/
export interface DatabricksUnityCatalogTable extends model.Table {

   "entityType": string;
}

export namespace DatabricksUnityCatalogTable {

    export function getJsonObj(obj: DatabricksUnityCatalogTable, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Table.getJsonObj(obj) as DatabricksUnityCatalogTable, ...{
            
        }};

        
        
        return jsonObj;
    }
    export const entityType = 'DATABRICKS_UNITY_CATALOG';
    export function getDeserializedJsonObj(obj: DatabricksUnityCatalogTable, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Table.getDeserializedJsonObj(obj) as DatabricksUnityCatalogTable, ...{
            
         }};

        
        
        return jsonObj;
    }
}
