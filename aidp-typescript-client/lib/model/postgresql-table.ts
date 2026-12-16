// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Derived model for table of a PostgreSQL catalog.
*/
export interface PostgresqlTable extends model.Table {

   "entityType": string;
}

export namespace PostgresqlTable {

    export function getJsonObj(obj: PostgresqlTable, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Table.getJsonObj(obj) as PostgresqlTable, ...{
            
        }};

        
        
        return jsonObj;
    }
    export const entityType = 'POSTGRESQL';
    export function getDeserializedJsonObj(obj: PostgresqlTable, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Table.getDeserializedJsonObj(obj) as PostgresqlTable, ...{
            
         }};

        
        
        return jsonObj;
    }
}
