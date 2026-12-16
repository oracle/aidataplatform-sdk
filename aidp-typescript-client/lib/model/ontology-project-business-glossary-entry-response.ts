// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* OMS response containing one business glossary entry.
*/
export interface OntologyProjectBusinessGlossaryEntryResponse {
    /**
    * Whether OMS completed the request successfully.
    */
    'success'?: boolean;
    'data'?: model.OntologyProjectBusinessGlossaryEntry;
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

export namespace OntologyProjectBusinessGlossaryEntryResponse {







    export function getJsonObj(obj: OntologyProjectBusinessGlossaryEntryResponse): object {
        const jsonObj = {...obj, ...{
            

                'data': obj.data ?
                
                
                model.OntologyProjectBusinessGlossaryEntry.getJsonObj(obj.data) : undefined,




        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectBusinessGlossaryEntryResponse): object {
        const jsonObj = {...obj, ...{
            

                    'data': obj.data ?
                
                
                model.OntologyProjectBusinessGlossaryEntry.getDeserializedJsonObj(obj.data) : undefined,




         }};

        
        
        return jsonObj;
    }
}
