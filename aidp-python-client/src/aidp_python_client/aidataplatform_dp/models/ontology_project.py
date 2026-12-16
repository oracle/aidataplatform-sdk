# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OntologyProject(object):
    """
    Ontology Manager project metadata.
    """

    #: A constant which can be used with the source_type property of a OntologyProject.
    #: This constant has a value of "VOLUME"
    SOURCE_TYPE_VOLUME = "VOLUME"

    #: A constant which can be used with the source_type property of a OntologyProject.
    #: This constant has a value of "GIT"
    SOURCE_TYPE_GIT = "GIT"

    #: A constant which can be used with the enrichment_status property of a OntologyProject.
    #: This constant has a value of "NOT_STARTED"
    ENRICHMENT_STATUS_NOT_STARTED = "NOT_STARTED"

    #: A constant which can be used with the enrichment_status property of a OntologyProject.
    #: This constant has a value of "ENRICHING"
    ENRICHMENT_STATUS_ENRICHING = "ENRICHING"

    #: A constant which can be used with the enrichment_status property of a OntologyProject.
    #: This constant has a value of "ENRICHED"
    ENRICHMENT_STATUS_ENRICHED = "ENRICHED"

    #: A constant which can be used with the enrichment_status property of a OntologyProject.
    #: This constant has a value of "ENRICH_FAILED"
    ENRICHMENT_STATUS_ENRICH_FAILED = "ENRICH_FAILED"

    def __init__(self, **kwargs):
        """
        Initializes a new OntologyProject object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param id:
            The value to assign to the id property of this OntologyProject.
        :type id: str

        :param workspace_id:
            The value to assign to the workspace_id property of this OntologyProject.
        :type workspace_id: str

        :param key:
            The value to assign to the key property of this OntologyProject.
        :type key: str

        :param display_name:
            The value to assign to the display_name property of this OntologyProject.
        :type display_name: str

        :param description:
            The value to assign to the description property of this OntologyProject.
        :type description: str

        :param namespace:
            The value to assign to the namespace property of this OntologyProject.
        :type namespace: str

        :param creator:
            The value to assign to the creator property of this OntologyProject.
        :type creator: str

        :param ontology_version:
            The value to assign to the ontology_version property of this OntologyProject.
        :type ontology_version: str

        :param base_uri:
            The value to assign to the base_uri property of this OntologyProject.
        :type base_uri: str

        :param default_language:
            The value to assign to the default_language property of this OntologyProject.
        :type default_language: str

        :param workspace_base_path:
            The value to assign to the workspace_base_path property of this OntologyProject.
        :type workspace_base_path: str

        :param source_type:
            The value to assign to the source_type property of this OntologyProject.
            Allowed values for this property are: "VOLUME", "GIT"
        :type source_type: str

        :param git_repository_key:
            The value to assign to the git_repository_key property of this OntologyProject.
        :type git_repository_key: str

        :param git_branch_name:
            The value to assign to the git_branch_name property of this OntologyProject.
        :type git_branch_name: str

        :param git_folder_path:
            The value to assign to the git_folder_path property of this OntologyProject.
        :type git_folder_path: str

        :param target_connection:
            The value to assign to the target_connection property of this OntologyProject.
        :type target_connection: oci.aidataplatform_dp.models.OntologyPublishTargetConnectionReference

        :param lifecycle_state:
            The value to assign to the lifecycle_state property of this OntologyProject.
        :type lifecycle_state: str

        :param status:
            The value to assign to the status property of this OntologyProject.
        :type status: str

        :param enrichment_status:
            The value to assign to the enrichment_status property of this OntologyProject.
            Allowed values for this property are: "NOT_STARTED", "ENRICHING", "ENRICHED", "ENRICH_FAILED"
        :type enrichment_status: str

        :param time_created:
            The value to assign to the time_created property of this OntologyProject.
        :type time_created: datetime

        :param time_updated:
            The value to assign to the time_updated property of this OntologyProject.
        :type time_updated: datetime

        :param updated_by:
            The value to assign to the updated_by property of this OntologyProject.
        :type updated_by: str

        :param time_published:
            The value to assign to the time_published property of this OntologyProject.
        :type time_published: datetime

        :param published_by:
            The value to assign to the published_by property of this OntologyProject.
        :type published_by: str

        :param version:
            The value to assign to the version property of this OntologyProject.
        :type version: int

        :param freeform_tags:
            The value to assign to the freeform_tags property of this OntologyProject.
        :type freeform_tags: dict(str, str)

        :param defined_tags:
            The value to assign to the defined_tags property of this OntologyProject.
        :type defined_tags: dict(str, dict(str, object))

        :param system_tags:
            The value to assign to the system_tags property of this OntologyProject.
        :type system_tags: dict(str, dict(str, object))

        """
        self.swagger_types = {
            'id': 'str',
            'workspace_id': 'str',
            'key': 'str',
            'display_name': 'str',
            'description': 'str',
            'namespace': 'str',
            'creator': 'str',
            'ontology_version': 'str',
            'base_uri': 'str',
            'default_language': 'str',
            'workspace_base_path': 'str',
            'source_type': 'str',
            'git_repository_key': 'str',
            'git_branch_name': 'str',
            'git_folder_path': 'str',
            'target_connection': 'OntologyPublishTargetConnectionReference',
            'lifecycle_state': 'str',
            'status': 'str',
            'enrichment_status': 'str',
            'time_created': 'datetime',
            'time_updated': 'datetime',
            'updated_by': 'str',
            'time_published': 'datetime',
            'published_by': 'str',
            'version': 'int',
            'freeform_tags': 'dict(str, str)',
            'defined_tags': 'dict(str, dict(str, object))',
            'system_tags': 'dict(str, dict(str, object))'
        }
        self.attribute_map = {
            'id': 'id',
            'workspace_id': 'workspaceId',
            'key': 'key',
            'display_name': 'displayName',
            'description': 'description',
            'namespace': 'namespace',
            'creator': 'creator',
            'ontology_version': 'ontologyVersion',
            'base_uri': 'baseUri',
            'default_language': 'defaultLanguage',
            'workspace_base_path': 'workspaceBasePath',
            'source_type': 'sourceType',
            'git_repository_key': 'gitRepositoryKey',
            'git_branch_name': 'gitBranchName',
            'git_folder_path': 'gitFolderPath',
            'target_connection': 'targetConnection',
            'lifecycle_state': 'lifecycleState',
            'status': 'status',
            'enrichment_status': 'enrichmentStatus',
            'time_created': 'timeCreated',
            'time_updated': 'timeUpdated',
            'updated_by': 'updatedBy',
            'time_published': 'timePublished',
            'published_by': 'publishedBy',
            'version': 'version',
            'freeform_tags': 'freeformTags',
            'defined_tags': 'definedTags',
            'system_tags': 'systemTags'
        }
        self._id = None
        self._workspace_id = None
        self._key = None
        self._display_name = None
        self._description = None
        self._namespace = None
        self._creator = None
        self._ontology_version = None
        self._base_uri = None
        self._default_language = None
        self._workspace_base_path = None
        self._source_type = None
        self._git_repository_key = None
        self._git_branch_name = None
        self._git_folder_path = None
        self._target_connection = None
        self._lifecycle_state = None
        self._status = None
        self._enrichment_status = None
        self._time_created = None
        self._time_updated = None
        self._updated_by = None
        self._time_published = None
        self._published_by = None
        self._version = None
        self._freeform_tags = None
        self._defined_tags = None
        self._system_tags = None

    @property
    def id(self):
        """
        **[Required]** Gets the id of this OntologyProject.

        :return: The id of this OntologyProject.
        :rtype: str
        """
        return self._id

    @id.setter
    def id(self, id):
        """
        Sets the id of this OntologyProject.

        :param id: The id of this OntologyProject.
        :type: str
        """
        self._id = id

    @property
    def workspace_id(self):
        """
        **[Required]** Gets the workspace_id of this OntologyProject.

        :return: The workspace_id of this OntologyProject.
        :rtype: str
        """
        return self._workspace_id

    @workspace_id.setter
    def workspace_id(self, workspace_id):
        """
        Sets the workspace_id of this OntologyProject.

        :param workspace_id: The workspace_id of this OntologyProject.
        :type: str
        """
        self._workspace_id = workspace_id

    @property
    def key(self):
        """
        **[Required]** Gets the key of this OntologyProject.

        :return: The key of this OntologyProject.
        :rtype: str
        """
        return self._key

    @key.setter
    def key(self, key):
        """
        Sets the key of this OntologyProject.

        :param key: The key of this OntologyProject.
        :type: str
        """
        self._key = key

    @property
    def display_name(self):
        """
        **[Required]** Gets the display_name of this OntologyProject.

        :return: The display_name of this OntologyProject.
        :rtype: str
        """
        return self._display_name

    @display_name.setter
    def display_name(self, display_name):
        """
        Sets the display_name of this OntologyProject.

        :param display_name: The display_name of this OntologyProject.
        :type: str
        """
        self._display_name = display_name

    @property
    def description(self):
        """
        Gets the description of this OntologyProject.

        :return: The description of this OntologyProject.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this OntologyProject.

        :param description: The description of this OntologyProject.
        :type: str
        """
        self._description = description

    @property
    def namespace(self):
        """
        Gets the namespace of this OntologyProject.

        :return: The namespace of this OntologyProject.
        :rtype: str
        """
        return self._namespace

    @namespace.setter
    def namespace(self, namespace):
        """
        Sets the namespace of this OntologyProject.

        :param namespace: The namespace of this OntologyProject.
        :type: str
        """
        self._namespace = namespace

    @property
    def creator(self):
        """
        Gets the creator of this OntologyProject.
        Creator metadata for the ontology project.


        :return: The creator of this OntologyProject.
        :rtype: str
        """
        return self._creator

    @creator.setter
    def creator(self, creator):
        """
        Sets the creator of this OntologyProject.
        Creator metadata for the ontology project.


        :param creator: The creator of this OntologyProject.
        :type: str
        """
        self._creator = creator

    @property
    def ontology_version(self):
        """
        Gets the ontology_version of this OntologyProject.
        Semantic ontology version metadata for the ontology project.


        :return: The ontology_version of this OntologyProject.
        :rtype: str
        """
        return self._ontology_version

    @ontology_version.setter
    def ontology_version(self, ontology_version):
        """
        Sets the ontology_version of this OntologyProject.
        Semantic ontology version metadata for the ontology project.


        :param ontology_version: The ontology_version of this OntologyProject.
        :type: str
        """
        self._ontology_version = ontology_version

    @property
    def base_uri(self):
        """
        Gets the base_uri of this OntologyProject.
        Base URI metadata for ontology files.


        :return: The base_uri of this OntologyProject.
        :rtype: str
        """
        return self._base_uri

    @base_uri.setter
    def base_uri(self, base_uri):
        """
        Sets the base_uri of this OntologyProject.
        Base URI metadata for ontology files.


        :param base_uri: The base_uri of this OntologyProject.
        :type: str
        """
        self._base_uri = base_uri

    @property
    def default_language(self):
        """
        Gets the default_language of this OntologyProject.
        Default language tag metadata for ontology files.


        :return: The default_language of this OntologyProject.
        :rtype: str
        """
        return self._default_language

    @default_language.setter
    def default_language(self, default_language):
        """
        Sets the default_language of this OntologyProject.
        Default language tag metadata for ontology files.


        :param default_language: The default_language of this OntologyProject.
        :type: str
        """
        self._default_language = default_language

    @property
    def workspace_base_path(self):
        """
        Gets the workspace_base_path of this OntologyProject.
        Root path for volume-backed ontology project content. Defaults to a workspace-relative path; managed-volume deployments may store this as an OMS managed-volume path.


        :return: The workspace_base_path of this OntologyProject.
        :rtype: str
        """
        return self._workspace_base_path

    @workspace_base_path.setter
    def workspace_base_path(self, workspace_base_path):
        """
        Sets the workspace_base_path of this OntologyProject.
        Root path for volume-backed ontology project content. Defaults to a workspace-relative path; managed-volume deployments may store this as an OMS managed-volume path.


        :param workspace_base_path: The workspace_base_path of this OntologyProject.
        :type: str
        """
        self._workspace_base_path = workspace_base_path

    @property
    def source_type(self):
        """
        Gets the source_type of this OntologyProject.
        Project content source. Defaults to VOLUME when omitted.

        Allowed values for this property are: "VOLUME", "GIT"


        :return: The source_type of this OntologyProject.
        :rtype: str
        """
        return self._source_type

    @source_type.setter
    def source_type(self, source_type):
        """
        Sets the source_type of this OntologyProject.
        Project content source. Defaults to VOLUME when omitted.


        :param source_type: The source_type of this OntologyProject.
        :type: str
        """
        allowed_values = ["VOLUME", "GIT"]
        if not value_allowed_none_or_none_sentinel(source_type, allowed_values):
            raise ValueError(
                f"Invalid value for `source_type`, must be None or one of {allowed_values}"
            )
        self._source_type = source_type

    @property
    def git_repository_key(self):
        """
        Gets the git_repository_key of this OntologyProject.
        Git repository key for git-backed ontology projects.


        :return: The git_repository_key of this OntologyProject.
        :rtype: str
        """
        return self._git_repository_key

    @git_repository_key.setter
    def git_repository_key(self, git_repository_key):
        """
        Sets the git_repository_key of this OntologyProject.
        Git repository key for git-backed ontology projects.


        :param git_repository_key: The git_repository_key of this OntologyProject.
        :type: str
        """
        self._git_repository_key = git_repository_key

    @property
    def git_branch_name(self):
        """
        Gets the git_branch_name of this OntologyProject.
        Git branch name for git-backed ontology projects.


        :return: The git_branch_name of this OntologyProject.
        :rtype: str
        """
        return self._git_branch_name

    @git_branch_name.setter
    def git_branch_name(self, git_branch_name):
        """
        Sets the git_branch_name of this OntologyProject.
        Git branch name for git-backed ontology projects.


        :param git_branch_name: The git_branch_name of this OntologyProject.
        :type: str
        """
        self._git_branch_name = git_branch_name

    @property
    def git_folder_path(self):
        """
        Gets the git_folder_path of this OntologyProject.
        Workspace-relative Git folder path for git-backed ontology project content.


        :return: The git_folder_path of this OntologyProject.
        :rtype: str
        """
        return self._git_folder_path

    @git_folder_path.setter
    def git_folder_path(self, git_folder_path):
        """
        Sets the git_folder_path of this OntologyProject.
        Workspace-relative Git folder path for git-backed ontology project content.


        :param git_folder_path: The git_folder_path of this OntologyProject.
        :type: str
        """
        self._git_folder_path = git_folder_path

    @property
    def target_connection(self):
        """
        Gets the target_connection of this OntologyProject.

        :return: The target_connection of this OntologyProject.
        :rtype: oci.aidataplatform_dp.models.OntologyPublishTargetConnectionReference
        """
        return self._target_connection

    @target_connection.setter
    def target_connection(self, target_connection):
        """
        Sets the target_connection of this OntologyProject.

        :param target_connection: The target_connection of this OntologyProject.
        :type: oci.aidataplatform_dp.models.OntologyPublishTargetConnectionReference
        """
        self._target_connection = target_connection

    @property
    def lifecycle_state(self):
        """
        **[Required]** Gets the lifecycle_state of this OntologyProject.
        Project lifecycle state. Volume-backed creates initially return CREATING and transition to ACTIVE or FAILED after asynchronous scaffold creation.


        :return: The lifecycle_state of this OntologyProject.
        :rtype: str
        """
        return self._lifecycle_state

    @lifecycle_state.setter
    def lifecycle_state(self, lifecycle_state):
        """
        Sets the lifecycle_state of this OntologyProject.
        Project lifecycle state. Volume-backed creates initially return CREATING and transition to ACTIVE or FAILED after asynchronous scaffold creation.


        :param lifecycle_state: The lifecycle_state of this OntologyProject.
        :type: str
        """
        self._lifecycle_state = lifecycle_state

    @property
    def status(self):
        """
        Gets the status of this OntologyProject.
        Latest publish or operational status for the project; falls back to lifecycleState when no publish status exists.


        :return: The status of this OntologyProject.
        :rtype: str
        """
        return self._status

    @status.setter
    def status(self, status):
        """
        Sets the status of this OntologyProject.
        Latest publish or operational status for the project; falls back to lifecycleState when no publish status exists.


        :param status: The status of this OntologyProject.
        :type: str
        """
        self._status = status

    @property
    def enrichment_status(self):
        """
        Gets the enrichment_status of this OntologyProject.
        Latest enrichment attempt status, independently of project and publish status. Project list and single-project read responses return NOT_STARTED when no enrichment attempt exists. Active statuses are refreshed asynchronously.

        Allowed values for this property are: "NOT_STARTED", "ENRICHING", "ENRICHED", "ENRICH_FAILED"


        :return: The enrichment_status of this OntologyProject.
        :rtype: str
        """
        return self._enrichment_status

    @enrichment_status.setter
    def enrichment_status(self, enrichment_status):
        """
        Sets the enrichment_status of this OntologyProject.
        Latest enrichment attempt status, independently of project and publish status. Project list and single-project read responses return NOT_STARTED when no enrichment attempt exists. Active statuses are refreshed asynchronously.


        :param enrichment_status: The enrichment_status of this OntologyProject.
        :type: str
        """
        allowed_values = ["NOT_STARTED", "ENRICHING", "ENRICHED", "ENRICH_FAILED"]
        if not value_allowed_none_or_none_sentinel(enrichment_status, allowed_values):
            raise ValueError(
                f"Invalid value for `enrichment_status`, must be None or one of {allowed_values}"
            )
        self._enrichment_status = enrichment_status

    @property
    def time_created(self):
        """
        Gets the time_created of this OntologyProject.

        :return: The time_created of this OntologyProject.
        :rtype: datetime
        """
        return self._time_created

    @time_created.setter
    def time_created(self, time_created):
        """
        Sets the time_created of this OntologyProject.

        :param time_created: The time_created of this OntologyProject.
        :type: datetime
        """
        self._time_created = time_created

    @property
    def time_updated(self):
        """
        Gets the time_updated of this OntologyProject.

        :return: The time_updated of this OntologyProject.
        :rtype: datetime
        """
        return self._time_updated

    @time_updated.setter
    def time_updated(self, time_updated):
        """
        Sets the time_updated of this OntologyProject.

        :param time_updated: The time_updated of this OntologyProject.
        :type: datetime
        """
        self._time_updated = time_updated

    @property
    def updated_by(self):
        """
        Gets the updated_by of this OntologyProject.
        Actor identifier for the most recent project metadata update.


        :return: The updated_by of this OntologyProject.
        :rtype: str
        """
        return self._updated_by

    @updated_by.setter
    def updated_by(self, updated_by):
        """
        Sets the updated_by of this OntologyProject.
        Actor identifier for the most recent project metadata update.


        :param updated_by: The updated_by of this OntologyProject.
        :type: str
        """
        self._updated_by = updated_by

    @property
    def time_published(self):
        """
        Gets the time_published of this OntologyProject.
        Time when the most recent publish request was created for the project.


        :return: The time_published of this OntologyProject.
        :rtype: datetime
        """
        return self._time_published

    @time_published.setter
    def time_published(self, time_published):
        """
        Sets the time_published of this OntologyProject.
        Time when the most recent publish request was created for the project.


        :param time_published: The time_published of this OntologyProject.
        :type: datetime
        """
        self._time_published = time_published

    @property
    def published_by(self):
        """
        Gets the published_by of this OntologyProject.
        Actor identifier for the most recent publish request on the project.


        :return: The published_by of this OntologyProject.
        :rtype: str
        """
        return self._published_by

    @published_by.setter
    def published_by(self, published_by):
        """
        Sets the published_by of this OntologyProject.
        Actor identifier for the most recent publish request on the project.


        :param published_by: The published_by of this OntologyProject.
        :type: str
        """
        self._published_by = published_by

    @property
    def version(self):
        """
        Gets the version of this OntologyProject.

        :return: The version of this OntologyProject.
        :rtype: int
        """
        return self._version

    @version.setter
    def version(self, version):
        """
        Sets the version of this OntologyProject.

        :param version: The version of this OntologyProject.
        :type: int
        """
        self._version = version

    @property
    def freeform_tags(self):
        """
        Gets the freeform_tags of this OntologyProject.

        :return: The freeform_tags of this OntologyProject.
        :rtype: dict(str, str)
        """
        return self._freeform_tags

    @freeform_tags.setter
    def freeform_tags(self, freeform_tags):
        """
        Sets the freeform_tags of this OntologyProject.

        :param freeform_tags: The freeform_tags of this OntologyProject.
        :type: dict(str, str)
        """
        self._freeform_tags = freeform_tags

    @property
    def defined_tags(self):
        """
        Gets the defined_tags of this OntologyProject.

        :return: The defined_tags of this OntologyProject.
        :rtype: dict(str, dict(str, object))
        """
        return self._defined_tags

    @defined_tags.setter
    def defined_tags(self, defined_tags):
        """
        Sets the defined_tags of this OntologyProject.

        :param defined_tags: The defined_tags of this OntologyProject.
        :type: dict(str, dict(str, object))
        """
        self._defined_tags = defined_tags

    @property
    def system_tags(self):
        """
        Gets the system_tags of this OntologyProject.

        :return: The system_tags of this OntologyProject.
        :rtype: dict(str, dict(str, object))
        """
        return self._system_tags

    @system_tags.setter
    def system_tags(self, system_tags):
        """
        Sets the system_tags of this OntologyProject.

        :param system_tags: The system_tags of this OntologyProject.
        :type: dict(str, dict(str, object))
        """
        self._system_tags = system_tags

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
