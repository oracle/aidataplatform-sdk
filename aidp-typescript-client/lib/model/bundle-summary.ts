// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Summary of a visible workspace bundle.
*/
export interface BundleSummary {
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
    'lifecycleState'?: string;
    /**
    * Detailed package state. READY means no package operation is in progress and does not imply publication.
    */
    'operationalStatus'?: BundleSummary.OperationalStatus;
    /**
    * Time the bundle was created.
    */
    'timeCreated'?: Date;

}

export namespace BundleSummary {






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



    export function getJsonObj(obj: BundleSummary): object {
        const jsonObj = {...obj, ...{
            







        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: BundleSummary): object {
        const jsonObj = {...obj, ...{
            







         }};

        
        
        return jsonObj;
    }
}
