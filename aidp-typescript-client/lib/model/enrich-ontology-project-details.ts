// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Optional controls for project enrichment.
*/
export interface EnrichOntologyProjectDetails {
    /**
    * Re-enrich already enriched tables when true.
    */
    'forceReEnrich'?: boolean;

}

export namespace EnrichOntologyProjectDetails {


    export function getJsonObj(obj: EnrichOntologyProjectDetails): object {
        const jsonObj = {...obj, ...{
            

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: EnrichOntologyProjectDetails): object {
        const jsonObj = {...obj, ...{
            

         }};

        
        
        return jsonObj;
    }
}
