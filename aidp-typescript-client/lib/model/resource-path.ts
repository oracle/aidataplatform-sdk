// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Represents the full hierarchical path of a resource, including its type, name, and any child resource. e.g.: {'resourceType': 'WORKSPACE', 'resourceName': 'workspace1', 'childPath': {'resourceType': 'CLUSTER', 'resourceName': 'cluster1', 'childPath': null}
*/
export interface ResourcePath {
    /**
    * The type of the resource (e.g., WORKSPACE, CLUSTER, etc.).
    */
    'resourceType': model.ResourceType;
    /**
    * The name of the resource (e.g., workspace1, cluster1).
    */
    'resourceName': string;
    'childPath'?: model.ResourcePath;

}

export namespace ResourcePath {




    export function getJsonObj(obj: ResourcePath): object {
        const jsonObj = {...obj, ...{
            


                'childPath': obj.childPath ?
                
                
                model.ResourcePath.getJsonObj(obj.childPath) : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: ResourcePath): object {
        const jsonObj = {...obj, ...{
            


                    'childPath': obj.childPath ?
                
                
                model.ResourcePath.getDeserializedJsonObj(obj.childPath) : undefined,
         }};

        
        
        return jsonObj;
    }
}
