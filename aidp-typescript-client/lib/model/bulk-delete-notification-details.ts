// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* The request payload to perform an action on notifications.
*/
export interface BulkDeleteNotificationDetails {
    /**
    * The list of notification IDs to perform the action on.
    */
    'keys': Array<string>;

}

export namespace BulkDeleteNotificationDetails {


    export function getJsonObj(obj: BulkDeleteNotificationDetails): object {
        const jsonObj = {...obj, ...{
            

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: BulkDeleteNotificationDetails): object {
        const jsonObj = {...obj, ...{
            

         }};

        
        
        return jsonObj;
    }
}
