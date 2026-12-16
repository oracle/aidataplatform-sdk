// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * Supported ontology project source types.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum OntologyProjectSourceKind implements com.oracle.bmc.http.internal.BmcEnum {
    CatalogTable("CATALOG_TABLE"),
    CatalogVolume("CATALOG_VOLUME"),
    KnowledgeBase("KNOWLEDGE_BASE"),
    OacCatalog("OAC_CATALOG"),
    File("FILE"),
    KbAiEnrichment("KB_AI_ENRICHMENT"),
    SparkCompute("SPARK_COMPUTE"),
    ;

    

    private final String value;
    private static java.util.Map<String, OntologyProjectSourceKind> map;

    static {
        map = new java.util.HashMap<>();
        for (OntologyProjectSourceKind v : OntologyProjectSourceKind.values()) {
                map.put(v.getValue(), v);
            
        }
    }

    OntologyProjectSourceKind(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static OntologyProjectSourceKind create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        throw new IllegalArgumentException("Invalid OntologyProjectSourceKind: " + key);
    }
}
