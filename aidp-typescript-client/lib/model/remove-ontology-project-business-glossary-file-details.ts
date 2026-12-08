// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Business glossary file entry to remove from an ontology project.
*/
export interface RemoveOntologyProjectBusinessGlossaryFileDetails {
    /**
    * Uploaded file name matching the registered FILE entry config.key.
    */
    'fileName': string;

}

export namespace RemoveOntologyProjectBusinessGlossaryFileDetails {


    export function getJsonObj(obj: RemoveOntologyProjectBusinessGlossaryFileDetails): object {
        const jsonObj = {...obj, ...{
            

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: RemoveOntologyProjectBusinessGlossaryFileDetails): object {
        const jsonObj = {...obj, ...{
            

         }};

        
        
        return jsonObj;
    }
}
