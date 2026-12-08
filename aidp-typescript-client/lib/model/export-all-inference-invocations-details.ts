// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Destination and publish-time window for exporting every correlated inference invocation record. Unlike ExportInferenceInvocationsDetails this applies no filters and accepts a window of up to 179 days.
*/
export interface ExportAllInferenceInvocationsDetails {
    /**
    * Destination JSON file, as /Volumes/<catalog>/<schema>/<volume>/<path>.json. The caller must have write access to the destination volume. If the file already exists it is preserved and the export is written to a non-colliding name instead, unless is_overwrite is true. The path actually written is returned in the aidp-export-destination response header.
    */
    'volumeLocation': string;
    /**
    * Whether an existing destination file may be replaced in place. Defaults to false, in which case the existing file is preserved and _copy is appended before the extension until the name is free; the resolved path is returned in the aidp-export-destination response header. The request is rejected only when the requested name and its first 10 generated alternatives are all taken.
    */
    'isOverwrite'?: boolean;
    /**
    * Start of the exported publish-time window (RFC 3339, inclusive). Defaults to 179 days before timeEnd, but no earlier than 179 days ago. Must be within the last 179 days, and the window must not exceed 179 days; the inference log source rejects any start time 180 days or older. Body timestamps require millisecond precision. Example: 2026-01-01T00:00:00.000Z.
    */
    'timeStart'?: Date;
    /**
    * End of the exported publish-time window (RFC 3339, exclusive). Defaults to the current time. Must not be in the future, and must be within the last 179 days. Body timestamps require millisecond precision. Example: 2026-12-31T00:00:00.000Z.
    */
    'timeEnd'?: Date;

}

export namespace ExportAllInferenceInvocationsDetails {





    export function getJsonObj(obj: ExportAllInferenceInvocationsDetails): object {
        const jsonObj = {...obj, ...{
            
                'volume_location': obj.volumeLocation,

                'is_overwrite': obj.isOverwrite,



        }};

        delete (jsonObj as Partial<ExportAllInferenceInvocationsDetails>).volumeLocation;delete (jsonObj as Partial<ExportAllInferenceInvocationsDetails>).isOverwrite;
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: ExportAllInferenceInvocationsDetails): object {
        const jsonObj = {...obj, ...{
            
                'volumeLocation': (obj as any)["volume_location"],

                'isOverwrite': (obj as any)["is_overwrite"],



         }};

        delete (jsonObj as any)["volume_location"];delete (jsonObj as any)["is_overwrite"];
        
        return jsonObj;
    }
}
