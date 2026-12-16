// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * Notification category. Supported categories depend on the selected resource and operation.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum NotificationRuleNotificationType implements com.oracle.bmc.http.internal.BmcEnum {
    Job("JOB"),
    Usage("USAGE"),
    Threshold("THRESHOLD"),
    Resource("RESOURCE"),
    

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(NotificationRuleNotificationType.class);

    private final String value;
    private static java.util.Map<String, NotificationRuleNotificationType> map;

    static {
        map = new java.util.HashMap<>();
        for (NotificationRuleNotificationType v : NotificationRuleNotificationType.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    NotificationRuleNotificationType(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static NotificationRuleNotificationType create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn("Received unknown value '{}' for enum 'NotificationRuleNotificationType', returning UnknownEnumValue", key);
        return UnknownEnumValue;
    }
}
