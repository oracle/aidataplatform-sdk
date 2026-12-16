// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Search-index build progress for the published ontology of a publish status row. DFL schedules an index import when a publish registers a natural-language binding, and its background crawler rebuilds the index when the deployed ontology changes; this reflects the most recent known state of that work.
*/
export interface OntologyProjectIndexStatusDetails {
    /**
    * Lifecycle of the most recent index build. NOT_SCHEDULED means the publish completed but no index build could be queued; DFL's background crawler schedules one later.
    */
    'lifecycleState'?: OntologyProjectIndexStatusDetails.LifecycleState;
    /**
    * DFL-reported build phase, for example queued, cards, embedding, or publish.
    */
    'phase'?: string;
    /**
    * Progress of the most recent index build as a whole percentage, 0 to 100. A completed build reports 100; absent while the build has not reported a measurable total yet. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'progressPercent'?: number;
    /**
    * When OMS last refreshed this state from DFL.
    */
    'timeUpdated'?: Date;

}

export namespace OntologyProjectIndexStatusDetails {

    export enum LifecycleState {
    
    NotScheduled = "NOT_SCHEDULED",
    Queued = "QUEUED",
    Running = "RUNNING",
    Succeeded = "SUCCEEDED",
    Failed = "FAILED"

}





    export function getJsonObj(obj: OntologyProjectIndexStatusDetails): object {
        const jsonObj = {...obj, ...{
            




        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectIndexStatusDetails): object {
        const jsonObj = {...obj, ...{
            




         }};

        
        
        return jsonObj;
    }
}
