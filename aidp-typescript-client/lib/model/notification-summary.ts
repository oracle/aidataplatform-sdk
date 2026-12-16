// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Details of the notification to be sent to a user.
*/
export interface NotificationSummary {
    /**
    * Deduplicated routing channels for this event, not delivery-success status. An empty
* list records a suppressed event. Channels reflect the saved rule evaluation decision.
    */
    'notificationDestinations'?: Array<NotificationSummary.NotificationDestinations>;
    /**
    * The id of the notification.
    */
    'id'?: string;
    'resourceDetails'?: model.ResourceDetails;
    'notification'?: model.NotificationDetails;
    /**
    * The current state of the Data Lake Workspace.
    */
    'lifecycleState'?: NotificationSummary.LifecycleState;
    /**
    * Timestamp when the notification was created.
    */
    'timeCreated'?: Date;
    /**
    * Timestamp when the notification was read, it is only set after the Global Notifications tab is opened or mark-all-notifications-read is set as true.
    */
    'timeRead'?: Date;

}

export namespace NotificationSummary {

    export enum NotificationDestinations {
    
    InApp = "IN_APP",
    Email = "EMAIL",
    Slack = "SLACK"

}





    export enum LifecycleState {
    
    Active = "ACTIVE"

}




    export function getJsonObj(obj: NotificationSummary): object {
        const jsonObj = {...obj, ...{
            


                'resourceDetails': obj.resourceDetails ?
                
                
                model.ResourceDetails.getJsonObj(obj.resourceDetails) : undefined,
                'notification': obj.notification ?
                
                
                model.NotificationDetails.getJsonObj(obj.notification) : undefined,



        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationSummary): object {
        const jsonObj = {...obj, ...{
            


                    'resourceDetails': obj.resourceDetails ?
                
                
                model.ResourceDetails.getDeserializedJsonObj(obj.resourceDetails) : undefined,
                    'notification': obj.notification ?
                
                
                model.NotificationDetails.getDeserializedJsonObj(obj.notification) : undefined,



         }};

        
        
        return jsonObj;
    }
}
