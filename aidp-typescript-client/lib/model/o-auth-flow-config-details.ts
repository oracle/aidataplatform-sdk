// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* OAuth provider and client configuration for one grant. Only AUTHORIZATION_CODE is currently supported. Client values are encrypted at rest and masked when sensitive reads are not authorized. User tokens and authorization-attempt material are not part of this model.
*/
export interface OAuthFlowConfigDetails {
    /**
    * Absolute HTTPS authorization server issuer without userinfo, query, or fragment and with the default HTTPS port or 443, limited to 4000 UTF-8 bytes. For the currently supported authorization-code grant, the service fetches RFC 8414 metadata, verifies its issuer and authorization-code support, and stores the discovered authorization and token endpoints. Without issuer, the selected grant endpoints must be supplied on create.
    */
    'issuer'?: string;
    /**
    * OAuth client identifier, required on create and encrypted at rest. Its value is null in list responses. Get returns the decrypted client identifier for a DEFAULT credential when the resolved IAM user has credential USE. The sensitive-read allowlist controls clientSecret only. Omitted or null values preserve the stored identifier on update.
    */
    'clientId'?: string;
    /**
    * OAuth client secret, encrypted at rest. Its value is null in list responses. Get returns the decrypted value only for a DEFAULT credential when the authenticated workload namespace is allowlisted for sensitive reads and the resolved user has credential USE. Get masks this field for other callers, including every caller when the allowlist is empty. Omitted or null values preserve the stored secret on update.
    */
    'clientSecret'?: string;
    /**
    * Absolute HTTPS token endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes. Required on create only when issuer is omitted; if supplied with issuer, it must match discovery metadata.
    */
    'tokenUrl'?: string;
    /**
    * Scope names mapped to descriptions. Scope names must not be blank.
    */
    'scopes'?: { [key: string]: string; };

   "grantType": string;
}

export namespace OAuthFlowConfigDetails {






    export function getJsonObj(obj: OAuthFlowConfigDetails): object {
        const jsonObj = {...obj, ...{
            





        }};

        
        
        if (obj && "grantType" in obj && obj.grantType) {
            switch (obj.grantType) {
                case "CLIENT_CREDENTIALS":
                    return model.OAuthClientCredentialsFlowConfigDetails.getJsonObj(<model.OAuthClientCredentialsFlowConfigDetails>(<object>jsonObj), true);
                case "AUTHORIZATION_CODE":
                    return model.OAuthAuthorizationCodeFlowConfigDetails.getJsonObj(<model.OAuthAuthorizationCodeFlowConfigDetails>(<object>jsonObj), true);
                case "DEVICE_CODE":
                    return model.OAuthDeviceCodeFlowConfigDetails.getJsonObj(<model.OAuthDeviceCodeFlowConfigDetails>(<object>jsonObj), true);
                default:
                    if (common.LOG.logger) common.LOG.logger.info(`Unknown value for: ${obj.grantType}`)

        }
        }
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OAuthFlowConfigDetails): object {
        const jsonObj = {...obj, ...{
            





         }};

        
        
        if (obj && "grantType" in obj && obj.grantType) {
            switch (obj.grantType) {
                case "CLIENT_CREDENTIALS":
                    return model.OAuthClientCredentialsFlowConfigDetails.getDeserializedJsonObj(<model.OAuthClientCredentialsFlowConfigDetails>(<object>jsonObj), true);
                case "AUTHORIZATION_CODE":
                    return model.OAuthAuthorizationCodeFlowConfigDetails.getDeserializedJsonObj(<model.OAuthAuthorizationCodeFlowConfigDetails>(<object>jsonObj), true);
                case "DEVICE_CODE":
                    return model.OAuthDeviceCodeFlowConfigDetails.getDeserializedJsonObj(<model.OAuthDeviceCodeFlowConfigDetails>(<object>jsonObj), true);
                default:
                    if (common.LOG.logger) common.LOG.logger.info(`Unknown value for: ${obj.grantType}`)
        }
        }
        return jsonObj;
    }
}
