// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Configuration for a new notification rule. Caller identity supplies ownership and audit fields.
*/
export interface CreateNotificationRuleDetails {
    /**
    * Workspace scope. Omitted or null for data-lake-wide scope. Immutable after creation.
    */
    'workspaceKey'?: string;
    /**
    * Nonblank display name, at most 255 UTF-8 bytes.
    */
    'displayName': string;
    /**
    * Optional description, at most 1000 UTF-8 bytes. An empty string clears it on update.
    */
    'description'?: string;
    /**
    * Notification category.
    */
    'notificationType': model.NotificationRuleNotificationType;
    /**
    * Notification audience. ADMIN requires administrative authorization.
    */
    'audienceType': model.AudienceType;
    'ruleDefinition': model.NotificationRuleDefinition;
    /**
    * References to configured destinations accessible to the caller under USER, WORKSPACE, or AIDP scope. Empty removes all destinations. Replaced in full on update. A referenced destination cannot be deleted, even when the rule is disabled.
    */
    'destinationKeys': Array<string>;
    /**
    * Whether the rule participates in notification matching. Defaults to true on creation.
    */
    'isEnabled'?: boolean;

}

export namespace CreateNotificationRuleDetails {









    export function getJsonObj(obj: CreateNotificationRuleDetails): object {
        const jsonObj = {...obj, ...{
            





                'ruleDefinition': obj.ruleDefinition ?
                
                
                model.NotificationRuleDefinition.getJsonObj(obj.ruleDefinition) : undefined,


        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: CreateNotificationRuleDetails): object {
        const jsonObj = {...obj, ...{
            





                    'ruleDefinition': obj.ruleDefinition ?
                
                
                model.NotificationRuleDefinition.getDeserializedJsonObj(obj.ruleDefinition) : undefined,


         }};

        
        
        return jsonObj;
    }
}
