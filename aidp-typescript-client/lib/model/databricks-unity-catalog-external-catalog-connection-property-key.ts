// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * Databricks Unity Catalog external catalog connection property keys. Use DATABRICKS_UNITY_CATALOG_REMOTE_CATALOG for the remote catalog name.
**/
export enum DatabricksUnityCatalogExternalCatalogConnectionPropertyKey {
    DatabricksUnityCatalogWorkspaceUrl = "DATABRICKS_UNITY_CATALOG_WORKSPACE_URL",
    DatabricksUnityCatalogAuthType = "DATABRICKS_UNITY_CATALOG_AUTH_TYPE",
    DatabricksUnityCatalogOauthClientId = "DATABRICKS_UNITY_CATALOG_OAUTH_CLIENT_ID",
    DatabricksUnityCatalogOauthClientSecret = "DATABRICKS_UNITY_CATALOG_OAUTH_CLIENT_SECRET",
    DatabricksUnityCatalogRemoteCatalog = "DATABRICKS_UNITY_CATALOG_REMOTE_CATALOG"
    
}

export namespace DatabricksUnityCatalogExternalCatalogConnectionPropertyKey {
    export function getJsonObj(obj: DatabricksUnityCatalogExternalCatalogConnectionPropertyKey): DatabricksUnityCatalogExternalCatalogConnectionPropertyKey {
        return obj;
    }
    export function getDeserializedJsonObj(obj: DatabricksUnityCatalogExternalCatalogConnectionPropertyKey): DatabricksUnityCatalogExternalCatalogConnectionPropertyKey {
        return obj;
    }
}

