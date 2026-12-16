// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Standard OMS success envelope containing bounded tool evidence or a preview.
*/
export interface OntologyAssistantToolResultResponse {
    /**
    * Whether OMS completed the request.
    */
    'success'?: boolean;
    /**
    * Bounded tool-owned JSON payload; preserve nested evidence and preview fields.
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

export namespace OntologyAssistantToolResultResponse {







    export function getJsonObj(obj: OntologyAssistantToolResultResponse): object {
        const jsonObj = {...obj, ...{
            






        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyAssistantToolResultResponse): object {
        const jsonObj = {...obj, ...{
            






         }};

        
        
        return jsonObj;
    }
}
