// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Partial masking is supported only for strings and defaults to the * character.
* Source NULL remains NULL. An input with length less than or equal to the retained
* count is fully masked. Preserve length applies to the entire masked result.
* 
*/
export interface PartialColumnMaskConfig {
    /**
    * One Unicode character for the hidden string positions; omitted defaults to *.
* Semicolons, control/format characters, and unpaired surrogates are rejected.
* Custom characters are retained by management APIs and require matching
* query-engine support. Responses may omit this field for the default character.
* 
    */
    'maskCharacter'?: string;
    /**
    * The number of characters that remain visible. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'retainedCharacterCount': number;
    /**
    * The side of the value whose characters remain visible.
    */
    'retainPosition': model.ColumnMaskRetainPosition;
    /**
    * Whether the partially masked string preserves the source string length.
    */
    'isLengthPreserved': boolean;

}

export namespace PartialColumnMaskConfig {





    export function getJsonObj(obj: PartialColumnMaskConfig): object {
        const jsonObj = {...obj, ...{
            




        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: PartialColumnMaskConfig): object {
        const jsonObj = {...obj, ...{
            




         }};

        
        
        return jsonObj;
    }
}
