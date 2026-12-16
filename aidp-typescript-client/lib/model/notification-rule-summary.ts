// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Rule configuration for a list row. Get the complete rule before editing to obtain its version.
*/
export interface NotificationRuleSummary {
    /**
    * Server-generated notification rule key.
    */
    'key': string;
    /**
    * OCID of the data lake containing the rule.
    */
    'dataLakeId': string;
    /**
    * Workspace scope. Omitted or null for data-lake-wide scope. Immutable after creation.
    */
    'workspaceKey'?: string;
    /**
    * Nonblank display name, at most 255 UTF-8 bytes.
    */
    'displayName': string;
    /**
    * Owner identity derived from the authenticated caller at creation.
    */
    'ownerUserId'?: string;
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
    'isEnabled': boolean;
    /**
    * Server-managed persistence state.
    */
    'lifecycleState': string;
    /**
    * Creation timestamp in RFC 3339 format.
    */
    'timeCreated': Date;
    /**
    * Last modification timestamp in RFC 3339 format.
    */
    'timeUpdated': Date;

}

export namespace NotificationRuleSummary {














    export function getJsonObj(obj: NotificationRuleSummary): object {
        const jsonObj = {...obj, ...{
            







                'ruleDefinition': obj.ruleDefinition ?
                
                
                model.NotificationRuleDefinition.getJsonObj(obj.ruleDefinition) : undefined,





        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationRuleSummary): object {
        const jsonObj = {...obj, ...{
            







                    'ruleDefinition': obj.ruleDefinition ?
                
                
                model.NotificationRuleDefinition.getDeserializedJsonObj(obj.ruleDefinition) : undefined,





         }};

        
        
        return jsonObj;
    }
}
