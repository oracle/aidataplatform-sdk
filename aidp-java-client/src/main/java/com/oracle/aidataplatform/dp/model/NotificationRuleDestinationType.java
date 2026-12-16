// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * Delivery channel of a configured notification destination.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum NotificationRuleDestinationType implements com.oracle.bmc.http.internal.BmcEnum {
    InApp("IN_APP"),
    Email("EMAIL"),
    Slack("SLACK"),
    ;

    

    private final String value;
    private static java.util.Map<String, NotificationRuleDestinationType> map;

    static {
        map = new java.util.HashMap<>();
        for (NotificationRuleDestinationType v : NotificationRuleDestinationType.values()) {
                map.put(v.getValue(), v);
            
        }
    }

    NotificationRuleDestinationType(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static NotificationRuleDestinationType create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        throw new IllegalArgumentException("Invalid NotificationRuleDestinationType: " + key);
    }
}
