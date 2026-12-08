// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Notification rule configuration. A match requires
* the rule scope and category, at least one resource selector, and at least one action trigger.
* Selected resources must belong to the rule scope and be accessible to the caller.
* This model stores event matching and optional message customization. Producers evaluate job and system conditions and supply runtime event messages; this model does not define metric thresholds or implement evaluation or delivery scheduling.
* 
*/
export interface NotificationRuleDefinition {
    /**
    * Resources and optional child resources selected by the user.
    */
    'resourceSelectors': Array<model.NotificationRuleResourceSelector>;
    /**
    * Operations and optional statuses that trigger notification delivery.
    */
    'actionTriggers': Array<model.NotificationRuleActionTrigger>;
    'messageSettings'?: model.NotificationRuleMessageSettings;
    /**
    * Minimum runtime in minutes for selected workflow job runs; must be at least 15. Omit for event-based rules. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'runDurationThresholdMinutes'?: number;

}

export namespace NotificationRuleDefinition {





    export function getJsonObj(obj: NotificationRuleDefinition): object {
        const jsonObj = {...obj, ...{
            
                'resourceSelectors': obj.resourceSelectors ?
                
                obj.resourceSelectors.map((item)=>{return model.NotificationRuleResourceSelector.getJsonObj(item)})
                
                 : undefined,
                'actionTriggers': obj.actionTriggers ?
                
                obj.actionTriggers.map((item)=>{return model.NotificationRuleActionTrigger.getJsonObj(item)})
                
                 : undefined,
                'messageSettings': obj.messageSettings ?
                
                
                model.NotificationRuleMessageSettings.getJsonObj(obj.messageSettings) : undefined,

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationRuleDefinition): object {
        const jsonObj = {...obj, ...{
            
                    'resourceSelectors': obj.resourceSelectors ?
                
                obj.resourceSelectors.map((item)=>{return model.NotificationRuleResourceSelector.getDeserializedJsonObj(item)})
                
                 : undefined,
                    'actionTriggers': obj.actionTriggers ?
                
                obj.actionTriggers.map((item)=>{return model.NotificationRuleActionTrigger.getDeserializedJsonObj(item)})
                
                 : undefined,
                    'messageSettings': obj.messageSettings ?
                
                
                model.NotificationRuleMessageSettings.getDeserializedJsonObj(obj.messageSettings) : undefined,

         }};

        
        
        return jsonObj;
    }
}
