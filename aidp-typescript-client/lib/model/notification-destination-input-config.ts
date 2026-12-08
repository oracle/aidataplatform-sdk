// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Configuration for creating a destination. For EMAIL, supply only emailAddresses.
* For SLACK, supply only webhookCredentialKey. For IN_APP, supply an empty object {};
* emailAddresses and webhookCredentialKey must be absent. The object is required for every channel.
* 
*/
export interface NotificationDestinationInputConfig {
    /**
    * Email recipient addresses. Supply at least one syntactically valid address.
* Leading and trailing whitespace is removed, along with exact duplicates.
* Supplying this field on update replaces the complete recipient list.
* 
    */
    'emailAddresses'?: Array<string>;
    /**
    * Key of an existing DEFAULT SecretToken credential containing a webhookUrl secret.
* Supply a credential key, not the webhook URL. Creating a Slack destination requires
* USE permission on the supplied credential, including when the destination is disabled.
* Replacing the reference requires USE on the replacement credential. Re-enabling a
* disabled Slack destination requires USE on the effective credential, including the
* stored credential when this key is omitted. Renaming or disabling a destination
* without replacing its credential does not require credential USE.
* The credential contents are resolved at delivery time. Destination operations do not create,
* modify, or delete the credential. This key is not returned in destination responses.
* 
    */
    'webhookCredentialKey'?: string;

}

export namespace NotificationDestinationInputConfig {



    export function getJsonObj(obj: NotificationDestinationInputConfig): object {
        const jsonObj = {...obj, ...{
            


        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationDestinationInputConfig): object {
        const jsonObj = {...obj, ...{
            


         }};

        
        
        return jsonObj;
    }
}
