// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Updates project metadata. sourceType cannot be changed after creation.
* 
*/
export interface UpdateOntologyProjectDetails {
    'key'?: string;
    'displayName'?: string;
    'description'?: string;
    'namespace'?: string;
    /**
    * Base URI metadata for ontology files.
    */
    'baseUri'?: string;
    /**
    * Root path for volume-backed ontology project content. Defaults to a workspace-relative path; managed-volume deployments may store this as an OMS managed-volume path.
    */
    'workspaceBasePath'?: string;
    /**
    * Project content source.
    */
    'sourceType'?: model.OntologyProjectSourceType;
    /**
    * Git repository key for git-backed ontology projects.
    */
    'gitRepositoryKey'?: string;
    /**
    * Git branch name for git-backed ontology projects. Changing it through project update
* checks out the requested branch asynchronously in the project's working copy, which must
* be clean and must back no other ontology project (409 otherwise). Poll project GET while
* UPDATING. On success the project is ACTIVE on the new branch. If a step fails after the
* checkout, OMS checks the recorded branch out again and the project returns to its prior
* state on the old branch; if that restore cannot be verified the project is FAILED. An
* update of a FAILED project that names the branch its working copy is on recovers it
* after verification, without a checkout.
* 
    */
    'gitBranchName'?: string;
    /**
    * Workspace-relative Git folder path for git-backed ontology project content.
    */
    'gitFolderPath'?: string;
    'targetConnection'?: model.OntologyPublishTargetConnectionReference;
    /**
    * CREATING and UPDATING are set only by OMS; an update carrying them is rejected.
    */
    'lifecycleState'?: string;

}

export namespace UpdateOntologyProjectDetails {













    export function getJsonObj(obj: UpdateOntologyProjectDetails): object {
        const jsonObj = {...obj, ...{
            










                'targetConnection': obj.targetConnection ?
                
                
                model.OntologyPublishTargetConnectionReference.getJsonObj(obj.targetConnection) : undefined,

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: UpdateOntologyProjectDetails): object {
        const jsonObj = {...obj, ...{
            










                    'targetConnection': obj.targetConnection ?
                
                
                model.OntologyPublishTargetConnectionReference.getDeserializedJsonObj(obj.targetConnection) : undefined,

         }};

        
        
        return jsonObj;
    }
}
