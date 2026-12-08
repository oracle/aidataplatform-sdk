// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Partial update. Omitted or null optional fields are unchanged. An empty description
* clears it. Supply a nonempty recipient list to replace all Email recipients, or a
* nonempty webhookCredentialKey to replace the Slack credential reference. For IN_APP, destinationConfig may be
* omitted or empty; recipient, scope, and channel cannot be changed.
* 
*/
export interface UpdateNotificationDestinationDetails {
    /**
    * User-visible name; duplicate names are allowed. Maximum 255 UTF-8 bytes.
    */
    'displayName'?: string;
    /**
    * Optional description, limited to 1000 UTF-8 bytes.
    */
    'description'?: string;
    'destinationConfig'?: model.UpdateNotificationDestinationConfig;
    /**
    * Whether ordinary delivery may use this destination.
    */
    'isEnabled'?: boolean;

}

export namespace UpdateNotificationDestinationDetails {





    export function getJsonObj(obj: UpdateNotificationDestinationDetails): object {
        const jsonObj = {...obj, ...{
            


                'destinationConfig': obj.destinationConfig ?
                
                
                model.UpdateNotificationDestinationConfig.getJsonObj(obj.destinationConfig) : undefined,

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: UpdateNotificationDestinationDetails): object {
        const jsonObj = {...obj, ...{
            


                    'destinationConfig': obj.destinationConfig ?
                
                
                model.UpdateNotificationDestinationConfig.getDeserializedJsonObj(obj.destinationConfig) : undefined,

         }};

        
        
        return jsonObj;
    }
}
