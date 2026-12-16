// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* A bounded ontology read or scratch preview using the authenticated editor caller.
*/
export interface OntologyAssistantToolCallDetails {
    /**
    * Exact tool name from the OMS catalog.
    */
    'name': OntologyAssistantToolCallDetails.Name;
    /**
    * Tool arguments conforming to the catalog inputSchema. No identity or project overrides.
    */
    'arguments'?: any;
    /**
    * Required except when starting context. Pinned by the editor outside model arguments.
    */
    'expectedRevision'?: string;

}

export namespace OntologyAssistantToolCallDetails {

    export enum Name {
    
    GetOntologyContext = "get_ontology_context",
    SearchEntities = "search_entities",
    InspectEntity = "inspect_entity",
    QueryOntology = "query_ontology",
    AnalyzeOntology = "analyze_ontology",
    PrepareChanges = "prepare_changes"

}




    export function getJsonObj(obj: OntologyAssistantToolCallDetails): object {
        const jsonObj = {...obj, ...{
            



        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyAssistantToolCallDetails): object {
        const jsonObj = {...obj, ...{
            



         }};

        
        
        return jsonObj;
    }
}
