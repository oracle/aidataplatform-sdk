# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class ResourcePath(object):
    """
    Represents the full hierarchical path of a resource, including its type, name, and any child resource. e.g.: {'resourceType': 'WORKSPACE', 'resourceName': 'workspace1', 'childPath': {'resourceType': 'CLUSTER', 'resourceName': 'cluster1', 'childPath': null}
    """

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "CLUSTER"
    RESOURCE_TYPE_CLUSTER = "CLUSTER"

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "AI_COMPUTE"
    RESOURCE_TYPE_AI_COMPUTE = "AI_COMPUTE"

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "WORKSPACE"
    RESOURCE_TYPE_WORKSPACE = "WORKSPACE"

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "PRIVATE_NETWORK_PROFILE"
    RESOURCE_TYPE_PRIVATE_NETWORK_PROFILE = "PRIVATE_NETWORK_PROFILE"

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "CATALOG"
    RESOURCE_TYPE_CATALOG = "CATALOG"

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "SCHEMA"
    RESOURCE_TYPE_SCHEMA = "SCHEMA"

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "TABLE"
    RESOURCE_TYPE_TABLE = "TABLE"

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "VOLUME"
    RESOURCE_TYPE_VOLUME = "VOLUME"

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "FILE"
    RESOURCE_TYPE_FILE = "FILE"

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "FOLDER"
    RESOURCE_TYPE_FOLDER = "FOLDER"

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "WORKFLOW_JOB"
    RESOURCE_TYPE_WORKFLOW_JOB = "WORKFLOW_JOB"

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "VIEW"
    RESOURCE_TYPE_VIEW = "VIEW"

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "AGENT_FLOW"
    RESOURCE_TYPE_AGENT_FLOW = "AGENT_FLOW"

    #: A constant which can be used with the resource_type property of a ResourcePath.
    #: This constant has a value of "LINEAGE_IMPORT"
    RESOURCE_TYPE_LINEAGE_IMPORT = "LINEAGE_IMPORT"

    def __init__(self, **kwargs):
        """
        Initializes a new ResourcePath object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param resource_type:
            The value to assign to the resource_type property of this ResourcePath.
            Allowed values for this property are: "CLUSTER", "AI_COMPUTE", "WORKSPACE", "PRIVATE_NETWORK_PROFILE", "CATALOG", "SCHEMA", "TABLE", "VOLUME", "FILE", "FOLDER", "WORKFLOW_JOB", "VIEW", "AGENT_FLOW", "LINEAGE_IMPORT"
        :type resource_type: str

        :param resource_name:
            The value to assign to the resource_name property of this ResourcePath.
        :type resource_name: str

        :param child_path:
            The value to assign to the child_path property of this ResourcePath.
        :type child_path: oci.aidataplatform_dp.models.ResourcePath

        """
        self.swagger_types = {
            'resource_type': 'str',
            'resource_name': 'str',
            'child_path': 'ResourcePath'
        }
        self.attribute_map = {
            'resource_type': 'resourceType',
            'resource_name': 'resourceName',
            'child_path': 'childPath'
        }
        self._resource_type = None
        self._resource_name = None
        self._child_path = None

    @property
    def resource_type(self):
        """
        **[Required]** Gets the resource_type of this ResourcePath.
        The type of the resource (e.g., WORKSPACE, CLUSTER, etc.).

        Allowed values for this property are: "CLUSTER", "AI_COMPUTE", "WORKSPACE", "PRIVATE_NETWORK_PROFILE", "CATALOG", "SCHEMA", "TABLE", "VOLUME", "FILE", "FOLDER", "WORKFLOW_JOB", "VIEW", "AGENT_FLOW", "LINEAGE_IMPORT"


        :return: The resource_type of this ResourcePath.
        :rtype: str
        """
        return self._resource_type

    @resource_type.setter
    def resource_type(self, resource_type):
        """
        Sets the resource_type of this ResourcePath.
        The type of the resource (e.g., WORKSPACE, CLUSTER, etc.).


        :param resource_type: The resource_type of this ResourcePath.
        :type: str
        """
        allowed_values = ["CLUSTER", "AI_COMPUTE", "WORKSPACE", "PRIVATE_NETWORK_PROFILE", "CATALOG", "SCHEMA", "TABLE", "VOLUME", "FILE", "FOLDER", "WORKFLOW_JOB", "VIEW", "AGENT_FLOW", "LINEAGE_IMPORT"]
        if not value_allowed_none_or_none_sentinel(resource_type, allowed_values):
            raise ValueError(
                f"Invalid value for `resource_type`, must be None or one of {allowed_values}"
            )
        self._resource_type = resource_type

    @property
    def resource_name(self):
        """
        **[Required]** Gets the resource_name of this ResourcePath.
        The name of the resource (e.g., workspace1, cluster1).


        :return: The resource_name of this ResourcePath.
        :rtype: str
        """
        return self._resource_name

    @resource_name.setter
    def resource_name(self, resource_name):
        """
        Sets the resource_name of this ResourcePath.
        The name of the resource (e.g., workspace1, cluster1).


        :param resource_name: The resource_name of this ResourcePath.
        :type: str
        """
        self._resource_name = resource_name

    @property
    def child_path(self):
        """
        Gets the child_path of this ResourcePath.

        :return: The child_path of this ResourcePath.
        :rtype: oci.aidataplatform_dp.models.ResourcePath
        """
        return self._child_path

    @child_path.setter
    def child_path(self, child_path):
        """
        Sets the child_path of this ResourcePath.

        :param child_path: The child_path of this ResourcePath.
        :type: oci.aidataplatform_dp.models.ResourcePath
        """
        self._child_path = child_path

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
