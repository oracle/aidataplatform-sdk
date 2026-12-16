// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Status history row for an ontology project, including publish lifecycle records.
*/
export interface OntologyProjectStatus {
    'statusId': string;
    'projectId': string;
    /**
    * OMS project metadata version captured when publish starts. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'projectVersion': number;
    /**
    * Monotonic publish version for the project. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'publishVersion'?: number;
    /**
    * Version of the published ontology named by publishedOntologyName. Counts only successful deployments of that name within the project, starting at 1. Absent for unpublish and failed or in-progress publish attempts. Returned by the publish history listing. Independent of the deploy target's own graph version, which may restart after an unpublish. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'ontologyVersion'?: number;
    /**
    * Published ontology identity used by the deploy target. Defaults to the project key for older requests.
    */
    'publishedOntologyName'?: string;
    /**
    * Deployment target used for this publish attempt, for example duckdb, oracle, or ATP.
    */
    'deploymentTarget'?: string;
    /**
    * Target deployment connection or catalog reference used for this publish attempt when applicable.
    */
    'deploymentConnection'?: string;
    /**
    * Whether the deployed ontology used DFL's shared storage layout.
    */
    'isDeploymentShared'?: boolean;
    'status': OntologyProjectStatus.Status;
    'comment'?: string;
    'importDetails'?: model.OntologyProjectImportStatusDetails;
    'indexDetails'?: model.OntologyProjectIndexStatusDetails;
    /**
    * JSON-encoded validation report produced by a compiler worker or asynchronous static validation. Legacy text reports are returned unchanged.
    */
    'validationReport'?: string;
    'compiledArtifactRef'?: string;
    'errorMessage'?: string;
    'idempotencyKey'?: string;
    'timeCreated'?: Date;
    'timeUpdated'?: Date;
    /**
    * Actor that invoked this operation, captured per attempt rather than inherited from the project. For unpublish and import rows this is whoever requested that operation. Resolved to a username when the directory lookup succeeds and falling back to the actor OCID when it does not.
    */
    'publishedBy'?: string;

}

export namespace OntologyProjectStatus {










    export enum Status {
    
    Created = "CREATED",
    Updated = "UPDATED",
    Validating = "VALIDATING",
    Validated = "VALIDATED",
    ValidationFailed = "VALIDATION_FAILED",
    Publishing = "PUBLISHING",
    Indexing = "INDEXING",
    Published = "PUBLISHED",
    PublishFailed = "PUBLISH_FAILED",
    Unpublishing = "UNPUBLISHING",
    Unpublished = "UNPUBLISHED",
    UnpublishFailed = "UNPUBLISH_FAILED",
    Importing = "IMPORTING",
    Imported = "IMPORTED",
    ImportFailed = "IMPORT_FAILED",
    Discovering = "DISCOVERING",
    Enriching = "ENRICHING",
    Enriched = "ENRICHED",
    EnrichFailed = "ENRICH_FAILED",
    Archived = "ARCHIVED"

}












    export function getJsonObj(obj: OntologyProjectStatus): object {
        const jsonObj = {...obj, ...{
            











                'importDetails': obj.importDetails ?
                
                
                model.OntologyProjectImportStatusDetails.getJsonObj(obj.importDetails) : undefined,
                'indexDetails': obj.indexDetails ?
                
                
                model.OntologyProjectIndexStatusDetails.getJsonObj(obj.indexDetails) : undefined,







        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectStatus): object {
        const jsonObj = {...obj, ...{
            











                    'importDetails': obj.importDetails ?
                
                
                model.OntologyProjectImportStatusDetails.getDeserializedJsonObj(obj.importDetails) : undefined,
                    'indexDetails': obj.indexDetails ?
                
                
                model.OntologyProjectIndexStatusDetails.getDeserializedJsonObj(obj.indexDetails) : undefined,







         }};

        
        
        return jsonObj;
    }
}
