// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Derived model for schema summary of a PostgreSQL external catalog.
*/
export interface PostgresqlSchemaSummary extends model.SchemaSummary {

   "entityType": string;
}

export namespace PostgresqlSchemaSummary {

    export function getJsonObj(obj: PostgresqlSchemaSummary, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.SchemaSummary.getJsonObj(obj) as PostgresqlSchemaSummary, ...{
            
        }};

        
        
        return jsonObj;
    }
    export const entityType = 'POSTGRESQL';
    export function getDeserializedJsonObj(obj: PostgresqlSchemaSummary, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.SchemaSummary.getDeserializedJsonObj(obj) as PostgresqlSchemaSummary, ...{
            
         }};

        
        
        return jsonObj;
    }
}
