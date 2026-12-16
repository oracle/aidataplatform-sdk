// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* OMS response containing one project source.
*/
export interface OntologyProjectSourceResponse {
    /**
    * Whether OMS completed the request successfully.
    */
    'success'?: boolean;
    'data'?: model.OntologyProjectSource;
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

export namespace OntologyProjectSourceResponse {







    export function getJsonObj(obj: OntologyProjectSourceResponse): object {
        const jsonObj = {...obj, ...{
            

                'data': obj.data ?
                
                
                model.OntologyProjectSource.getJsonObj(obj.data) : undefined,




        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectSourceResponse): object {
        const jsonObj = {...obj, ...{
            

                    'data': obj.data ?
                
                
                model.OntologyProjectSource.getDeserializedJsonObj(obj.data) : undefined,




         }};

        
        
        return jsonObj;
    }
}
