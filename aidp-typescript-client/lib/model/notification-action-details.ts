// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* The request payload to perform an action on notifications.
*/
export interface NotificationActionDetails {
    /**
    * The list of notification IDs to perform the action on.
    */
    'ids': Array<string>;
    /**
    * The action to be performed (e.g., sent, read).
    */
    'action': NotificationActionDetails.Action;

}

export namespace NotificationActionDetails {


    export enum Action {
    
    Sent = "SENT",
    Read = "READ"

}


    export function getJsonObj(obj: NotificationActionDetails): object {
        const jsonObj = {...obj, ...{
            


        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationActionDetails): object {
        const jsonObj = {...obj, ...{
            


         }};

        
        
        return jsonObj;
    }
}
