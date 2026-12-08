// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Roles and identity-provider groups whose members may receive the original value.
* Between 1 and 100 entries are required across both lists combined. Roles must be
* visible to the author. ADMIN permission does not implicitly grant unmask access.
* Membership does not grant table access; the caller must independently have SELECT permission.
* 
*/
export interface ColumnMaskAuthorizationCondition {
    /**
    * AIDP role keys whose members may receive the original value. Use the key returned
* by the Role APIs, not the displayName label. Each role must be visible to the author.
* 
    */
    'allowedRoles': Array<string>;
    /**
    * Identity-provider group identifiers whose members may receive the original value.
    */
    'allowedGroups': Array<string>;

}

export namespace ColumnMaskAuthorizationCondition {



    export function getJsonObj(obj: ColumnMaskAuthorizationCondition): object {
        const jsonObj = {...obj, ...{
            


        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: ColumnMaskAuthorizationCondition): object {
        const jsonObj = {...obj, ...{
            


         }};

        
        
        return jsonObj;
    }
}
