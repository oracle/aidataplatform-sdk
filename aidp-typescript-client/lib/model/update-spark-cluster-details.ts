// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Spark cluster details for update.
*/
export interface UpdateSparkClusterDetails extends model.UpdateClusterDetails {
    /**
    * For Spark 3.5.0, set to true to enable acceleration when enabled for the tenant, or false to disable it. Omit to leave the current setting unchanged. Spark 4.1.3 always disables acceleration, including when this field is omitted, which restarts an accelerated cluster.
    */
    'isAcceleratedCluster'?: boolean;
    'workerConfig'?: model.WorkerConfig;
    'clusterRuntimeConfig'?: model.SparkRuntimeConfig;
    'loggingConfig'?: model.OciLogging;
    /**
    * Optional timeout value in minutes used to automatically stop idle compute clusters. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'autoTerminationMinutes'?: number;
    'subscription'?: model.SubscriptionDetails;

   "type": string;
}

export namespace UpdateSparkClusterDetails {







    export function getJsonObj(obj: UpdateSparkClusterDetails, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.UpdateClusterDetails.getJsonObj(obj) as UpdateSparkClusterDetails, ...{
            

                'workerConfig': obj.workerConfig ?
                
                
                model.WorkerConfig.getJsonObj(obj.workerConfig) : undefined,
                'clusterRuntimeConfig': obj.clusterRuntimeConfig ?
                
                
                model.ClusterRuntimeConfig.getJsonObj(obj.clusterRuntimeConfig) : undefined,
                'loggingConfig': obj.loggingConfig ?
                
                
                model.LoggingConfig.getJsonObj(obj.loggingConfig) : undefined,

                'subscription': obj.subscription ?
                
                
                model.SubscriptionDetails.getJsonObj(obj.subscription) : undefined,
        }};

        
        
        return jsonObj;
    }
    export const type = 'USER';
    export function getDeserializedJsonObj(obj: UpdateSparkClusterDetails, isParentJsonObj?: boolean): object {
        const jsonObj = {...isParentJsonObj? obj : model.UpdateClusterDetails.getDeserializedJsonObj(obj) as UpdateSparkClusterDetails, ...{
            

                    'workerConfig': obj.workerConfig ?
                
                
                model.WorkerConfig.getDeserializedJsonObj(obj.workerConfig) : undefined,
                    'clusterRuntimeConfig': obj.clusterRuntimeConfig ?
                
                
                model.ClusterRuntimeConfig.getDeserializedJsonObj(obj.clusterRuntimeConfig) : undefined,
                    'loggingConfig': obj.loggingConfig ?
                
                
                model.LoggingConfig.getDeserializedJsonObj(obj.loggingConfig) : undefined,

                    'subscription': obj.subscription ?
                
                
                model.SubscriptionDetails.getDeserializedJsonObj(obj.subscription) : undefined,
         }};

        
        
        return jsonObj;
    }
}
