// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* One configured ontology project source.
*/
export interface OntologyProjectSource {
    /**
    * Type of project source.
    */
    'kind': model.OntologyProjectSourceKind;
    /**
    * Kind-specific configuration. KB_AI_ENRICHMENT configures project-wide KB AI processing; it is not a data source. When KNOWLEDGE_BASE sources are present, initial and repeat enrichment apply its credential before KB registration and submission. Compartment and staging settings are applied together only when both are supplied, using vision, document, media and speech services. Failed settings calls stop enrichment. Saving the source document does not call DFL. At most one entry is allowed per project. config.key is a required nonblank AI credential reference (plain or credstore:-qualified, with a nonempty key); compartmentOcid and stagingBucketUri are optional nonblank strings. Other config fields are rejected. It does not count as a usable enrichment or discovery source. SPARK_COMPUTE sets the Spark cluster used for enrichment; config.key is the cluster id. It is not a data source. CATALOG_TABLE requires key (the DFL catalog) and a nonempty selection.include array with schema.table or schema.* entries; each entry becomes one DFL enrichment table, with * passed as the table wildcard. For enrichment, selection.exclude, selection.limit, profiling, and catalogType are ignored. CATALOG_VOLUME requires key (a volume key); optional mode is BUILD_FROM_SCRATCH (default), ENRICH, or DISCOVER, and optional selection.include and selection.exclude contain volume-relative paths or globs. Saving this source does not start discovery or enrichment. OAC_CATALOG requires key and a nonempty selection.include array with subjectArea.table or subjectArea.* entries. OMS uses the agent id as the DFL enrichment catalog and ignores key, selection.exclude, and selection.limit for enrichment. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// sources. OMS registers the source with DFL using a 300 second polling interval and passes its source id to enrichment. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.
    */
    'config': any;

}

export namespace OntologyProjectSource {



    export function getJsonObj(obj: OntologyProjectSource): object {
        const jsonObj = {...obj, ...{
            


        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyProjectSource): object {
        const jsonObj = {...obj, ...{
            


         }};

        
        
        return jsonObj;
    }
}
