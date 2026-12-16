// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * Delivery channel for a reusable notification destination. IN_APP delivers to the
* owner's Notification Center through the existing in-app notification flow.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum NotificationDestinationChannelType implements com.oracle.bmc.http.internal.BmcEnum {
    Email("EMAIL"),
    Slack("SLACK"),
    InApp("IN_APP"),
    

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(NotificationDestinationChannelType.class);

    private final String value;
    private static java.util.Map<String, NotificationDestinationChannelType> map;

    static {
        map = new java.util.HashMap<>();
        for (NotificationDestinationChannelType v : NotificationDestinationChannelType.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    NotificationDestinationChannelType(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static NotificationDestinationChannelType create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn("Received unknown value '{}' for enum 'NotificationDestinationChannelType', returning UnknownEnumValue", key);
        return UnknownEnumValue;
    }
}
