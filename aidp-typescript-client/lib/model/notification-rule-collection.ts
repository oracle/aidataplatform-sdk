// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* A page of authorized notification rules matching the requested filters.
*/
export interface NotificationRuleCollection {
    /**
    * Notification rule summaries.
    */
    'items': Array<model.NotificationRuleSummary>;

}

export namespace NotificationRuleCollection {


    export function getJsonObj(obj: NotificationRuleCollection): object {
        const jsonObj = {...obj, ...{
            
                'items': obj.items ?
                
                obj.items.map((item)=>{return model.NotificationRuleSummary.getJsonObj(item)})
                
                 : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationRuleCollection): object {
        const jsonObj = {...obj, ...{
            
                    'items': obj.items ?
                
                obj.items.map((item)=>{return model.NotificationRuleSummary.getDeserializedJsonObj(item)})
                
                 : undefined,
         }};

        
        
        return jsonObj;
    }
}
