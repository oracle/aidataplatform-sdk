// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Sources configured for an ontology project.
*/
export interface OntologyProjectSources {
    /**
    * Configured project sources.
    */
    'sources': Array<model.OntologyProjectSource>;

}

export namespace OntologyProjectSources {


    export function getJsonObj(obj: OntologyProjectSources): object {
        const jsonObj = {...obj, ...{
            
                'sources': obj.sources ?
                
                obj.sources.map((item)=>{return model.OntologyProjectSource.getJsonObj(item)})
                
                 : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectSources): object {
        const jsonObj = {...obj, ...{
            
                    'sources': obj.sources ?
                
                obj.sources.map((item)=>{return model.OntologyProjectSource.getDeserializedJsonObj(item)})
                
                 : undefined,
         }};

        
        
        return jsonObj;
    }
}
