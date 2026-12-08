// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Details of a cluster event notification.
*/
export interface NotifyClusterEventHandlerDetails {
    /**
    * Unique name of the customer-managed job cluster. Required for customer-managed
* compute and legacy cluster events. Optional for serverless driver-recovery
* notifications that supply computeClusterId. The model keeps this field optional
* so generated clients can construct an OCID-only serverless notification;
* the notification API validates the conditional identifier requirement.
* 
    */
    'clusterName'?: string;
    /**
    * Physical Data Flow compute-cluster OCID supplied only for serverless compute
* in internal driver-failure notifications. Customer-managed compute continues
* to use clusterName and the workspace-local cluster-key lookup. Optional in
* the shared model; must be nonblank when supplied. An OCID-only serverless
* driver-recovery notification may omit clusterName.
* 
    */
    'computeClusterId'?: string;
    /**
    * Phase
    */
    'phase'?: NotifyClusterEventHandlerDetails.Phase;
    /**
    * State of cluster.
    */
    'state'?: NotifyClusterEventHandlerDetails.State;
    'clusterEvent'?: model.DriverFailedAndRecoveredEvent| model.ClusterStateEvent| model.ClusterPatchEvent| model.ClusterExecutionContextAvailabilityEvent;

}

export namespace NotifyClusterEventHandlerDetails {



    export enum Phase {
    
    Started = "STARTED",
    Completed = "COMPLETED"

}


    export enum State {
    
    Accepted = "ACCEPTED",
    Creating = "CREATING",
    Active = "ACTIVE",
    Deleting = "DELETING",
    Deleted = "DELETED",
    Failed = "FAILED",
    Stopping = "STOPPING",
    Stopped = "STOPPED",
    Updating = "UPDATING",
    Restarting = "RESTARTING",
    Starting = "STARTING",
    NetworkConfigurationAttachInProgress = "NETWORK_CONFIGURATION_ATTACH_IN_PROGRESS",
    NetworkConfigurationAttachSuccessful = "NETWORK_CONFIGURATION_ATTACH_SUCCESSFUL",
    NetworkConfigurationAttachFailed = "NETWORK_CONFIGURATION_ATTACH_FAILED",
    NetworkConfigurationDetachInProgress = "NETWORK_CONFIGURATION_DETACH_IN_PROGRESS",
    NetworkConfigurationDetachSuccessful = "NETWORK_CONFIGURATION_DETACH_SUCCESSFUL",
    NetworkConfigurationDetachFailed = "NETWORK_CONFIGURATION_DETACH_FAILED"

}



    export function getJsonObj(obj: NotifyClusterEventHandlerDetails): object {
        const jsonObj = {...obj, ...{
            




                'clusterEvent': obj.clusterEvent ?
                
                
                model.ClusterEvent.getJsonObj(obj.clusterEvent) : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotifyClusterEventHandlerDetails): object {
        const jsonObj = {...obj, ...{
            




                    'clusterEvent': obj.clusterEvent ?
                
                
                model.ClusterEvent.getDeserializedJsonObj(obj.clusterEvent) : undefined,
         }};

        
        
        return jsonObj;
    }
}
