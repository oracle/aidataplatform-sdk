// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Schema summary of a Databricks Unity Catalog external catalog.
*/
export interface DatabricksUnityCatalogSchemaSummary extends model.SchemaSummary {

   "entityType": string;
}

export namespace DatabricksUnityCatalogSchemaSummary {

    export function getJsonObj(obj: DatabricksUnityCatalogSchemaSummary, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.SchemaSummary.getJsonObj(obj) as DatabricksUnityCatalogSchemaSummary, ...{
            
        }};

        
        
        return jsonObj;
    }
    export const entityType = 'DATABRICKS_UNITY_CATALOG';
    export function getDeserializedJsonObj(obj: DatabricksUnityCatalogSchemaSummary, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.SchemaSummary.getDeserializedJsonObj(obj) as DatabricksUnityCatalogSchemaSummary, ...{
            
         }};

        
        
        return jsonObj;
    }
}
