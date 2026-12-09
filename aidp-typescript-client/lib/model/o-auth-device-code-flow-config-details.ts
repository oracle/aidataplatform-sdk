// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Reserved OAuth device-code configuration. This grant is not yet supported. Create and update requests using it are rejected with NotAllowed before discovery, encryption, or persistence.
*/
export interface OAuthDeviceCodeFlowConfigDetails extends model.OAuthFlowConfigDetails {
    /**
    * Device authorization endpoint. Reserved for future support.
    */
    'deviceAuthorizationUrl'?: string;
    /**
    * Optional refresh endpoint. Reserved for future support.
    */
    'refreshUrl'?: string;

   "grantType": string;
}

export namespace OAuthDeviceCodeFlowConfigDetails {



    export function getJsonObj(obj: OAuthDeviceCodeFlowConfigDetails, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.OAuthFlowConfigDetails.getJsonObj(obj) as OAuthDeviceCodeFlowConfigDetails, ...{
            


        }};

        
        
        return jsonObj;
    }
    export const grantType = 'DEVICE_CODE';
    export function getDeserializedJsonObj(obj: OAuthDeviceCodeFlowConfigDetails, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.OAuthFlowConfigDetails.getDeserializedJsonObj(obj) as OAuthDeviceCodeFlowConfigDetails, ...{
            


         }};

        
        
        return jsonObj;
    }
}
