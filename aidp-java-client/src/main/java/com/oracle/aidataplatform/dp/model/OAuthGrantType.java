// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * OAuth grant type. CLIENT_CREDENTIALS and DEVICE_CODE are reserved and not yet supported; requests using them are rejected with NotAllowed.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum OAuthGrantType implements com.oracle.bmc.http.internal.BmcEnum {
    AuthorizationCode("AUTHORIZATION_CODE"),
    ClientCredentials("CLIENT_CREDENTIALS"),
    DeviceCode("DEVICE_CODE"),
    

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(OAuthGrantType.class);

    private final String value;
    private static java.util.Map<String, OAuthGrantType> map;

    static {
        map = new java.util.HashMap<>();
        for (OAuthGrantType v : OAuthGrantType.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    OAuthGrantType(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static OAuthGrantType create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn("Received unknown value '{}' for enum 'OAuthGrantType', returning UnknownEnumValue", key);
        return UnknownEnumValue;
    }
}
