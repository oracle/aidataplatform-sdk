// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* The cluster configuration that can be shared by tasks in the job.
*/
export interface JobCluster {
    /**
    * Select SERVERLESS for a Python, Notebook, or Jar task without customer-managed compute.
* This task-level selection cannot be combined with clusterKey, clusterName, or newCluster.
* When omitted, existing customer-managed compute selection is unchanged.
* 
    */
    'computeMode'?: JobCluster.ComputeMode;
    /**
    * Workspace USER Spark compute key for customer jobs.
    */
    'clusterKey'?: string;
    /**
    * A unique name for the job cluster.
    */
    'clusterName'?: string;
    'newCluster'?: model.NewClusterConfiguration;

}

export namespace JobCluster {

    export enum ComputeMode {
    
    Serverless = "SERVERLESS",
    /**
    * This value is used if a service returns a value for this enum that is not recognized by this
    * version of the SDK.
    */
    UnknownValue = "UNKNOWN_VALUE"
}





    export function getJsonObj(obj: JobCluster): object {
        const jsonObj = {...obj, ...{
            



                'newCluster': obj.newCluster ?
                
                
                model.NewClusterConfiguration.getJsonObj(obj.newCluster) : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: JobCluster): object {
        const jsonObj = {...obj, ...{
            



                    'newCluster': obj.newCluster ?
                
                
                model.NewClusterConfiguration.getDeserializedJsonObj(obj.newCluster) : undefined,
         }};

        
        
        return jsonObj;
    }
}
