// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * The supported Phase One masking behavior.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum ColumnMaskType implements com.oracle.bmc.http.internal.BmcEnum {
    Full("FULL"),
    Partial("PARTIAL"),
    

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(ColumnMaskType.class);

    private final String value;
    private static java.util.Map<String, ColumnMaskType> map;

    static {
        map = new java.util.HashMap<>();
        for (ColumnMaskType v : ColumnMaskType.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    ColumnMaskType(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static ColumnMaskType create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn("Received unknown value '{}' for enum 'ColumnMaskType', returning UnknownEnumValue", key);
        return UnknownEnumValue;
    }
}
