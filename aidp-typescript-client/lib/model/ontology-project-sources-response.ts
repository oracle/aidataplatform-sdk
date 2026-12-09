// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* OMS response containing the configured project sources.
*/
export interface OntologyProjectSourcesResponse {
    /**
    * Whether OMS completed the request successfully.
    */
    'success'?: boolean;
    'data'?: model.OntologyProjectSources;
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

export namespace OntologyProjectSourcesResponse {







    export function getJsonObj(obj: OntologyProjectSourcesResponse): object {
        const jsonObj = {...obj, ...{
            

                'data': obj.data ?
                
                
                model.OntologyProjectSources.getJsonObj(obj.data) : undefined,




        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectSourcesResponse): object {
        const jsonObj = {...obj, ...{
            

                    'data': obj.data ?
                
                
                model.OntologyProjectSources.getDeserializedJsonObj(obj.data) : undefined,




         }};

        
        
        return jsonObj;
    }
}
