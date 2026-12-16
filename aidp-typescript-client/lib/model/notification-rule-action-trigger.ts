// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* An operation and optional statuses that trigger a rule. Triggers are combined with OR.
*/
export interface NotificationRuleActionTrigger {
    /**
    * Operation identifier emitted by the notification producer, including SYSTEM for system-generated events. Validated for the selected resource types.
    */
    'operationType': string;
    /**
    * Matching operation statuses from event metadata, including ERROR or WARNING for SYSTEM events. Omit to match all statuses for the operation.
    */
    'operationStatuses'?: Array<string>;

}

export namespace NotificationRuleActionTrigger {



    export function getJsonObj(obj: NotificationRuleActionTrigger): object {
        const jsonObj = {...obj, ...{
            


        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationRuleActionTrigger): object {
        const jsonObj = {...obj, ...{
            


         }};

        
        
        return jsonObj;
    }
}
