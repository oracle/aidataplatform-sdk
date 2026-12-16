// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* A Bundle is a portable package containing AIDP resource definitions.
* 
*/
export interface Bundle {
    /**
    * Stable bundle key returned by create or list. A move within the workspace preserves the key; a copy has its own key.
    */
    'key': string;
    /**
    * Current complete bundle root path, such as /Workspace/team/demo.
    */
    'path'?: string;
    /**
    * Name from the bundle manifest.
    */
    'name'?: string;
    /**
    * Description from the bundle manifest.
    */
    'description'?: string;
    /**
    * Package lifecycle state. ACTIVE means ready for use, not necessarily published. Publish, purge, sync, and metadata updates are UPDATING; failures are reported through the async operation.
    */
    'lifecycleState'?: Bundle.LifecycleState;
    /**
    * Detailed package state. READY means no package operation is in progress and does not imply publication.
    */
    'operationalStatus'?: Bundle.OperationalStatus;
    /**
    * Time the bundle was created.
    */
    'timeCreated'?: Date;

}

export namespace Bundle {





    export enum LifecycleState {
    
    Creating = "CREATING",
    Active = "ACTIVE",
    Updating = "UPDATING",
    Deleting = "DELETING",
    Deleted = "DELETED",
    /**
    * This value is used if a service returns a value for this enum that is not recognized by this
    * version of the SDK.
    */
    UnknownValue = "UNKNOWN_VALUE"
}


    export enum OperationalStatus {
    
    Ready = "READY",
    Creating = "CREATING",
    Updating = "UPDATING",
    Publishing = "PUBLISHING",
    Purging = "PURGING",
    Syncing = "SYNCING",
    Deleting = "DELETING",
    /**
    * This value is used if a service returns a value for this enum that is not recognized by this
    * version of the SDK.
    */
    UnknownValue = "UNKNOWN_VALUE"
}



    export function getJsonObj(obj: Bundle): object {
        const jsonObj = {...obj, ...{
            







        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: Bundle): object {
        const jsonObj = {...obj, ...{
            







         }};

        
        
        return jsonObj;
    }
}
