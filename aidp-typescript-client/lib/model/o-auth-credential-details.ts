// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* OAuth credential configuration. Only the AUTHORIZATION_CODE grant is currently supported. Creation is restricted to the DEFAULT namespace; an omitted namespace defaults to DEFAULT. Omitted provider fields preserve their stored values on update.
*/
export interface OAuthCredentialDetails extends model.CredentialDetails {
    'flowConfigDetails': model.OAuthClientCredentialsFlowConfigDetails| model.OAuthAuthorizationCodeFlowConfigDetails| model.OAuthDeviceCodeFlowConfigDetails;

   "credentialType": string;
}

export namespace OAuthCredentialDetails {


    export function getJsonObj(obj: OAuthCredentialDetails, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.CredentialDetails.getJsonObj(obj) as OAuthCredentialDetails, ...{
            
                'flowConfigDetails': obj.flowConfigDetails ?
                
                
                model.OAuthFlowConfigDetails.getJsonObj(obj.flowConfigDetails) : undefined,
        }};

        
        
        return jsonObj;
    }
    export const credentialType = 'OAUTH';
    export function getDeserializedJsonObj(obj: OAuthCredentialDetails, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.CredentialDetails.getDeserializedJsonObj(obj) as OAuthCredentialDetails, ...{
            
                    'flowConfigDetails': obj.flowConfigDetails ?
                
                
                model.OAuthFlowConfigDetails.getDeserializedJsonObj(obj.flowConfigDetails) : undefined,
         }};

        
        
        return jsonObj;
    }
}
