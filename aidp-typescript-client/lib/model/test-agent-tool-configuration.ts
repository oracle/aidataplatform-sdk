// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Configuration for testing retrieval of an external A2A Agent Card.
*/
export interface TestAgentToolConfiguration {
    /**
    * URL of the target agent's A2A Agent Card.
    */
    'agentCardUrl': string;
    'auth'?: model.OciResourcePrincipalAuth| model.BearerTokenAuth| model.NoAuth| model.OAuth;

}

export namespace TestAgentToolConfiguration {



    export function getJsonObj(obj: TestAgentToolConfiguration): object {
        const jsonObj = {...obj, ...{
            

                'auth': obj.auth ?
                
                
                model.Auth.getJsonObj(obj.auth) : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: TestAgentToolConfiguration): object {
        const jsonObj = {...obj, ...{
            

                    'auth': obj.auth ?
                
                
                model.Auth.getDeserializedJsonObj(obj.auth) : undefined,
         }};

        
        
        return jsonObj;
    }
}
