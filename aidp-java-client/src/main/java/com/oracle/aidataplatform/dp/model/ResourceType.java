// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * Type of resources for which the notification is to be sent.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum ResourceType implements com.oracle.bmc.http.internal.BmcEnum {
    Cluster("CLUSTER"),
    AiCompute("AI_COMPUTE"),
    Workspace("WORKSPACE"),
    PrivateNetworkProfile("PRIVATE_NETWORK_PROFILE"),
    Catalog("CATALOG"),
    Schema("SCHEMA"),
    Table("TABLE"),
    Volume("VOLUME"),
    File("FILE"),
    Folder("FOLDER"),
    WorkflowJob("WORKFLOW_JOB"),
    View("VIEW"),
    AgentFlow("AGENT_FLOW"),
    LineageImport("LINEAGE_IMPORT"),
    ;

    

    private final String value;
    private static java.util.Map<String, ResourceType> map;

    static {
        map = new java.util.HashMap<>();
        for (ResourceType v : ResourceType.values()) {
                map.put(v.getValue(), v);
            
        }
    }

    ResourceType(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static ResourceType create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        throw new IllegalArgumentException("Invalid ResourceType: " + key);
    }
}
