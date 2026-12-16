// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Manifest metadata and optional new bundle root path.
*/
export interface UpdateBundleDetails {
    /**
    * New bundle metadata name; this does not rename its folder. Use letters, digits and underscores, up to 128 characters.
    */
    'name'?: string;
    /**
    * New bundle description.
    */
    'description'?: string;
    /**
    * Optional complete destination root path, such as /Workspace/shared/demo. The destination must be available; the bundle key stays unchanged.
    */
    'path'?: string;

}

export namespace UpdateBundleDetails {




    export function getJsonObj(obj: UpdateBundleDetails): object {
        const jsonObj = {...obj, ...{
            



        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: UpdateBundleDetails): object {
        const jsonObj = {...obj, ...{
            



         }};

        
        
        return jsonObj;
    }
}
