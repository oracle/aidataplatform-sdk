// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Request body to create a new bundle.
*/
export interface CreateBundleDetails {
    /**
    * Name for the new bundle and its folder. Use letters, digits and underscores, up to 128 characters.
    */
    'name': string;
    /**
    * Description for the bundle.
    */
    'description'?: string;
    /**
    * Parent folder for the new bundle, such as /Workspace/team. Creation appends name; path /Workspace/team and name demo create /Workspace/team/demo.
    */
    'path': string;
    /**
    * List of workspace resource descriptors (jobs, agentflows) to be included.
* Each has minimally resourceType and resourceKey.
* 
    */
    'bundledResources'?: Array<model.BundledResource>;
    /**
    * Whether compute definitions are included in the bundle or attached through target variables at publish time. ATTACH_LATER requires the external-compute feature to be enabled; omitted or INCLUDE_DEFINITIONS preserves existing packaging.
    */
    'computeHandling'?: CreateBundleDetails.ComputeHandling;

}

export namespace CreateBundleDetails {





    export enum ComputeHandling {
    
    IncludeDefinitions = "INCLUDE_DEFINITIONS",
    AttachLater = "ATTACH_LATER"

}


    export function getJsonObj(obj: CreateBundleDetails): object {
        const jsonObj = {...obj, ...{
            



                'bundledResources': obj.bundledResources ?
                
                obj.bundledResources.map((item)=>{return model.BundledResource.getJsonObj(item)})
                
                 : undefined,

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: CreateBundleDetails): object {
        const jsonObj = {...obj, ...{
            



                    'bundledResources': obj.bundledResources ?
                
                obj.bundledResources.map((item)=>{return model.BundledResource.getDeserializedJsonObj(item)})
                
                 : undefined,

         }};

        
        
        return jsonObj;
    }
}
