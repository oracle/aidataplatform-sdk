// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

import * as model from '../model';
import common = require("oci-common");

/**
 * Type of resources for which the notification is to be sent.
**/
export enum ResourceType {
    Cluster = "CLUSTER",
    AiCompute = "AI_COMPUTE",
    Workspace = "WORKSPACE",
    PrivateNetworkProfile = "PRIVATE_NETWORK_PROFILE",
    Catalog = "CATALOG",
    Schema = "SCHEMA",
    Table = "TABLE",
    Volume = "VOLUME",
    File = "FILE",
    Folder = "FOLDER",
    WorkflowJob = "WORKFLOW_JOB",
    View = "VIEW",
    AgentFlow = "AGENT_FLOW",
    LineageImport = "LINEAGE_IMPORT"
    
}

export namespace ResourceType {
    export function getJsonObj(obj: ResourceType): ResourceType {
        return obj;
    }
    export function getDeserializedJsonObj(obj: ResourceType): ResourceType {
        return obj;
    }
}

