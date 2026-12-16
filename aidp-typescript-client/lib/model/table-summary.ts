// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Summary information of table in the schema.
*/
export interface TableSummary {
    /**
    * The fully qualified name of the table in the format <catalog_name>.<schema_name>.<table_name>.
    */
    'key'?: string;
    /**
    * Table name.
    */
    'displayName'?: string;
    /**
    * Type of table. Managed, external, mount or synonym table.
    */
    'tableType'?: model.TableType;
    /**
    * The date and time the table was created.
    */
    'timeCreated'?: Date;
    /**
    * The date and time the table was updated.
    */
    'timeUpdated'?: Date;
    /**
    * The OCID of the user/principal who created the table.
    */
    'createdBy'?: string;
    /**
    * The ID of the user who last updated the schema.
    */
    'updatedBy'?: string;
    /**
    * The state of the table.
    */
    'lifecycleState'?: model.TableLifecycleState;

   "entityType": string;
}

export namespace TableSummary {









    export function getJsonObj(obj: TableSummary): object {
        const jsonObj = {...obj, ...{
            








        }};

        
        
        if (obj && "entityType" in obj && obj.entityType) {
            switch (obj.entityType) {
                case "DATABRICKS_UNITY_CATALOG":
                    return model.DatabricksUnityCatalogTableSummary.getJsonObj(<model.DatabricksUnityCatalogTableSummary>(<object>jsonObj), true);
                case "EXADATA":
                    return model.ExadataTableSummary.getJsonObj(<model.ExadataTableSummary>(<object>jsonObj), true);
                case "POSTGRESQL":
                    return model.PostgresqlTableSummary.getJsonObj(<model.PostgresqlTableSummary>(<object>jsonObj), true);
                case "DB2":
                    return model.Db2TableSummary.getJsonObj(<model.Db2TableSummary>(<object>jsonObj), true);
                case "AZURE_SQLSERVER":
                    return model.SqlServerOnAzureTableSummary.getJsonObj(<model.SqlServerOnAzureTableSummary>(<object>jsonObj), true);
                case "SQLSERVER":
                    return model.SqlServerTableSummary.getJsonObj(<model.SqlServerTableSummary>(<object>jsonObj), true);
                case "ORACLE_ANALYTICS":
                    return model.OacTableSummary.getJsonObj(<model.OacTableSummary>(<object>jsonObj), true);
                case "ADW":
                    return model.AdwTableSummary.getJsonObj(<model.AdwTableSummary>(<object>jsonObj), true);
                case "GOOGLE_BIGQUERY":
                    return model.GoogleBigqueryTableSummary.getJsonObj(<model.GoogleBigqueryTableSummary>(<object>jsonObj), true);
                case "STANDARD":
                    return model.StandardTableSummary.getJsonObj(<model.StandardTableSummary>(<object>jsonObj), true);
                case "ALH":
                    return model.AlhTableSummary.getJsonObj(<model.AlhTableSummary>(<object>jsonObj), true);
                case "MYSQL":
                    return model.MysqlTableSummary.getJsonObj(<model.MysqlTableSummary>(<object>jsonObj), true);
                case "ORACLE":
                    return model.OracleTableSummary.getJsonObj(<model.OracleTableSummary>(<object>jsonObj), true);
                case "ATP":
                    return model.AtpTableSummary.getJsonObj(<model.AtpTableSummary>(<object>jsonObj), true);
                case "SNOWFLAKE":
                    return model.SnowflakeTableSummary.getJsonObj(<model.SnowflakeTableSummary>(<object>jsonObj), true);
                default:
                    if (common.LOG.logger) common.LOG.logger.info(`Unknown value for: ${obj.entityType}`)

        }
        }
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: TableSummary): object {
        const jsonObj = {...obj, ...{
            








         }};

        
        
        if (obj && "entityType" in obj && obj.entityType) {
            switch (obj.entityType) {
                case "DATABRICKS_UNITY_CATALOG":
                    return model.DatabricksUnityCatalogTableSummary.getDeserializedJsonObj(<model.DatabricksUnityCatalogTableSummary>(<object>jsonObj), true);
                case "EXADATA":
                    return model.ExadataTableSummary.getDeserializedJsonObj(<model.ExadataTableSummary>(<object>jsonObj), true);
                case "POSTGRESQL":
                    return model.PostgresqlTableSummary.getDeserializedJsonObj(<model.PostgresqlTableSummary>(<object>jsonObj), true);
                case "DB2":
                    return model.Db2TableSummary.getDeserializedJsonObj(<model.Db2TableSummary>(<object>jsonObj), true);
                case "AZURE_SQLSERVER":
                    return model.SqlServerOnAzureTableSummary.getDeserializedJsonObj(<model.SqlServerOnAzureTableSummary>(<object>jsonObj), true);
                case "SQLSERVER":
                    return model.SqlServerTableSummary.getDeserializedJsonObj(<model.SqlServerTableSummary>(<object>jsonObj), true);
                case "ORACLE_ANALYTICS":
                    return model.OacTableSummary.getDeserializedJsonObj(<model.OacTableSummary>(<object>jsonObj), true);
                case "ADW":
                    return model.AdwTableSummary.getDeserializedJsonObj(<model.AdwTableSummary>(<object>jsonObj), true);
                case "GOOGLE_BIGQUERY":
                    return model.GoogleBigqueryTableSummary.getDeserializedJsonObj(<model.GoogleBigqueryTableSummary>(<object>jsonObj), true);
                case "STANDARD":
                    return model.StandardTableSummary.getDeserializedJsonObj(<model.StandardTableSummary>(<object>jsonObj), true);
                case "ALH":
                    return model.AlhTableSummary.getDeserializedJsonObj(<model.AlhTableSummary>(<object>jsonObj), true);
                case "MYSQL":
                    return model.MysqlTableSummary.getDeserializedJsonObj(<model.MysqlTableSummary>(<object>jsonObj), true);
                case "ORACLE":
                    return model.OracleTableSummary.getDeserializedJsonObj(<model.OracleTableSummary>(<object>jsonObj), true);
                case "ATP":
                    return model.AtpTableSummary.getDeserializedJsonObj(<model.AtpTableSummary>(<object>jsonObj), true);
                case "SNOWFLAKE":
                    return model.SnowflakeTableSummary.getDeserializedJsonObj(<model.SnowflakeTableSummary>(<object>jsonObj), true);
                default:
                    if (common.LOG.logger) common.LOG.logger.info(`Unknown value for: ${obj.entityType}`)
        }
        }
        return jsonObj;
    }
}
