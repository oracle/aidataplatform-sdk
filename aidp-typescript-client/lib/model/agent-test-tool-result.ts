// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Response containing the external A2A Agent Card when toolType is AGENT.
*/
export interface AgentTestToolResult extends model.TestToolResult {
    /**
    * The Agent Card JSON object returned by the target agent, preserving its fields and extensions.
    */
    'result': any;

   "toolType": string;
}

export namespace AgentTestToolResult {


    export function getJsonObj(obj: AgentTestToolResult, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.TestToolResult.getJsonObj(obj) as AgentTestToolResult, ...{
            

        }};

        
        
        return jsonObj;
    }
    export const toolType = 'AGENT';
    export function getDeserializedJsonObj(obj: AgentTestToolResult, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.TestToolResult.getDeserializedJsonObj(obj) as AgentTestToolResult, ...{
            

         }};

        
        
        return jsonObj;
    }
}
