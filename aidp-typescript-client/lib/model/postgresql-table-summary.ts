// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Derived model for table summary of a PostgreSQL catalog.
*/
export interface PostgresqlTableSummary extends model.TableSummary {

   "entityType": string;
}

export namespace PostgresqlTableSummary {

    export function getJsonObj(obj: PostgresqlTableSummary, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.TableSummary.getJsonObj(obj) as PostgresqlTableSummary, ...{
            
        }};

        
        
        return jsonObj;
    }
    export const entityType = 'POSTGRESQL';
    export function getDeserializedJsonObj(obj: PostgresqlTableSummary, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.TableSummary.getDeserializedJsonObj(obj) as PostgresqlTableSummary, ...{
            
         }};

        
        
        return jsonObj;
    }
}
