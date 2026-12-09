# Change Log
All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](http://keepachangelog.com/).

## [5.2.0] - 2026-12-08

### Added

- Support for `CreateColumnMask` in the Schema service. Create a column mask.
- Support for `CreateNotificationDestination` in the Notifications service. Create a notification destination.
- Support for `CreateNotificationRule` in the Notifications service.
- Support for `DeleteBundle` in the Bundle service. (Preview) Delete a bundle by key.
- Support for `DeleteColumnMask` in the Schema service. Delete a column mask.
- Support for `DeleteLineageImport` in the Data Lineage service. (Preview)
- Support for `DeleteNotificationDestination` in the Notifications service. Delete an unreferenced notification destination.
- Support for `DeleteNotificationRule` in the Notifications service.
- Support for `DownloadFileByPath` in the Volume service. Download file from volume.
- Support for `DownloadFileWithParByPath` in the Volume service. Download a file to Volume by generating par.
- Support for `DownloadWorkspaceObjectWithParByPath` in the Workspace Object service. Download a workspace file by generating PAR.
- Support for `ExportAllModelDeploymentInferences` in the ML Ops service. (Preview) Export all model deployment inferences to a Volume.
- Support for `GetBundlePublishStatus` in the Bundle service. (Preview) Get bundle publish status by key.
- Support for `GetBundle` in the Bundle service. (Preview) Get a bundle by key.
- Support for `GetColumnMaskByColumnName` in the Schema service. Get a column mask.
- Support for `GetLineageImport` in the Data Lineage service. (Preview)
- Support for `GetNotificationDestination` in the Notifications service. Get a notification destination.
- Support for `GetNotificationRule` in the Notifications service.
- Support for `ImportLineage` in the Data Lineage service. (Preview)
- Support for `ListBundles` in the Bundle service. (Preview) List visible bundles in a workspace.
- Support for `ListColumnMasks` in the Schema service.
- Support for `ListLineageImportLogs` in the Data Lineage service. (Preview)
- Support for `ListLineageImportRunEvents` in the Data Lineage service. (Preview) List imported run events.
- Support for `ListLineageImports` in the Data Lineage service. (Preview)
- Support for `ListNotificationDestinations` in the Notifications service. List visible notification destinations.
- Support for `ListNotificationRules` in the Notifications service.
- Support for `PublishBundle` in the Bundle service. (Preview) Publish a bundle by key.
- Support for `UpdateBundle` in the Bundle service. (Preview) Update a bundle by key.
- Support for `UpdateColumnMask` in the Schema service. Update a column mask.
- Support for `UpdateNotificationDestination` in the Notifications service. Update a notification destination.
- Support for `UpdateNotificationRule` in the Notifications service.
- Support for `UploadFileWithParByPath` in the Volume service. Upload a file to volume by generating PAR.
- Support for `UploadWorkspaceObjectWithParByPath` in the Workspace Object service. Upload a workspace file by generating PAR.
- Support for `ValidateColumnMask` in the Schema service. Validate a column mask.

### Changed

- The Bundle service now uses a stable `bundleKey` to identify bundles across package management and publishing APIs.
- The method `PurgeBundle` in the Bundle service changed: (Preview) Purge a bundle by key.
  - Added: response code: `412`.
  - **Breaking:** Removed: request fields: `body:PurgeBundleDetails`.
  - **Breaking:** Changed: API endpoint changed from `.../bundles/actions/purge` to `.../bundles/{bundleKey}/actions/purge`.
- The method `SyncBundle` in the Bundle service changed: (Preview) Sync a bundle by key.
  - Added: response code: `412`.
  - **Breaking:** Removed: request fields: `body:SyncBundleDetails`.
  - **Breaking:** Changed: API endpoint changed from `.../bundles/actions/sync` to `.../bundles/{bundleKey}/actions/sync`.
- The method `RetrievePar` in the Schema service changed: Retrieve PAR for created entities.
  - Added: response code: `503`.

### Deprecated

- The method `CreateBundleAction` in the Bundle service is deprecated. Use `CreateBundle` instead.
- The method `DeployBundleAction` in the Bundle service is deprecated. Use `PublishBundle` instead.
- The method `FetchBundleDeploymentStatusAction` in the Bundle service is deprecated. Use `GetBundlePublishStatus` instead.
- The method `FetchBundlePublishStatusAction` in the Bundle service is deprecated. Use `GetBundlePublishStatus` instead.
- The method `PublishBundleAction` in the Bundle service is deprecated. Use `PublishBundle` instead.
- The method `PurgeBundleAction` in the Bundle service is deprecated. Use `PurgeBundle` instead.
- The method `SyncBundleAction` in the Bundle service is deprecated. Use `SyncBundle` instead.

### Removed

- **Breaking:** The (Deprecated) method `DeployBundle` was removed from the Bundle service. Use `PublishBundle` instead.
- **Breaking:** The (Preview) method `ExportLineage` was removed from the Data Lineage service.
- **Breaking:** The (Deprecated) method `FetchBundleDeploymentStatus` was removed from the Bundle service. Use `GetBundlePublishStatus` instead.

## [5.1.1] - 2026-10-22

### Added

- Support for `CreatePrivateNetworkProfile` in the Private Network Profile service. Create a private network profile.
- Support for `DeletePrivateNetworkProfile` in the Private Network Profile service. Delete a private network profile.
- Support for `ExportModelDeploymentInferences` in the ML Ops service. (Preview) Export model deployment inferences to a Volume.
- Support for `GetDeploymentLog` in the ML Ops service. (Preview) Get one deployment log event.
- Support for `GetModelDeploymentInferenceDetails` in the ML Ops service. (Preview) Get model deployment inference details.
- Support for `GetModelDeploymentInferenceSummary` in the ML Ops service. (Preview) Get model deployment inference summary.
- Support for `GetPrivateNetworkProfile` in the Private Network Profile service. Get a private network profile.
- Support for `ListPrivateNetworkProfiles` in the Private Network Profile service.
- Support for `ListRegisteredModelPermissions` in the ML Ops service. (Preview) List registered model permissions.
- Support for `ManageRegisteredModelPermission` in the ML Ops service. (Preview) Manage registered model permission.
- Support for `SearchDeploymentLogs` in the ML Ops service. (Preview) Search deployment lifecycle logs.
- Support for `SearchModelDeploymentInferences` in the ML Ops service. (Preview) Search model deployment inferences.
- Support for `UpdatePrivateNetworkProfile` in the Private Network Profile service. Update a private network profile.

### Changed

- Added response code `403` for `ValidateAgent` in the Agent service.

### Fixed

- Fixed the documented `UpdateGitRepository` response code from `204` to `202`. Service behavior is unchanged.

## [5.0.0] - 2026-09-25

### Added

- Support for `ActivateModelDeployment` in the ML Ops service. (Preview) Activate a model deployment.
- Support for `CancelAsyncOperation` in the Async Operations service. Cancel an asynchronous operation.
- Support for `CreateModelDeployment` in the ML Ops service. (Preview) Create a model deployment.
- Support for `DeactivateModelDeployment` in the ML Ops service. (Preview) Deactivate a model deployment.
- Support for `DeleteModelDeployment` in the ML Ops service. (Preview) Delete a model deployment.
- Support for `GetModelDeploymentActivity` in the ML Ops service. (Preview) Get model deployment activity details.
- Support for `GetModelDeploymentContract` in the ML Ops service. (Preview) Get a model deployment contract.
- Support for `GetModelDeployment` in the ML Ops service. (Preview) Get a model deployment.
- Support for `GetRegisteredModelSummary` in the ML Ops service. (Preview) Get a registered-model summary.
- Support for `ListModelDeploymentActivities` in the ML Ops service. (Preview) List model deployment activities.
- Support for `RollBackModelDeployment` in the ML Ops service. (Preview) Roll a model deployment back.
- Support for `RollForwardModelDeployment` in the ML Ops service. (Preview) Roll a model deployment forward.
- Support for `SearchModelDeployments` in the ML Ops service. (Preview) Search model deployments.
- Support for `UpdateModelDeploymentTags` in the ML Ops service. (Preview) Update model deployment tags.
- Support for `UpdateModelDeployment` in the ML Ops service. (Preview) Update a model deployment.

## [4.2.1] - 2026-09-07

### Added

- Support for `CloneCompute` in the Cluster service. Clone Spark Compute.
- Support for `ExportComputeConfiguration` in the Cluster service. Export selected Compute configuration.
- Support for `FetchBundlePublishStatusAction` in the Bundle service. (Preview) Returns bundle publish status.
- Support for `GetComputeConfiguration` in the Cluster service. Get selectable Compute configuration.
- Support for `ImportComputeConfiguration` in the Cluster service.
- Support for `ListTaskRunRetries` in the Workflow service. List task run retry details.
- Support for `PublishBundleAction` in the Bundle service. (Preview) Publish all bundle resources.
- Support for `SearchMavenPackages` in the Cluster service.
- Support for `UploadAndExtractVolumeZip` in the Volume service. Upload and extract a volume ZIP file.
- Support for `UploadAndExtractWorkspaceZip` in the Workspace Object service. Upload and extract a workspace ZIP file.
- Support for `ZipAndDownloadVolumeFolder` in the Volume service. Zip and download a volume folder.
- Support for `ZipAndDownloadWorkspaceFolder` in the Workspace Object service. Zip and download a workspace folder.

## [4.1.1] - 2026-08-31

### Changed

- **Breaking:** Semantic Catalog was renamed to Data Lineage.

## [4.1.0] - 2026-08-07

### Added

- Support for `ExportLineage` in the Semantic Catalog service. (Preview) Export lineage for an anchor node as CSV.
- Support for `FetchEntityLineage` in the Semantic Catalog service. (Preview) Returns lineage for a given entity object.

## [2.0.1] - 2026-07-14

### Added

- Support for `CopyAgent` in the Agent service. Copy an Agent.
- Support for `CreateAgent` in the Agent service. Create an Agent.
- Support for `CreateBundleAction` in the Bundle service. (Preview) Create a bundle.
- Support for `DeleteAgentDeployment` in the Agent service. Delete an Agent Deployment.
- Support for `DeleteAgentSession` in the Agent service. Delete an Agent Session.
- Support for `DeleteAgent` in the Agent service. Delete an Agent.
- Support for `DeployAgent` in the Agent service. Deploy an Agent.
- Support for `DeployBundleAction` in the Bundle service. (Preview) Deploy all bundle resources.
- Support for `FetchBundleDeploymentStatusAction` in the Bundle service. (Preview) Returns the latest known deployment summary for a bundle.
- Support for `GetAgentDeployment` in the Agent service. Get Agent deployment details.
- Support for `GetAgentSessionTrace` in the Agent service. Get Agent Session trace for a given message key.
- Support for `GetAgentSession` in the Agent service. Get Agent Session details.
- Support for `GetAgent` in the Agent service. Get Agent details.
- Support for `ListAgentDeployments` in the Agent service. List all deployments of an Agent.
- Support for `ListAgentPermissions` in the Agent service. Get Agent permissions.
- Support for `ListAgentSessionChatHistories` in the Agent service. Get Agent Session chat messages.
- Support for `ListAgentSessions` in the Agent service. List all test sessions of an agent.
- Support for `ListAgents` in the Agent service. Get Agents in schema.
- Support for `ManageAgentPermission` in the Agent service. Update Agent permissions.
- Support for `PreviewAgentAgentCard` in the Agent service. Preview agent card.
- Support for `PurgeBundleAction` in the Bundle service. (Preview) Destroy all deployed bundle resources.
- Support for `QueryReplicaIds` in the Cluster service. Query compute replica identifiers from metrics data.
- Support for `RedeployAgentByKey` in the Agent service. Redeploy an Agent.
- Support for `SyncBundleAction` in the Bundle service. (Preview) Sync bundle artifacts and descriptors.
- Support for `UpdateAgentDeploymentMetadata` in the Agent service. Update agent card details.
- Support for `UpdateAgent` in the Agent service. Update an Agent.
- Support for `ValidateAgent` in the Agent service. Validate Agent diagram.

### Changed

- The method `CheckoutBranch` in the Git service changed: (Preview) Check out a Git branch.
    - Added: response code: `200`
    - Removed: response code: `202`
- The method `CommitPushGitRepository` in the Git service changed: (Preview) Commit and push Git changes.
    - Added: response code: `204`
    - Removed: response code: `202`
- The method `CreateGitBranch` in the Git service changed: (Preview) Create a Git branch.
    - Added: response code: `200`
    - Removed: response code: `202`
- The method `CreateGitFolder` in the Workspace service changed: Creates a git folder in the workspace.
    - Added: response code: `200`
    - Removed: response code: `202`
- The method `MergeGitRepository` in the Git service changed: (Preview) Merge Git branch.
    - Added: response code: `204`
    - Removed: response code: `202`
- The method `PullGitRepository` in the Git service changed: (Preview) Pull Git changes.
    - Added: response code: `204`
    - Removed: response code: `202`
- The method `RebaseGitRepository` in the Git service changed: (Preview) Rebase Git branch.
    - Added: response code: `204`
    - Removed: response code: `202`
- The method `ResetGitFolderState` in the Git service changed: (Preview) Reset workspace Git state.
    - Added: response code: `204`
    - Removed: response code: `202`
- The method `ResetGitRepository` in the Git service changed: (Preview) Reset Git branch.
    - Added: response code: `204`
    - Removed: response code: `202`
- The method `UpdateGitRepository` in the Git service changed: (Preview) Update Git repository metadata.
    - Added: response code: `204`
    - Removed: response code: `202`

## [1.0.2] - 2026-06-24

### Added

- Initial Release
- Added AI Dataplatform SDK and CLI

## [1.0.1] - 2026-06-11

### Added

- Initial Release
- Added AI Dataplatform SDK and CLI

## [1.0.0] - 2026-06-05

### Added

- Initial Release
- Added AI Dataplatform SDK and CLI
