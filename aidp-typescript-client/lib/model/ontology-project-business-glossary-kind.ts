// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * Supported business glossary entry types.
**/
export enum OntologyProjectBusinessGlossaryKind {
    KnowledgeBase = "KNOWLEDGE_BASE",
    File = "FILE"
    
}

export namespace OntologyProjectBusinessGlossaryKind {
    export function getJsonObj(obj: OntologyProjectBusinessGlossaryKind): OntologyProjectBusinessGlossaryKind {
        return obj;
    }
    export function getDeserializedJsonObj(obj: OntologyProjectBusinessGlossaryKind): OntologyProjectBusinessGlossaryKind {
        return obj;
    }
}

