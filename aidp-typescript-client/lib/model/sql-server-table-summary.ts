// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Derived model for table summary of a Microsoft SQL Server catalog.
*/
export interface SqlServerTableSummary extends model.TableSummary {

   "entityType": string;
}

export namespace SqlServerTableSummary {

    export function getJsonObj(obj: SqlServerTableSummary, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.TableSummary.getJsonObj(obj) as SqlServerTableSummary, ...{
            
        }};

        
        
        return jsonObj;
    }
    export const entityType = 'SQLSERVER';
    export function getDeserializedJsonObj(obj: SqlServerTableSummary, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.TableSummary.getDeserializedJsonObj(obj) as SqlServerTableSummary, ...{
            
         }};

        
        
        return jsonObj;
    }
}
