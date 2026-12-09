// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Stored engine deployment for a publication, independent of the current engine publishing flag. Omitted from PublishedOntology when no successfully deployed runtime alias is available.
*/
export interface OntologyEngineDeployment {
    /**
    * Runtime alias engine ID returned by the successful engine deployment.
    */
    'aliasEngineId': string;

}

export namespace OntologyEngineDeployment {


    export function getJsonObj(obj: OntologyEngineDeployment): object {
        const jsonObj = {...obj, ...{
            

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyEngineDeployment): object {
        const jsonObj = {...obj, ...{
            

         }};

        
        
        return jsonObj;
    }
}
