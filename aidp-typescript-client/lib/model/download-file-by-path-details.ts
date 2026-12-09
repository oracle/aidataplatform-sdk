// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* The file path for a direct download or for generating a download PAR.
*/
export interface DownloadFileByPathDetails {
    /**
    * The file path, including Unicode characters. Send normal Unicode, not URL-encoded text.
* CR, LF and NUL are not allowed.
* 
    */
    'path': string;

}

export namespace DownloadFileByPathDetails {


    export function getJsonObj(obj: DownloadFileByPathDetails): object {
        const jsonObj = {...obj, ...{
            

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: DownloadFileByPathDetails): object {
        const jsonObj = {...obj, ...{
            

         }};

        
        
        return jsonObj;
    }
}
