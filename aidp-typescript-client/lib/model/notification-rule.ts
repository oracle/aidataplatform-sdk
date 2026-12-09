// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* A notification rule in a data lake. Ownership and audit identities are assigned by the server.
*/
export interface NotificationRule {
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
    * Optional description, at most 1000 UTF-8 bytes. An empty string clears it on update.
    */
    'description'?: string;
    /**
    * Owner identity derived from the authenticated caller at creation.
    */
    'ownerUserId': string;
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
    * Server-managed persistence state. Disabled rules remain ACTIVE.
    */
    'lifecycleState': NotificationRule.LifecycleState;
    /**
    * Optimistic-locking version. Required in update requests; stale values return 412. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'version': number;
    /**
    * Creating user identity assigned by the server.
    */
    'createdBy'?: string;
    /**
    * Last updating user identity assigned by the server.
    */
    'updatedBy'?: string;
    /**
    * Creation timestamp in RFC 3339 format.
    */
    'timeCreated': Date;
    /**
    * Last modification timestamp in RFC 3339 format.
    */
    'timeUpdated': Date;

}

export namespace NotificationRule {












    export enum LifecycleState {
    
    Active = "ACTIVE",
    /**
    * This value is used if a service returns a value for this enum that is not recognized by this
    * version of the SDK.
    */
    UnknownValue = "UNKNOWN_VALUE"
}







    export function getJsonObj(obj: NotificationRule): object {
        const jsonObj = {...obj, ...{
            








                'ruleDefinition': obj.ruleDefinition ?
                
                
                model.NotificationRuleDefinition.getJsonObj(obj.ruleDefinition) : undefined,








        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationRule): object {
        const jsonObj = {...obj, ...{
            








                    'ruleDefinition': obj.ruleDefinition ?
                
                
                model.NotificationRuleDefinition.getDeserializedJsonObj(obj.ruleDefinition) : undefined,








         }};

        
        
        return jsonObj;
    }
}
