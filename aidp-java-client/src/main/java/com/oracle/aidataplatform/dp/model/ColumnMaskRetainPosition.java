// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * The side of a string whose characters remain visible for a partial mask.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum ColumnMaskRetainPosition implements com.oracle.bmc.http.internal.BmcEnum {
    Beginning("BEGINNING"),
    End("END"),
    

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(ColumnMaskRetainPosition.class);

    private final String value;
    private static java.util.Map<String, ColumnMaskRetainPosition> map;

    static {
        map = new java.util.HashMap<>();
        for (ColumnMaskRetainPosition v : ColumnMaskRetainPosition.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    ColumnMaskRetainPosition(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static ColumnMaskRetainPosition create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn("Received unknown value '{}' for enum 'ColumnMaskRetainPosition', returning UnknownEnumValue", key);
        return UnknownEnumValue;
    }
}
