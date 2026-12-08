// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* A page of destinations visible to the caller.
*/
export interface NotificationDestinationCollection {
    /**
    * Destination summaries in the current page.
    */
    'items': Array<model.NotificationDestinationSummary>;

}

export namespace NotificationDestinationCollection {


    export function getJsonObj(obj: NotificationDestinationCollection): object {
        const jsonObj = {...obj, ...{
            
                'items': obj.items ?
                
                obj.items.map((item)=>{return model.NotificationDestinationSummary.getJsonObj(item)})
                
                 : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationDestinationCollection): object {
        const jsonObj = {...obj, ...{
            
                    'items': obj.items ?
                
                obj.items.map((item)=>{return model.NotificationDestinationSummary.getDeserializedJsonObj(item)})
                
                 : undefined,
         }};

        
        
        return jsonObj;
    }
}
