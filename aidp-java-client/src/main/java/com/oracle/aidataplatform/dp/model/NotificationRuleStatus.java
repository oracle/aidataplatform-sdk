// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * Whether a rule is enabled. Independent of its persistence lifecycle state.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum NotificationRuleStatus implements com.oracle.bmc.http.internal.BmcEnum {
    Enabled("ENABLED"),
    Disabled("DISABLED"),
    ;

    

    private final String value;
    private static java.util.Map<String, NotificationRuleStatus> map;

    static {
        map = new java.util.HashMap<>();
        for (NotificationRuleStatus v : NotificationRuleStatus.values()) {
                map.put(v.getValue(), v);
            
        }
    }

    NotificationRuleStatus(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static NotificationRuleStatus create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        throw new IllegalArgumentException("Invalid NotificationRuleStatus: " + key);
    }
}
