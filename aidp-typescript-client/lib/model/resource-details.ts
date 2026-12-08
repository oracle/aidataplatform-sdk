// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Details of the resource associated with the notification.
*/
export interface ResourceDetails {
    /**
    * Resource key (e.g. for cluster: <workspaceKey>.<clusterKey>).
    */
    'fullPathKey'?: string;
    /**
    * The type of resource (e.g., CLUSTER, WORKSPACE, CATALOG).
    */
    'resourceType'?: model.ResourceType;
    /**
    * Human-readable name of the resource.
    */
    'resourceName'?: string;
    'fullPath'?: model.ResourcePath;

}

export namespace ResourceDetails {





    export function getJsonObj(obj: ResourceDetails): object {
        const jsonObj = {...obj, ...{
            



                'fullPath': obj.fullPath ?
                
                
                model.ResourcePath.getJsonObj(obj.fullPath) : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: ResourceDetails): object {
        const jsonObj = {...obj, ...{
            



                    'fullPath': obj.fullPath ?
                
                
                model.ResourcePath.getDeserializedJsonObj(obj.fullPath) : undefined,
         }};

        
        
        return jsonObj;
    }
}
