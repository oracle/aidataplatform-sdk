// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Reserved OAuth client-credentials configuration. This grant is not yet supported. Create and update requests using it are rejected with NotAllowed before discovery, encryption, or persistence.
*/
export interface OAuthClientCredentialsFlowConfigDetails extends model.OAuthFlowConfigDetails {

   "grantType": string;
}

export namespace OAuthClientCredentialsFlowConfigDetails {

    export function getJsonObj(obj: OAuthClientCredentialsFlowConfigDetails, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.OAuthFlowConfigDetails.getJsonObj(obj) as OAuthClientCredentialsFlowConfigDetails, ...{
            
        }};

        
        
        return jsonObj;
    }
    export const grantType = 'CLIENT_CREDENTIALS';
    export function getDeserializedJsonObj(obj: OAuthClientCredentialsFlowConfigDetails, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.OAuthFlowConfigDetails.getDeserializedJsonObj(obj) as OAuthClientCredentialsFlowConfigDetails, ...{
            
         }};

        
        
        return jsonObj;
    }
}
