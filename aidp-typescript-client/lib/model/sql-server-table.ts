// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Derived model for table of a Microsoft SQL Server catalog.
*/
export interface SqlServerTable extends model.Table {

   "entityType": string;
}

export namespace SqlServerTable {

    export function getJsonObj(obj: SqlServerTable, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Table.getJsonObj(obj) as SqlServerTable, ...{
            
        }};

        
        
        return jsonObj;
    }
    export const entityType = 'SQLSERVER';
    export function getDeserializedJsonObj(obj: SqlServerTable, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.Table.getDeserializedJsonObj(obj) as SqlServerTable, ...{
            
         }};

        
        
        return jsonObj;
    }
}
