// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Metadata related to the notification.
*/
export interface MetadataDetails {
    /**
    * Type of audience for the notification.
    */
    'audienceType'?: model.AudienceType;
    /**
    * Depicts if the local toast should close (transient) on its own in some time.
    */
    'stickinessType'?: model.StickinessType;
    /**
    * Type of operation that triggered the notification.
    */
    'operationType'?: string;
    /**
    * Type of audience for the notification.
    */
    'operationStatus'?: model.OperationStatus;

}

export namespace MetadataDetails {





    export function getJsonObj(obj: MetadataDetails): object {
        const jsonObj = {...obj, ...{
            




        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: MetadataDetails): object {
        const jsonObj = {...obj, ...{
            




         }};

        
        
        return jsonObj;
    }
}
