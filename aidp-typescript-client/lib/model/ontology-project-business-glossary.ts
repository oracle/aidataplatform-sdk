// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Business glossary entries configured for an ontology project.
*/
export interface OntologyProjectBusinessGlossary {
    /**
    * Configured business glossary entries.
    */
    'businessGlossary': Array<model.OntologyProjectBusinessGlossaryEntry>;

}

export namespace OntologyProjectBusinessGlossary {


    export function getJsonObj(obj: OntologyProjectBusinessGlossary): object {
        const jsonObj = {...obj, ...{
            
                'businessGlossary': obj.businessGlossary ?
                
                obj.businessGlossary.map((item)=>{return model.OntologyProjectBusinessGlossaryEntry.getJsonObj(item)})
                
                 : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectBusinessGlossary): object {
        const jsonObj = {...obj, ...{
            
                    'businessGlossary': obj.businessGlossary ?
                
                obj.businessGlossary.map((item)=>{return model.OntologyProjectBusinessGlossaryEntry.getDeserializedJsonObj(item)})
                
                 : undefined,
         }};

        
        
        return jsonObj;
    }
}
