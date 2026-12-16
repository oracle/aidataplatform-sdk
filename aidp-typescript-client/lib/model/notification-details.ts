// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Details of the notification content and metadata.
*/
export interface NotificationDetails {
    /**
    * The notification content.
    */
    'message'?: string;
    'metadata'?: model.MetadataDetails;

}

export namespace NotificationDetails {



    export function getJsonObj(obj: NotificationDetails): object {
        const jsonObj = {...obj, ...{
            

                'metadata': obj.metadata ?
                
                
                model.MetadataDetails.getJsonObj(obj.metadata) : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationDetails): object {
        const jsonObj = {...obj, ...{
            

                    'metadata': obj.metadata ?
                
                
                model.MetadataDetails.getDeserializedJsonObj(obj.metadata) : undefined,
         }};

        
        
        return jsonObj;
    }
}
