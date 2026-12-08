// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Derived model for schema of a PostgreSQL external catalog.
*/
export interface PostgresqlSchema extends model.Schema {

   "entityType": string;
}

export namespace PostgresqlSchema {

    export function getJsonObj(obj: PostgresqlSchema, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Schema.getJsonObj(obj) as PostgresqlSchema, ...{
            
        }};

        
        
        return jsonObj;
    }
    export const entityType = 'POSTGRESQL';
    export function getDeserializedJsonObj(obj: PostgresqlSchema, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Schema.getDeserializedJsonObj(obj) as PostgresqlSchema, ...{
            
         }};

        
        
        return jsonObj;
    }
}
