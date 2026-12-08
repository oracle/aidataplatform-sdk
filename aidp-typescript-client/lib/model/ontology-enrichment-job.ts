// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* OMS enrichment job and DFL ticket progress.
*/
export interface OntologyEnrichmentJob {
    'enrichmentId'?: string;
    'dflTicketId'?: string;
    'lifecycleState'?: OntologyEnrichmentJob.LifecycleState;
    'progressCompleted'?: number;
    'progressTotal'?: number;
    'currentStage'?: string;
    'errorCode'?: string;
    'errorMessage'?: string;

}

export namespace OntologyEnrichmentJob {



    export enum LifecycleState {
    
    Queued = "QUEUED",
    Running = "RUNNING",
    Succeeded = "SUCCEEDED",
    Failed = "FAILED",
    Cancelled = "CANCELLED"

}







    export function getJsonObj(obj: OntologyEnrichmentJob): object {
        const jsonObj = {...obj, ...{
            








        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyEnrichmentJob): object {
        const jsonObj = {...obj, ...{
            








         }};

        
        
        return jsonObj;
    }
}
