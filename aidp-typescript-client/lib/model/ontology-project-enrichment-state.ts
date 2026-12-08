// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* DFL enrichment state for the ontology project's schema.
*/
export interface OntologyProjectEnrichmentState {
    /**
    * Timestamp when DFL captured this state, in epoch milliseconds. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'takenAtMs'?: number;
    /**
    * DFL schema identifier.
    */
    'schemaId'?: string;
    /**
    * Number of tables in the enriched schema. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'tablesCount'?: number;
    /**
    * Number of columns in the enriched schema. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'columnsCount'?: number;
    /**
    * Number of relationships in the enriched schema. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'relationshipsCount'?: number;
    /**
    * Number of terms in the enriched schema. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'termsCount'?: number;
    /**
    * Number of contexts in the enriched schema. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'contextsCount'?: number;
    /**
    * Number of summaries in the enriched schema. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'summariesCount'?: number;
    /**
    * Number of examples in the enriched schema. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'examplesCount'?: number;
    /**
    * Number of documents in the enriched schema. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'documentsCount'?: number;
    /**
    * Number of document chunks in the enriched schema. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'docChunksCount'?: number;
    /**
    * DFL pipeline watermark values keyed by pipeline phase.
    */
    'watermarks'?: { [key: string]: number; };
    /**
    * DFL catalog enrichment watermark values keyed by catalog phase.
    */
    'catalogWatermark'?: { [key: string]: boolean; };
    /**
    * Indicates whether a warehouse summary is available.
    */
    'hasWarehouseSummary'?: boolean;
    /**
    * Indicates whether the downstream DFL call succeeded.
    */
    'success'?: boolean;
    /**
    * Downstream error message when the call fails.
    */
    'error'?: string;
    /**
    * Downstream HTTP status code. Note: Numbers greater than Number.MAX_SAFE_INTEGER will result in rounding issues.
    */
    'statusCode'?: number;
    /**
    * Content type of the downstream response.
    */
    'contentType'?: string;

}

export namespace OntologyProjectEnrichmentState {



















    export function getJsonObj(obj: OntologyProjectEnrichmentState): object {
        const jsonObj = {...obj, ...{
            
                'taken_at_ms': obj.takenAtMs,

                'schema_id': obj.schemaId,

                'tables_count': obj.tablesCount,

                'columns_count': obj.columnsCount,

                'relationships_count': obj.relationshipsCount,

                'terms_count': obj.termsCount,

                'contexts_count': obj.contextsCount,

                'summaries_count': obj.summariesCount,

                'examples_count': obj.examplesCount,

                'documents_count': obj.documentsCount,

                'doc_chunks_count': obj.docChunksCount,


                'catalog_watermark': obj.catalogWatermark,

                'has_warehouse_summary': obj.hasWarehouseSummary,



                'status_code': obj.statusCode,

                'content_type': obj.contentType,

        }};

        delete (jsonObj as Partial<OntologyProjectEnrichmentState>).takenAtMs;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).schemaId;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).tablesCount;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).columnsCount;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).relationshipsCount;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).termsCount;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).contextsCount;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).summariesCount;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).examplesCount;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).documentsCount;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).docChunksCount;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).catalogWatermark;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).hasWarehouseSummary;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).statusCode;delete (jsonObj as Partial<OntologyProjectEnrichmentState>).contentType;
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectEnrichmentState): object {
        const jsonObj = {...obj, ...{
            
                'takenAtMs': (obj as any)["taken_at_ms"],

                'schemaId': (obj as any)["schema_id"],

                'tablesCount': (obj as any)["tables_count"],

                'columnsCount': (obj as any)["columns_count"],

                'relationshipsCount': (obj as any)["relationships_count"],

                'termsCount': (obj as any)["terms_count"],

                'contextsCount': (obj as any)["contexts_count"],

                'summariesCount': (obj as any)["summaries_count"],

                'examplesCount': (obj as any)["examples_count"],

                'documentsCount': (obj as any)["documents_count"],

                'docChunksCount': (obj as any)["doc_chunks_count"],


                'catalogWatermark': (obj as any)["catalog_watermark"],

                'hasWarehouseSummary': (obj as any)["has_warehouse_summary"],



                'statusCode': (obj as any)["status_code"],

                'contentType': (obj as any)["content_type"],

         }};

        delete (jsonObj as any)["taken_at_ms"];delete (jsonObj as any)["schema_id"];delete (jsonObj as any)["tables_count"];delete (jsonObj as any)["columns_count"];delete (jsonObj as any)["relationships_count"];delete (jsonObj as any)["terms_count"];delete (jsonObj as any)["contexts_count"];delete (jsonObj as any)["summaries_count"];delete (jsonObj as any)["examples_count"];delete (jsonObj as any)["documents_count"];delete (jsonObj as any)["doc_chunks_count"];delete (jsonObj as any)["catalog_watermark"];delete (jsonObj as any)["has_warehouse_summary"];delete (jsonObj as any)["status_code"];delete (jsonObj as any)["content_type"];
        
        return jsonObj;
    }
}
