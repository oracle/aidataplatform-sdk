// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* A2UI output settings for the Chat Trigger (START_NODE). Enabling requires exactly one Chat Trigger. Changes apply after regeneration and redeployment.
*/
export interface A2uiConfig {
    /**
    * Whether A2UI output is enabled. Omitted or false preserves text output.
    */
    'isEnabled'?: boolean;
    /**
    * A2UI protocol version. Omitted defaults to v0.9, the only supported value. Validated before generation.
    */
    'version'?: string;
    /**
    * Optional interface description, up to 4000 Unicode code points. Null or blank uses the default interface. Preserved when disabled.
    */
    'uiDescription'?: string;

}

export namespace A2uiConfig {




    export function getJsonObj(obj: A2uiConfig): object {
        const jsonObj = {...obj, ...{
            



        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: A2uiConfig): object {
        const jsonObj = {...obj, ...{
            



         }};

        
        
        return jsonObj;
    }
}
