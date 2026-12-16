// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* A reusable Email, Slack, or In App notification destination. Scope, channel, owner and owning
* workspace cannot be changed. isEnabled controls ordinary delivery.
* IN_APP supports only USER scope and delivers to its owner.
* 
*/
export interface NotificationDestination {
    /**
    * Immutable destination key.
    */
    'key': string;
    /**
    * User-visible name; duplicate names are allowed. Maximum 255 UTF-8 bytes.
    */
    'displayName': string;
    /**
    * Optional description, limited to 1000 UTF-8 bytes.
    */
    'description'?: string;
    /**
    * Immutable delivery channel.
    */
    'channelType': model.NotificationDestinationChannelType;
    /**
    * Immutable visibility scope.
    */
    'visibilityScope': model.NotificationDestinationVisibilityScope;
    /**
    * Required owning workspace for WORKSPACE scope; must be absent for USER and AIDP.
    */
    'workspaceKey'?: string;
    /**
    * Identifier of the authenticated creator who owns the destination, derived by API Handler.
* For IN_APP, this is also the recipient; callers cannot select another user.
* 
    */
    'ownerUserId': string;
    'destinationConfig': model.NotificationDestinationConfig;
    /**
    * Whether ordinary delivery may use this destination.
    */
    'isEnabled': boolean;
    /**
    * Identifier of the user who created the destination.
    */
    'createdBy': string;
    /**
    * Identifier of the user who last updated the destination.
    */
    'updatedBy'?: string;
    /**
    * Destination version. Use the ETag response header for conditional requests. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'version': number;
    /**
    * Creation time in RFC 3339 format.
    */
    'timeCreated': Date;
    /**
    * Last update time in RFC 3339 format.
    */
    'timeUpdated'?: Date;

}

export namespace NotificationDestination {















    export function getJsonObj(obj: NotificationDestination): object {
        const jsonObj = {...obj, ...{
            







                'destinationConfig': obj.destinationConfig ?
                
                
                model.NotificationDestinationConfig.getJsonObj(obj.destinationConfig) : undefined,






        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationDestination): object {
        const jsonObj = {...obj, ...{
            







                    'destinationConfig': obj.destinationConfig ?
                
                
                model.NotificationDestinationConfig.getDeserializedJsonObj(obj.destinationConfig) : undefined,






         }};

        
        
        return jsonObj;
    }
}
