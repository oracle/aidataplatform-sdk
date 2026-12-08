// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Derived model for schema summary of a Microsoft SQL Server external catalog.
*/
export interface SqlServerSchemaSummary extends model.SchemaSummary {

   "entityType": string;
}

export namespace SqlServerSchemaSummary {

    export function getJsonObj(obj: SqlServerSchemaSummary, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.SchemaSummary.getJsonObj(obj) as SqlServerSchemaSummary, ...{
            
        }};

        
        
        return jsonObj;
    }
    export const entityType = 'SQLSERVER';
    export function getDeserializedJsonObj(obj: SqlServerSchemaSummary, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.SchemaSummary.getDeserializedJsonObj(obj) as SqlServerSchemaSummary, ...{
            
         }};

        
        
        return jsonObj;
    }
}
