// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* The required details for creating catalog.
*/
export interface CreateCatalogDetails {
    /**
    * Catalog display name.
    */
    'displayName': string;
    /**
    * Short description of the catalog.
    */
    'description'?: string;
    /**
    * Type of catalog.
    */
    'catalogType'?: model.CatalogType;
    /**
    * External catalog source type.
    */
    'sourceType'?: model.ExternalCatalogSourceType;
    /**
    * Key-value pair used to provide catalog properties like the subCompartment OCID where the buckets need to reside.
    */
    'properties'?: { [key: string]: string; };
    'connectionDetails'?: model.CreateConnectionDetails;
    /**
    * Whether to test the connection before creating an EXTERNAL catalog. When true, requires active default compute when the request is accepted and when the test runs. Accepted requests return HTTP 202; connection validation and creation use the same async operation. Poll that operation for completion and connection-test failures. A failed connection test prevents catalog creation and harvesting. Omitted or false preserves the existing creation behavior. Ignored for INTERNAL catalogs.
    */
    'isTestConnectionEnabled'?: boolean;

}

export namespace CreateCatalogDetails {








    export function getJsonObj(obj: CreateCatalogDetails): object {
        const jsonObj = {...obj, ...{
            





                'connectionDetails': obj.connectionDetails ?
                
                
                model.CreateConnectionDetails.getJsonObj(obj.connectionDetails) : undefined,

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: CreateCatalogDetails): object {
        const jsonObj = {...obj, ...{
            





                    'connectionDetails': obj.connectionDetails ?
                
                
                model.CreateConnectionDetails.getDeserializedJsonObj(obj.connectionDetails) : undefined,

         }};

        
        
        return jsonObj;
    }
}
