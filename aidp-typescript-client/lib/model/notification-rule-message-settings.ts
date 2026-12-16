// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Optional message customization for the rule. Delivery rendering remains server-managed.
*/
export interface NotificationRuleMessageSettings {
    /**
    * Custom text appended to the standard Email or Slack notification message. An omitted or blank value uses only the standard message. Distinct custom messages from rules matching the same destination are included once. The combined delivery message is limited to 4000 UTF-8 bytes and marked when truncated.
    */
    'customMessage'?: string;

}

export namespace NotificationRuleMessageSettings {


    export function getJsonObj(obj: NotificationRuleMessageSettings): object {
        const jsonObj = {...obj, ...{
            

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationRuleMessageSettings): object {
        const jsonObj = {...obj, ...{
            

         }};

        
        
        return jsonObj;
    }
}
