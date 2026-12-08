// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Details for a new destination. Channel, visibility scope, and owning workspace cannot
* change after creation. USER is the default scope. IN_APP requires USER scope, an absent
* workspaceKey, and an empty destinationConfig object. Its recipient is the authenticated
* creator; no recipient override is accepted.
* 
*/
export interface CreateNotificationDestinationDetails {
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
    * Visibility scope; defaults to USER.
    */
    'visibilityScope'?: model.NotificationDestinationVisibilityScope;
    /**
    * Required owning workspace for WORKSPACE scope; must be absent for USER and AIDP.
    */
    'workspaceKey'?: string;
    'destinationConfig': model.NotificationDestinationInputConfig;
    /**
    * Whether ordinary delivery may use the destination; defaults to true.
    */
    'isEnabled'?: boolean;

}

export namespace CreateNotificationDestinationDetails {








    export function getJsonObj(obj: CreateNotificationDestinationDetails): object {
        const jsonObj = {...obj, ...{
            





                'destinationConfig': obj.destinationConfig ?
                
                
                model.NotificationDestinationInputConfig.getJsonObj(obj.destinationConfig) : undefined,

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: CreateNotificationDestinationDetails): object {
        const jsonObj = {...obj, ...{
            





                    'destinationConfig': obj.destinationConfig ?
                
                
                model.NotificationDestinationInputConfig.getDeserializedJsonObj(obj.destinationConfig) : undefined,

         }};

        
        
        return jsonObj;
    }
}
