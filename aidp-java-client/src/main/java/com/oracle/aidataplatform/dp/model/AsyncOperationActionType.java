// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;


/**
 * The action type of an async operation.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public enum AsyncOperationActionType implements com.oracle.bmc.http.internal.BmcEnum {
    Unknown("UNKNOWN"),
    CreateCatalog("CREATE_CATALOG"),
    UpdateCatalog("UPDATE_CATALOG"),
    DeleteCatalog("DELETE_CATALOG"),
    TestConnectionCatalog("TEST_CONNECTION_CATALOG"),
    TestAgentMemoryConnection("TEST_AGENT_MEMORY_CONNECTION"),
    CreateUserSchemaInCatalog("CREATE_USER_SCHEMA_IN_CATALOG"),
    CreateSchema("CREATE_SCHEMA"),
    DeleteSchema("DELETE_SCHEMA"),
    CreateTable("CREATE_TABLE"),
    UpdateTable("UPDATE_TABLE"),
    DeleteTable("DELETE_TABLE"),
    CreateColumnMask("CREATE_COLUMN_MASK"),
    UpdateColumnMask("UPDATE_COLUMN_MASK"),
    DeleteColumnMask("DELETE_COLUMN_MASK"),
    ValidateColumnMask("VALIDATE_COLUMN_MASK"),
    CreateVolume("CREATE_VOLUME"),
    DeleteVolume("DELETE_VOLUME"),
    CopyVolumeFile("COPY_VOLUME_FILE"),
    UploadAndExtractZip("UPLOAD_AND_EXTRACT_ZIP"),
    ZipAndDownloadFolder("ZIP_AND_DOWNLOAD_FOLDER"),
    MoveVolumeFile("MOVE_VOLUME_FILE"),
    DeleteVolumeFile("DELETE_VOLUME_FILE"),
    DeleteVolumeFolder("DELETE_VOLUME_FOLDER"),
    LoadModelsInCatalog("LOAD_MODELS_IN_CATALOG"),
    ImportLineage("IMPORT_LINEAGE"),
    DeleteLineageImport("DELETE_LINEAGE_IMPORT"),
    CreateWorkspace("CREATE_WORKSPACE"),
    UpdateWorkspace("UPDATE_WORKSPACE"),
    DeleteWorkspace("DELETE_WORKSPACE"),
    CreateCluster("CREATE_CLUSTER"),
    UpdateCluster("UPDATE_CLUSTER"),
    StartCluster("START_CLUSTER"),
    StopCluster("STOP_CLUSTER"),
    RestartCluster("RESTART_CLUSTER"),
    PatchClusterLibraries("PATCH_CLUSTER_LIBRARIES"),
    DeleteCluster("DELETE_CLUSTER"),
    ManageExtractedEntities("MANAGE_EXTRACTED_ENTITIES"),
    RefreshEntity("REFRESH_ENTITY"),
    DownloadClusterLog("DOWNLOAD_CLUSTER_LOG"),
    MigrateExternalCatalog("MIGRATE_EXTERNAL_CATALOG"),
    UpdateKnowledgeBase("UPDATE_KNOWLEDGE_BASE"),
    DeleteKnowledgeBase("DELETE_KNOWLEDGE_BASE"),
    CreateKnowledgeBase("CREATE_KNOWLEDGE_BASE"),
    DeleteKnowledgeBaseJob("DELETE_KNOWLEDGE_BASE_JOB"),
    CreateKnowledgeBaseJob("CREATE_KNOWLEDGE_BASE_JOB"),
    CreateKnowledgeBaseJobRun("CREATE_KNOWLEDGE_BASE_JOB_RUN"),
    DeployAgent("DEPLOY_AGENT"),
    CreateGitFolder("CREATE_GIT_FOLDER"),
    UpdateGitRepository("UPDATE_GIT_REPOSITORY"),
    CreateBundle("CREATE_BUNDLE"),
    BundleDeploy("BUNDLE_DEPLOY"),
    BundlePublish("BUNDLE_PUBLISH"),
    BundlePurge("BUNDLE_PURGE"),
    BundleSync("BUNDLE_SYNC"),
    MarkAsBundle("MARK_AS_BUNDLE"),
    GitCommitPush("GIT_COMMIT_PUSH"),
    GitCreateBranch("GIT_CREATE_BRANCH"),
    GitCheckoutBranch("GIT_CHECKOUT_BRANCH"),
    GitOperationPull("GIT_OPERATION_PULL"),
    GitOperationMerge("GIT_OPERATION_MERGE"),
    GitOperationRebase("GIT_OPERATION_REBASE"),
    GitOperationReset("GIT_OPERATION_RESET"),
    GitOperationResetState("GIT_OPERATION_RESET_STATE"),
    ActivateModelDeployment("ACTIVATE_MODEL_DEPLOYMENT"),
    DeactivateModelDeployment("DEACTIVATE_MODEL_DEPLOYMENT"),
    RollForwardModelDeployment("ROLL_FORWARD_MODEL_DEPLOYMENT"),
    RollBackModelDeployment("ROLL_BACK_MODEL_DEPLOYMENT"),
    ExportModelDeploymentInferences("EXPORT_MODEL_DEPLOYMENT_INFERENCES"),
    ExportAllModelDeploymentInferences("EXPORT_ALL_MODEL_DEPLOYMENT_INFERENCES"),
    CreatePrivateNetworkProfile("CREATE_PRIVATE_NETWORK_PROFILE"),
    DeletePrivateNetworkProfile("DELETE_PRIVATE_NETWORK_PROFILE"),
    PublishOntology("PUBLISH_ONTOLOGY"),
    UnpublishOntology("UNPUBLISH_ONTOLOGY"),
    CreateOntology("CREATE_ONTOLOGY"),
    UploadOntology("UPLOAD_ONTOLOGY"),
    ImportOntology("IMPORT_ONTOLOGY"),
    DiscoverOntology("DISCOVER_ONTOLOGY"),
    CreateDiscoveryOntology("CREATE_DISCOVERY_ONTOLOGY"),
    ValidateOntology("VALIDATE_ONTOLOGY"),
    

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(AsyncOperationActionType.class);

    private final String value;
    private static java.util.Map<String, AsyncOperationActionType> map;

    static {
        map = new java.util.HashMap<>();
        for (AsyncOperationActionType v : AsyncOperationActionType.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    AsyncOperationActionType(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static AsyncOperationActionType create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn("Received unknown value '{}' for enum 'AsyncOperationActionType', returning UnknownEnumValue", key);
        return UnknownEnumValue;
    }
}
