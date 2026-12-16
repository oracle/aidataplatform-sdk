// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Clones a new, dedicated Git working copy for a project created with copyFromProjectId.
* OMS reserves {@code .ontologies/<key>} for the caller and clones the repository into
* {@code .ontologies/<key>/repo} through the existing Git folder API; the project folder is
* {@code .ontologies/<key>/repo/<key>}. gitRepositoryKey and gitFolderPath are derived, so omit them.
* 
*/
export interface OntologyProjectGitCheckoutDetails {
    /**
    * Git repository URL to clone.
    */
    'gitRepositoryUrl': string;
    /**
    * Existing branch to clone; the new gitBranchName is created from its HEAD.
    */
    'branchName': string;
    /**
    * Key of the caller's stored Git credential used for the clone.
    */
    'credentialKey': string;
    /**
    * Git provider key; defaults to the Git folder API default.
    */
    'gitProviderKey'?: string;

}

export namespace OntologyProjectGitCheckoutDetails {





    export function getJsonObj(obj: OntologyProjectGitCheckoutDetails): object {
        const jsonObj = {...obj, ...{
            




        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectGitCheckoutDetails): object {
        const jsonObj = {...obj, ...{
            




         }};

        
        
        return jsonObj;
    }
}
