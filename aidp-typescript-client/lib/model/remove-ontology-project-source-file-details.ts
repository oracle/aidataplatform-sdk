// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* File source to remove from an ontology project.
*/
export interface RemoveOntologyProjectSourceFileDetails {
    /**
    * Uploaded file name matching the registered FILE source config.key.
    */
    'fileName': string;

}

export namespace RemoveOntologyProjectSourceFileDetails {


    export function getJsonObj(obj: RemoveOntologyProjectSourceFileDetails): object {
        const jsonObj = {...obj, ...{
            

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: RemoveOntologyProjectSourceFileDetails): object {
        const jsonObj = {...obj, ...{
            

         }};

        
        
        return jsonObj;
    }
}
