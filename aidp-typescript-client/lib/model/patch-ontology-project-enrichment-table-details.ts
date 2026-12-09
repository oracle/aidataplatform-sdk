// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Partial table enrichment update. All fields are optional. Empty objects are accepted; unknown fields and null values are ignored before forwarding to DFL.
* 
*/
export interface PatchOntologyProjectEnrichmentTableDetails {
    /**
    * Table description.
    */
    'description'?: string;
    /**
    * Short table description.
    */
    'compactDescription'?: string;
    /**
    * Business context for the table.
    */
    'businessContext'?: string;
    /**
    * Table use cases.
    */
    'useCases'?: Array<string>;
    /**
    * Table tags.
    */
    'tags'?: Array<string>;
    /**
    * Table category.
    */
    'category'?: string;
    /**
    * Structured table relationships owned by DFL. Each object allows at most 20 top-level keys, nesting depth 8, and 200 total object entries and array elements, counting the root object as depth 1.
* 
    */
    'relationships'?: Array<any>;

}

export namespace PatchOntologyProjectEnrichmentTableDetails {








    export function getJsonObj(obj: PatchOntologyProjectEnrichmentTableDetails): object {
        const jsonObj = {...obj, ...{
            

                'compact_description': obj.compactDescription,

                'business_context': obj.businessContext,

                'use_cases': obj.useCases,




        }};

        delete (jsonObj as Partial<PatchOntologyProjectEnrichmentTableDetails>).compactDescription;delete (jsonObj as Partial<PatchOntologyProjectEnrichmentTableDetails>).businessContext;delete (jsonObj as Partial<PatchOntologyProjectEnrichmentTableDetails>).useCases;
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: PatchOntologyProjectEnrichmentTableDetails): object {
        const jsonObj = {...obj, ...{
            

                'compactDescription': (obj as any)["compact_description"],

                'businessContext': (obj as any)["business_context"],

                'useCases': (obj as any)["use_cases"],




         }};

        delete (jsonObj as any)["compact_description"];delete (jsonObj as any)["business_context"];delete (jsonObj as any)["use_cases"];
        
        return jsonObj;
    }
}
