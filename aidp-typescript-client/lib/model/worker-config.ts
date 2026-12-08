// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Worker configuration. Spark cluster creation requires workerConfig with workerShape, minWorkerCount, and maxWorkerCount. Individual fields may be omitted on update.
*/
export interface WorkerConfig {
    /**
    * Worker shape. Spark cluster creation requires workerConfig with this field, minWorkerCount, and maxWorkerCount. May be omitted on update.
    */
    'workerShape'?: string;
    'workerShapeConfig'?: model.ShapeConfig;
    /**
    * Minimum worker count. Required and at least 1 for Spark cluster creation. May be omitted on update. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'minWorkerCount'?: number;
    /**
    * Maximum worker count. Required for Spark cluster creation. The configured maximum must be at least the configured minimum. May be omitted on update. Equal counts use fixed capacity; different counts define the autoscaling range. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'maxWorkerCount'?: number;

}

export namespace WorkerConfig {





    export function getJsonObj(obj: WorkerConfig): object {
        const jsonObj = {...obj, ...{
            

                'workerShapeConfig': obj.workerShapeConfig ?
                
                
                model.ShapeConfig.getJsonObj(obj.workerShapeConfig) : undefined,


        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: WorkerConfig): object {
        const jsonObj = {...obj, ...{
            

                    'workerShapeConfig': obj.workerShapeConfig ?
                
                
                model.ShapeConfig.getDeserializedJsonObj(obj.workerShapeConfig) : undefined,


         }};

        
        
        return jsonObj;
    }
}
