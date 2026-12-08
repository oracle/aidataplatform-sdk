// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* A page of structured glossary terms and its source revision.
*/
export interface OntologyEntityCollection {
    /**
    * Opaque continuation token. Absent on the final page. Never infer completion from item count.
    */
    'nextPage'?: string;
    /**
    * Glossary authoring context. Contains prefixes (prefix-to-namespace map) and schemes (array of iri, label, namespaces and languages). Empty or multiple namespace/language candidates require explicit authoring choices; namespace is never derived by stripping the scheme identifier.
    */
    'context'?: any;
    'revision': string;
    'items': Array<model.OntologyEntity>;

}

export namespace OntologyEntityCollection {





    export function getJsonObj(obj: OntologyEntityCollection): object {
        const jsonObj = {...obj, ...{
            



                'items': obj.items ?
                
                obj.items.map((item)=>{return model.OntologyEntity.getJsonObj(item)})
                
                 : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyEntityCollection): object {
        const jsonObj = {...obj, ...{
            



                    'items': obj.items ?
                
                obj.items.map((item)=>{return model.OntologyEntity.getDeserializedJsonObj(item)})
                
                 : undefined,
         }};

        
        
        return jsonObj;
    }
}
