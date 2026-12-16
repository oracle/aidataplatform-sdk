// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* OAuth authorization-code provider configuration. With issuer, authorization and token endpoints are discovered; otherwise both are required on create. Redirect URLs and client ID are required on create. Omitted or null configuration fields preserve stored values on update.
*/
export interface OAuthAuthorizationCodeFlowConfigDetails extends model.OAuthFlowConfigDetails {
    /**
    * Absolute HTTPS authorization endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes. Required on create only when issuer is omitted; if supplied with issuer, it must match discovery metadata.
    */
    'authorizationUrl'?: string;
    /**
    * Optional absolute HTTPS refresh endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes.
    */
    'refreshUrl'?: string;
    /**
    * Absolute redirect URLs for the authorization-code flow. HTTPS is required except HTTP is allowed for localhost, 127.0.0.1, or IPv6 loopback callbacks. Userinfo and fragments are not allowed. At least one is required on create; omission on update preserves the stored list.
    */
    'redirectUrls'?: Array<string>;
    /**
    * Whether authorization-code requests require S256 PKCE. Must be true when clientSecret is absent or blank in the effective configuration. Defaults to false when omitted on create with a nonblank clientSecret; omission on update preserves the stored value.
    */
    'isPkceRequired'?: boolean;

   "grantType": string;
}

export namespace OAuthAuthorizationCodeFlowConfigDetails {





    export function getJsonObj(obj: OAuthAuthorizationCodeFlowConfigDetails, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.OAuthFlowConfigDetails.getJsonObj(obj) as OAuthAuthorizationCodeFlowConfigDetails, ...{
            




        }};

        
        
        return jsonObj;
    }
    export const grantType = 'AUTHORIZATION_CODE';
    export function getDeserializedJsonObj(obj: OAuthAuthorizationCodeFlowConfigDetails, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.OAuthFlowConfigDetails.getDeserializedJsonObj(obj) as OAuthAuthorizationCodeFlowConfigDetails, ...{
            




         }};

        
        
        return jsonObj;
    }
}
