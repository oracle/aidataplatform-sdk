// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* OMS response envelope containing DFL enriched table summaries.
*/
export interface OntologyProjectEnrichedTablesResponse {
    /**
    * Indicates whether OMS completed the request successfully.
    */
    'success'?: boolean;
    /**
    * DFL passthrough payload for listing enriched tables for an ontology project. The payload remains open because DFL owns the snake-case field names and may add fields without an OMS contract change.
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

export namespace OntologyProjectEnrichedTablesResponse {







    export function getJsonObj(obj: OntologyProjectEnrichedTablesResponse): object {
        const jsonObj = {...obj, ...{
            






        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectEnrichedTablesResponse): object {
        const jsonObj = {...obj, ...{
            






         }};

        
        
        return jsonObj;
    }
}
