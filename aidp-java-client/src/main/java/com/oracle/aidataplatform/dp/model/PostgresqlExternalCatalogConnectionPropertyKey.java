// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * PostgreSQL external catalog connection property keys.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum PostgresqlExternalCatalogConnectionPropertyKey implements com.oracle.bmc.http.internal.BmcEnum {
    PostgresqlUsername("POSTGRESQL_USERNAME"),
    PostgresqlPassword("POSTGRESQL_PASSWORD"),
    PostgresqlHost("POSTGRESQL_HOST"),
    PostgresqlPort("POSTGRESQL_PORT"),
    PostgresqlDatabaseName("POSTGRESQL_DATABASE_NAME"),
    ;

    

    private final String value;
    private static java.util.Map<String, PostgresqlExternalCatalogConnectionPropertyKey> map;

    static {
        map = new java.util.HashMap<>();
        for (PostgresqlExternalCatalogConnectionPropertyKey v : PostgresqlExternalCatalogConnectionPropertyKey.values()) {
                map.put(v.getValue(), v);
            
        }
    }

    PostgresqlExternalCatalogConnectionPropertyKey(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static PostgresqlExternalCatalogConnectionPropertyKey create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        throw new IllegalArgumentException("Invalid PostgresqlExternalCatalogConnectionPropertyKey: " + key);
    }
}
