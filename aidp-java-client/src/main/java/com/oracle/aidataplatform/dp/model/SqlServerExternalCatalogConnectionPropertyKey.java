// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * Microsoft SQL Server external catalog connection property keys.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum SqlServerExternalCatalogConnectionPropertyKey implements com.oracle.bmc.http.internal.BmcEnum {
    SqlserverUsername("SQLSERVER_USERNAME"),
    SqlserverPassword("SQLSERVER_PASSWORD"),
    SqlserverHost("SQLSERVER_HOST"),
    SqlserverPort("SQLSERVER_PORT"),
    SqlserverDatabaseName("SQLSERVER_DATABASE_NAME"),
    ;

    

    private final String value;
    private static java.util.Map<String, SqlServerExternalCatalogConnectionPropertyKey> map;

    static {
        map = new java.util.HashMap<>();
        for (SqlServerExternalCatalogConnectionPropertyKey v : SqlServerExternalCatalogConnectionPropertyKey.values()) {
                map.put(v.getValue(), v);
            
        }
    }

    SqlServerExternalCatalogConnectionPropertyKey(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static SqlServerExternalCatalogConnectionPropertyKey create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        throw new IllegalArgumentException("Invalid SqlServerExternalCatalogConnectionPropertyKey: " + key);
    }
}
