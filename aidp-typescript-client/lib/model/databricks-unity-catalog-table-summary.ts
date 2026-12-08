// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Table summary of a Databricks Unity Catalog external catalog.
*/
export interface DatabricksUnityCatalogTableSummary extends model.TableSummary {

   "entityType": string;
}

export namespace DatabricksUnityCatalogTableSummary {

    export function getJsonObj(obj: DatabricksUnityCatalogTableSummary, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.TableSummary.getJsonObj(obj) as DatabricksUnityCatalogTableSummary, ...{
            
        }};

        
        
        return jsonObj;
    }
    export const entityType = 'DATABRICKS_UNITY_CATALOG';
    export function getDeserializedJsonObj(obj: DatabricksUnityCatalogTableSummary, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.TableSummary.getDeserializedJsonObj(obj) as DatabricksUnityCatalogTableSummary, ...{
            
         }};

        
        
        return jsonObj;
    }
}
