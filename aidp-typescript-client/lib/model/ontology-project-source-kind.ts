// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * Supported ontology project source types.
**/
export enum OntologyProjectSourceKind {
    CatalogTable = "CATALOG_TABLE",
    CatalogVolume = "CATALOG_VOLUME",
    KnowledgeBase = "KNOWLEDGE_BASE",
    OacCatalog = "OAC_CATALOG",
    File = "FILE",
    KbAiEnrichment = "KB_AI_ENRICHMENT",
    SparkCompute = "SPARK_COMPUTE"
    
}

export namespace OntologyProjectSourceKind {
    export function getJsonObj(obj: OntologyProjectSourceKind): OntologyProjectSourceKind {
        return obj;
    }
    export function getDeserializedJsonObj(obj: OntologyProjectSourceKind): OntologyProjectSourceKind {
        return obj;
    }
}

