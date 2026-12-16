// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * A Transient notification gets closed automatically after some time.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum StickinessType implements com.oracle.bmc.http.internal.BmcEnum {
    Transient("TRANSIENT"),
    ;

    

    private final String value;
    private static java.util.Map<String, StickinessType> map;

    static {
        map = new java.util.HashMap<>();
        for (StickinessType v : StickinessType.values()) {
                map.put(v.getValue(), v);
            
        }
    }

    StickinessType(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static StickinessType create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        throw new IllegalArgumentException("Invalid StickinessType: " + key);
    }
}
