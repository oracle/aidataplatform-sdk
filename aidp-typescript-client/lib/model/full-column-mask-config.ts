// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* FULL masks support strings, TINYINT, SMALLINT, INT, INTEGER, BIGINT, FLOAT,
* DOUBLE, DECIMAL(precision,scale), DATE, TIMESTAMP, TIMESTAMP_NTZ, BOOLEAN and BINARY.
* NUMBER columns use the DECIMAL metadata type with its actual precision and scale.
* Decimal precision must be 1 through 38 and scale must be 0 through precision.
* String columns require isLengthPreserved and use maskCharacter; non-string columns
* forbid isLengthPreserved and use replacementValue. Source NULL remains NULL.
* ARRAY, MAP, STRUCT, nested fields, intervals and pattern masks are not supported.
* Matching query-engine support is required before enabling authoring.
* 
*/
export interface FullColumnMaskConfig {
    /**
    * One Unicode character for string masks; omitted defaults to *.
* Semicolons, control/format characters, and unpaired surrogates are rejected.
* The legacy numeric string \"0\" remains accepted when replacementValue is absent
* or \"0\". This field is not accepted for DATE, TIMESTAMP, TIMESTAMP_NTZ, BOOLEAN or BINARY.
* Responses may omit this field for the default character.
* 
    */
    'maskCharacter'?: string;
    /**
    * Complete literal for non-string FULL masks, supplied as a JSON string.
* Required for BINARY; optional for the other supported types.
* Validated against the authoritative column type before saving; never SQL.
* Omission uses numeric 0 (cast to the target type and decimal scale), DATE
* 1900-01-01, TIMESTAMP 1900-01-01T00:00:00.000000Z, TIMESTAMP_NTZ
* 1900-01-01T00:00:00.000000, or BOOLEAN false.
* Integers must fit their target range. DECIMAL must fit precision and scale
* without rounding. FLOAT and DOUBLE must be finite and must not underflow to zero.
* DATE uses YYYY-MM-DD. TIMESTAMP uses YYYY-MM-DDTHH:mm:ss with an explicit Z
* or numeric offset; TIMESTAMP_NTZ uses the same format without an offset.
* Timestamps allow at most six fractional digits. BOOLEAN accepts true or false.
* BINARY encodes the supplied text as UTF-8 bytes, including empty text; hex and
* base64 are not decoded.
* Empty literals for non-binary types, malformed or out-of-range typed literals,
* and JSON null replacements for BINARY are rejected.
* String masks must use maskCharacter instead. Responses may omit numeric zero.
* 
    */
    'replacementValue'?: string;
    /**
    * Whether the masked string preserves the source string length.
    */
    'isLengthPreserved'?: boolean;

}

export namespace FullColumnMaskConfig {




    export function getJsonObj(obj: FullColumnMaskConfig): object {
        const jsonObj = {...obj, ...{
            



        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: FullColumnMaskConfig): object {
        const jsonObj = {...obj, ...{
            



         }};

        
        
        return jsonObj;
    }
}
