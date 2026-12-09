// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");


/**
* Selects a resource by stable identifier. Selectors are combined with OR.
* Supported parent resource types are WORKSPACE, CATALOG and PRIVATE_NETWORK_PROFILE. LINEAGE_IMPORT selects all
* lineage import/deletion notifications addressed to the rule owner within this AIDP.
* LINEAGE_IMPORT requires a USER RESOURCE rule, must be the only selector, and forbids
* workspaceKey, resourceKey, subresource fields and duration thresholds. Its triggers
* are IMPORT_LINEAGE and DELETE_LINEAGE_IMPORT. For WORKSPACE and CATALOG, resourceKey is required,
* except that a WORKSPACE selector may omit it when the rule has workspaceKey; it then
* selects that workspace. A USER RESOURCE rule for CREATE_WORKSPACE or CREATE_CATALOG may omit
* the parent key to select the owner's creation events, including future resources. This
* requires workspace CREATE or catalog CREATECATALOG permission respectively, and no workspace,
* child selectors or duration threshold. PRIVATE_NETWORK_PROFILE requires instance-admin access
* and a RESOURCE rule without workspace, child selectors or duration threshold. Its key may be
* omitted only for USER rules whose triggers are all CREATE_PRIVATE_NETWORK_PROFILE;
* DELETE_PRIVATE_NETWORK_PROFILE requires an explicit profile key.
* AGENT_FLOW, JOB (or WORKFLOW_JOB), CLUSTER and FOLDER are selected as subresource types
* under WORKSPACE. SCHEMA, TABLE and VOLUME are selected under CATALOG. FOLDER also selects
* folders inside catalog volumes. Workspace FOLDER keys use relative paths such as
* Shared/example1. Catalog FOLDER keys use schema.volume.relative/path, with resourceKey
* identifying the catalog. Only the first two dots separate schema and volume; remaining
* dots belong to the folder path. Folder selections include descendants at slash boundaries and
* reject absolute paths and traversal segments. A CATALOG VOLUME selection may use
* schema.volume to distinguish volumes in different schemas and includes folder operations
* within that volume. These children cannot be selected as parent resource types.
* Names are not identifiers.
* Subresource fields restrict the match to children of the selected resource.
* subResourceKeys requires subResourceType and resourceKey; subResourceType alone
* selects all children of that type under resourceKey.
* 
*/
export interface NotificationRuleResourceSelector {
    /**
    * Parent resource category: WORKSPACE, CATALOG or PRIVATE_NETWORK_PROFILE. WORKSPACE and CATALOG support child filters. LINEAGE_IMPORT retains its owner-scoped instance selection described above.
    */
    'resourceType': string;
    /**
    * Stable parent resource identifier in the authorized data lake. A WORKSPACE selector may omit this key to use the rule workspaceKey; an explicit key must match it. Keyless USER RESOURCE creation rules follow this selector's permission and scope requirements. Must be absent for LINEAGE_IMPORT.
    */
    'resourceKey'?: string;
    /**
    * Current name of the selected workspace or catalog resolved by the server for responses. Null or omitted when deleted, inaccessible, or unavailable. Not required on create or update, never persisted, and not used for matching. Names of resources selected through subresource filters are not returned.
    */
    'resourceName'?: string;
    /**
    * Child resource category, such as AGENT_FLOW, JOB, CLUSTER or FOLDER under WORKSPACE, or SCHEMA, TABLE, VOLUME or FOLDER under CATALOG. Requires resourceKey. Catalog folders are scoped through the schema and volume in subResourceKeys.
    */
    'subResourceType'?: string;
    /**
    * Stable identifiers of selected sub-resources, such as job keys, cluster keys, or table keys;
* names are not identifiers. Workspace folders use relative/path. Catalog folders use
* schema.volume.relative/path; catalog volumes may use schema.volume. Compute SYSTEM rules require explicitly selected CLUSTER keys
* under WORKSPACE. Enabled Compute SYSTEM rules support at most 10 distinct clusters across all selectors. Other rules may omit this list to match all children of subResourceType,
* including children created later.
* 
    */
    'subResourceKeys'?: Array<string>;

}

export namespace NotificationRuleResourceSelector {






    export function getJsonObj(obj: NotificationRuleResourceSelector): object {
        const jsonObj = {...obj, ...{
            





        }};

        
        
        return jsonObj;
    }
    ;
    export function getDeserializedJsonObj(obj: NotificationRuleResourceSelector): object {
        const jsonObj = {...obj, ...{
            





         }};

        
        
        return jsonObj;
    }
}
