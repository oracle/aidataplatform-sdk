// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Derived model for schema of a Microsoft SQL Server external catalog.
*/
export interface SqlServerSchema extends model.Schema {

   "entityType": string;
}

export namespace SqlServerSchema {

    export function getJsonObj(obj: SqlServerSchema, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Schema.getJsonObj(obj) as SqlServerSchema, ...{
            
        }};

        
        
        return jsonObj;
    }
    export const entityType = 'SQLSERVER';
    export function getDeserializedJsonObj(obj: SqlServerSchema, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Schema.getDeserializedJsonObj(obj) as SqlServerSchema, ...{
            
         }};

        
        
        return jsonObj;
    }
}
