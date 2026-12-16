// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Configuration returned for a destination. EMAIL contains emailAddresses. SLACK contains
* only isWebhookConfigured and never includes the webhook URL. IN_APP returns an empty
* object {}; emailAddresses and isWebhookConfigured are absent.
* 
*/
export interface NotificationDestinationConfig {
    /**
    * Email recipient addresses. Supply at least one syntactically valid address.
* Leading and trailing whitespace is removed, along with exact duplicates.
* Supplying this field on update replaces the complete recipient list.
* 
    */
    'emailAddresses'?: Array<string>;
    /**
    * Whether a Slack webhook has been configured; not a delivery health check.
    */
    'isWebhookConfigured'?: boolean;

}

export namespace NotificationDestinationConfig {



    export function getJsonObj(obj: NotificationDestinationConfig): object {
        const jsonObj = {...obj, ...{
            


        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationDestinationConfig): object {
        const jsonObj = {...obj, ...{
            


         }};

        
        
        return jsonObj;
    }
}
