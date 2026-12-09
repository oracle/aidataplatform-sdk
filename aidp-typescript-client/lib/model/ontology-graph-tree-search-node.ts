// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Lazy-loaded ontology tree node.
*/
export interface OntologyGraphTreeSearchNode {
    /**
    * Stable node identifier used as parentUid on expansion requests. Restriction rows share the class and restriction identifier across distinct targets; combine uid and target to distinguish expanded rows.
    */
    'uid': string;
    /**
    * Parent node UID, or null for root ontology nodes.
    */
    'parentUid'?: string;
    /**
    * Node type. Supported values include ontology, class, subclass, relationship, property, constraint, and annotation.
    */
    'type': string;
    'name': string;
    'displayName': string;
    /**
    * Resolved target as a compact IRI, with full IRI fallback, or Turtle literal. Absent when unresolved.
    */
    'target'?: string;
    /**
    * Restriction rows have subtype restriction; absent for other rows.
    */
    'subtype'?: string;
    'hasChildren': boolean;
    /**
    * Root-to-item context path for this tree node.
    */
    'contextPath': Array<model.OntologyGraphTreeContextPathItem>;

}

export namespace OntologyGraphTreeSearchNode {










    export function getJsonObj(obj: OntologyGraphTreeSearchNode): object {
        const jsonObj = {...obj, ...{
            








                'contextPath': obj.contextPath ?
                
                obj.contextPath.map((item)=>{return model.OntologyGraphTreeContextPathItem.getJsonObj(item)})
                
                 : undefined,
        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyGraphTreeSearchNode): object {
        const jsonObj = {...obj, ...{
            








                    'contextPath': obj.contextPath ?
                
                obj.contextPath.map((item)=>{return model.OntologyGraphTreeContextPathItem.getDeserializedJsonObj(item)})
                
                 : undefined,
         }};

        
        
        return jsonObj;
    }
}
