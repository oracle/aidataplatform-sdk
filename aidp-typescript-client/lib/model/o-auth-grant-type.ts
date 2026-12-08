// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * OAuth grant type. CLIENT_CREDENTIALS and DEVICE_CODE are reserved and not yet supported; requests using them are rejected with NotAllowed.
**/
export enum OAuthGrantType {
    AuthorizationCode = "AUTHORIZATION_CODE",
    ClientCredentials = "CLIENT_CREDENTIALS",
    DeviceCode = "DEVICE_CODE",
    
    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownValue = "UNKNOWN_VALUE"
}

export namespace OAuthGrantType {
    export function getJsonObj(obj: OAuthGrantType): OAuthGrantType {
        return obj;
    }
    export function getDeserializedJsonObj(obj: OAuthGrantType): OAuthGrantType {
        return obj;
    }
}

