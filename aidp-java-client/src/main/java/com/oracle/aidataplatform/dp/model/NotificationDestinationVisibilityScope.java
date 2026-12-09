// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * USER destinations are visible and manageable only by their owner.
* WORKSPACE destinations are visible to authorized workspace users and manageable by
* privileged users and administrators of the owning workspace.
* AIDP destinations are visible to authorized AIDP users and manageable by AIDP administrators.
* IN_APP supports only USER scope.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum NotificationDestinationVisibilityScope implements com.oracle.bmc.http.internal.BmcEnum {
    User("USER"),
    Workspace("WORKSPACE"),
    Aidp("AIDP"),
    

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(NotificationDestinationVisibilityScope.class);

    private final String value;
    private static java.util.Map<String, NotificationDestinationVisibilityScope> map;

    static {
        map = new java.util.HashMap<>();
        for (NotificationDestinationVisibilityScope v : NotificationDestinationVisibilityScope.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    NotificationDestinationVisibilityScope(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static NotificationDestinationVisibilityScope create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn("Received unknown value '{}' for enum 'NotificationDestinationVisibilityScope', returning UnknownEnumValue", key);
        return UnknownEnumValue;
    }
}
