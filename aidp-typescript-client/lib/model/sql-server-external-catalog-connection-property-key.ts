// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * Microsoft SQL Server external catalog connection property keys.
**/
export enum SqlServerExternalCatalogConnectionPropertyKey {
    SqlserverUsername = "SQLSERVER_USERNAME",
    SqlserverPassword = "SQLSERVER_PASSWORD",
    SqlserverHost = "SQLSERVER_HOST",
    SqlserverPort = "SQLSERVER_PORT",
    SqlserverDatabaseName = "SQLSERVER_DATABASE_NAME"
    
}

export namespace SqlServerExternalCatalogConnectionPropertyKey {
    export function getJsonObj(obj: SqlServerExternalCatalogConnectionPropertyKey): SqlServerExternalCatalogConnectionPropertyKey {
        return obj;
    }
    export function getDeserializedJsonObj(obj: SqlServerExternalCatalogConnectionPropertyKey): SqlServerExternalCatalogConnectionPropertyKey {
        return obj;
    }
}

