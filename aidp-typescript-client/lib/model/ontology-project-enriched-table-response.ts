// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* OMS response envelope containing DFL enriched metadata for one table or column update.
*/
export interface OntologyProjectEnrichedTableResponse {
    /**
    * Indicates whether OMS completed the request successfully.
    */
    'success'?: boolean;
    /**
    * DFL passthrough payload containing enriched metadata for a single ontology project table. The payload remains open because DFL owns the snake-case field names and may add fields without an OMS contract change.
    */
    'data'?: any;
    /**
    * HTTP-equivalent status code reported by the Ontology Manager backend. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'status'?: number;
    /**
    * Backend request identifier for tracing.
    */
    'opcRequestId'?: string;
    /**
    * Time the response was produced.
    */
    'timestamp'?: Date;
    /**
    * Optional human-readable message describing the response.
    */
    'message'?: string;

}

export namespace OntologyProjectEnrichedTableResponse {







    export function getJsonObj(obj: OntologyProjectEnrichedTableResponse): object {
        const jsonObj = {...obj, ...{
            






        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectEnrichedTableResponse): object {
        const jsonObj = {...obj, ...{
            






         }};

        
        
        return jsonObj;
    }
}
