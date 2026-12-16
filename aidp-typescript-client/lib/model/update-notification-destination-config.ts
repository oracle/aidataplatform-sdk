// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Channel-specific configuration changes. For EMAIL, supply emailAddresses to replace all
* recipients. For SLACK, supply webhookCredentialKey to replace the credential reference; omission preserves it.
* Null fields are unchanged. Empty values and fields belonging to the other channel are invalid.
* For IN_APP, supply an empty object {} or omit destinationConfig; emailAddresses and
* webhookCredentialKey must be absent. The recipient cannot be changed.
* 
*/
export interface UpdateNotificationDestinationConfig {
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

export namespace UpdateNotificationDestinationConfig {



    export function getJsonObj(obj: UpdateNotificationDestinationConfig): object {
        const jsonObj = {...obj, ...{
            


        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: UpdateNotificationDestinationConfig): object {
        const jsonObj = {...obj, ...{
            


         }};

        
        
        return jsonObj;
    }
}
