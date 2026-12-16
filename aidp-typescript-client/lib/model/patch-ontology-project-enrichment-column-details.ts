// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Partial column enrichment update. All fields are optional. Empty objects are accepted; unknown fields and null values are ignored before forwarding to DFL.
* 
*/
export interface PatchOntologyProjectEnrichmentColumnDetails {
    /**
    * Column description.
    */
    'description'?: string;
    /**
    * Column tags.
    */
    'tags'?: Array<string>;
    /**
    * Column category.
    */
    'category'?: string;

}

export namespace PatchOntologyProjectEnrichmentColumnDetails {




    export function getJsonObj(obj: PatchOntologyProjectEnrichmentColumnDetails): object {
        const jsonObj = {...obj, ...{
            



        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: PatchOntologyProjectEnrichmentColumnDetails): object {
        const jsonObj = {...obj, ...{
            



         }};

        
        
        return jsonObj;
    }
}
