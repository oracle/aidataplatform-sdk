// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Fetch an external A2A Agent Card using the configured URL and authentication, without invoking the agent.
*/
export interface TestAgentToolDetails extends model.TestToolDetails {
    /**
    * Agent test operation to execute.
    */
    'operation': TestAgentToolDetails.Operation;
    'config': model.TestAgentToolConfiguration;

   "toolType": string;
}

export namespace TestAgentToolDetails {

    export enum Operation {
    
    GetAgentCard = "GET_AGENT_CARD"

}



    export function getJsonObj(obj: TestAgentToolDetails, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.TestToolDetails.getJsonObj(obj) as TestAgentToolDetails, ...{
            

                'config': obj.config ?
                
                
                model.TestAgentToolConfiguration.getJsonObj(obj.config) : undefined,
        }};

        
        
        return jsonObj;
    }
    export const toolType = 'AGENT';
    export function getDeserializedJsonObj(obj: TestAgentToolDetails, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.TestToolDetails.getDeserializedJsonObj(obj) as TestAgentToolDetails, ...{
            

                    'config': obj.config ?
                
                
                model.TestAgentToolConfiguration.getDeserializedJsonObj(obj.config) : undefined,
         }};

        
        
        return jsonObj;
    }
}
