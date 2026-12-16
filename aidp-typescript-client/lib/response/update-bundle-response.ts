// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

export interface UpdateBundleResponse {
    /**
     * Unique Oracle-assigned identifier for the request. If you need to contact
* Oracle about a particular request, please provide the request ID.
* 
     */
    'opcRequestId': string;
    /**
     * Opaque response tag. Bundle APIs do not accept If-Match, and this tag does not version edits to package files.
     */
    'etag': string;
    /**
     * The returned model.Bundle instance.
     */
    'bundle': model.Bundle;

}
