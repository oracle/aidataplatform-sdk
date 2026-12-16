// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* One configured business glossary entry.
*/
export interface OntologyProjectBusinessGlossaryEntry {
    /**
    * Type of business glossary entry.
    */
    'kind': model.OntologyProjectBusinessGlossaryKind;
    /**
    * Kind-specific configuration. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// entries. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.
    */
    'config': any;

}

export namespace OntologyProjectBusinessGlossaryEntry {



    export function getJsonObj(obj: OntologyProjectBusinessGlossaryEntry): object {
        const jsonObj = {...obj, ...{
            


        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectBusinessGlossaryEntry): object {
        const jsonObj = {...obj, ...{
            


         }};

        
        
        return jsonObj;
    }
}
