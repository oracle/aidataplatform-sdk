// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * Databricks Unity Catalog external catalog connection property keys. Use DATABRICKS_UNITY_CATALOG_REMOTE_CATALOG for the remote catalog name.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum DatabricksUnityCatalogExternalCatalogConnectionPropertyKey implements com.oracle.bmc.http.internal.BmcEnum {
    DatabricksUnityCatalogWorkspaceUrl("DATABRICKS_UNITY_CATALOG_WORKSPACE_URL"),
    DatabricksUnityCatalogAuthType("DATABRICKS_UNITY_CATALOG_AUTH_TYPE"),
    DatabricksUnityCatalogOauthClientId("DATABRICKS_UNITY_CATALOG_OAUTH_CLIENT_ID"),
    DatabricksUnityCatalogOauthClientSecret("DATABRICKS_UNITY_CATALOG_OAUTH_CLIENT_SECRET"),
    DatabricksUnityCatalogRemoteCatalog("DATABRICKS_UNITY_CATALOG_REMOTE_CATALOG"),
    ;

    

    private final String value;
    private static java.util.Map<String, DatabricksUnityCatalogExternalCatalogConnectionPropertyKey> map;

    static {
        map = new java.util.HashMap<>();
        for (DatabricksUnityCatalogExternalCatalogConnectionPropertyKey v : DatabricksUnityCatalogExternalCatalogConnectionPropertyKey.values()) {
                map.put(v.getValue(), v);
            
        }
    }

    DatabricksUnityCatalogExternalCatalogConnectionPropertyKey(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static DatabricksUnityCatalogExternalCatalogConnectionPropertyKey create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        throw new IllegalArgumentException("Invalid DatabricksUnityCatalogExternalCatalogConnectionPropertyKey: " + key);
    }
}
