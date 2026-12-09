// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Direct permission grants on an Ontology Manager scope.
*/
export interface OntologyManagerPermissionCollection {
    /**
    * Strongest effective permission for the authenticated caller on this scope, including group, role, inherited, and instance platform administrator access. Workspace administration alone does not grant ontology access. Returned by permission GET operations; omitted by older services. Clients must disable mutations when this value is absent.
    */
    'effectivePermission'?: OntologyManagerPermissionCollection.EffectivePermission;
    'permissions': model.OntologyManagerReadPermissions;
    /**
    * One-based display-name map referenced by each grant's d field. Indices are deterministic only within this response.
    */
    'd': { [key: string]: string; };

}

export namespace OntologyManagerPermissionCollection {

    export enum EffectivePermission {
    
    Read = "READ",
    Use = "USE",
    Manage = "MANAGE",
    Admin = "ADMIN"

}




    export function getJsonObj(obj: OntologyManagerPermissionCollection): object {
        const jsonObj = {...obj, ...{
            

                'permissions': obj.permissions ?
                
                
                model.OntologyManagerReadPermissions.getJsonObj(obj.permissions) : undefined,

        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: OntologyManagerPermissionCollection): object {
        const jsonObj = {...obj, ...{
            

                    'permissions': obj.permissions ?
                
                
                model.OntologyManagerReadPermissions.getDeserializedJsonObj(obj.permissions) : undefined,

         }};

        
        
        return jsonObj;
    }
}
