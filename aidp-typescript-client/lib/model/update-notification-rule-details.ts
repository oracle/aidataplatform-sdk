// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Partial update. Omitted or null mutable fields are unchanged; ruleDefinition and
* destinationKeys replace the complete stored values when supplied. Workspace and ownership are immutable.
* 
*/
export interface UpdateNotificationRuleDetails {
    /**
    * Nonblank display name, at most 255 UTF-8 bytes.
    */
    'displayName'?: string;
    /**
    * Optional description, at most 1000 UTF-8 bytes. An empty string clears it on update.
    */
    'description'?: string;
    /**
    * Notification category.
    */
    'notificationType'?: model.NotificationRuleNotificationType;
    /**
    * Notification audience. ADMIN requires administrative authorization.
    */
    'audienceType'?: model.AudienceType;
    'ruleDefinition'?: model.NotificationRuleDefinition;
    /**
    * References to configured destinations accessible to the caller under USER, WORKSPACE, or AIDP scope. Empty removes all destinations. Replaced in full on update. A referenced destination cannot be deleted, even when the rule is disabled.
    */
    'destinationKeys'?: Array<string>;
    /**
    * Whether the rule participates in notification matching. Defaults to true on creation.
    */
    'isEnabled'?: boolean;
    /**
    * Optimistic-locking version. Required in update requests; stale values return 412. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'version': number;

}

export namespace UpdateNotificationRuleDetails {









    export function getJsonObj(obj: UpdateNotificationRuleDetails): object {
        const jsonObj = {...obj, ...{
            




                'ruleDefinition': obj.ruleDefinition ?
                
                
                model.NotificationRuleDefinition.getJsonObj(obj.ruleDefinition) : undefined,



        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: UpdateNotificationRuleDetails): object {
        const jsonObj = {...obj, ...{
            




                    'ruleDefinition': obj.ruleDefinition ?
                
                
                model.NotificationRuleDefinition.getDeserializedJsonObj(obj.ruleDefinition) : undefined,



         }};

        
        
        return jsonObj;
    }
}
