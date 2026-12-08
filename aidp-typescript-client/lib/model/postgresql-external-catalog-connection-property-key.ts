// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * PostgreSQL external catalog connection property keys.
**/
export enum PostgresqlExternalCatalogConnectionPropertyKey {
    PostgresqlUsername = "POSTGRESQL_USERNAME",
    PostgresqlPassword = "POSTGRESQL_PASSWORD",
    PostgresqlHost = "POSTGRESQL_HOST",
    PostgresqlPort = "POSTGRESQL_PORT",
    PostgresqlDatabaseName = "POSTGRESQL_DATABASE_NAME"
    
}

export namespace PostgresqlExternalCatalogConnectionPropertyKey {
    export function getJsonObj(obj: PostgresqlExternalCatalogConnectionPropertyKey): PostgresqlExternalCatalogConnectionPropertyKey {
        return obj;
    }
    export function getDeserializedJsonObj(obj: PostgresqlExternalCatalogConnectionPropertyKey): PostgresqlExternalCatalogConnectionPropertyKey {
        return obj;
    }
}

