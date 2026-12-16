// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* OMS response envelope containing the current DFL enrichment state.
*/
export interface OntologyProjectEnrichmentStateResponse {
    /**
    * Indicates whether OMS completed the request successfully.
    */
    'success'?: boolean;
    'data'?: model.OntologyProjectEnrichmentState;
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

export namespace OntologyProjectEnrichmentStateResponse {







    export function getJsonObj(obj: OntologyProjectEnrichmentStateResponse): object {
        const jsonObj = {...obj, ...{
            

                'data': obj.data ?
                
                
                model.OntologyProjectEnrichmentState.getJsonObj(obj.data) : undefined,




        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectEnrichmentStateResponse): object {
        const jsonObj = {...obj, ...{
            

                    'data': obj.data ?
                
                
                model.OntologyProjectEnrichmentState.getDeserializedJsonObj(obj.data) : undefined,




         }};

        
        
        return jsonObj;
    }
}
