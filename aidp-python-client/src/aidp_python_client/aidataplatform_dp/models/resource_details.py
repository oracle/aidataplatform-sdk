# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class ResourceDetails(object):
    """
    Details of the resource associated with the notification.
    """

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "CLUSTER"
    RESOURCE_TYPE_CLUSTER = "CLUSTER"

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "AI_COMPUTE"
    RESOURCE_TYPE_AI_COMPUTE = "AI_COMPUTE"

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "WORKSPACE"
    RESOURCE_TYPE_WORKSPACE = "WORKSPACE"

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "PRIVATE_NETWORK_PROFILE"
    RESOURCE_TYPE_PRIVATE_NETWORK_PROFILE = "PRIVATE_NETWORK_PROFILE"

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "CATALOG"
    RESOURCE_TYPE_CATALOG = "CATALOG"

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "SCHEMA"
    RESOURCE_TYPE_SCHEMA = "SCHEMA"

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "TABLE"
    RESOURCE_TYPE_TABLE = "TABLE"

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "VOLUME"
    RESOURCE_TYPE_VOLUME = "VOLUME"

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "FILE"
    RESOURCE_TYPE_FILE = "FILE"

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "FOLDER"
    RESOURCE_TYPE_FOLDER = "FOLDER"

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "WORKFLOW_JOB"
    RESOURCE_TYPE_WORKFLOW_JOB = "WORKFLOW_JOB"

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "VIEW"
    RESOURCE_TYPE_VIEW = "VIEW"

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "AGENT_FLOW"
    RESOURCE_TYPE_AGENT_FLOW = "AGENT_FLOW"

    #: A constant which can be used with the resource_type property of a ResourceDetails.
    #: This constant has a value of "LINEAGE_IMPORT"
    RESOURCE_TYPE_LINEAGE_IMPORT = "LINEAGE_IMPORT"

    def __init__(self, **kwargs):
        """
        Initializes a new ResourceDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param full_path_key:
            The value to assign to the full_path_key property of this ResourceDetails.
        :type full_path_key: str

        :param resource_type:
            The value to assign to the resource_type property of this ResourceDetails.
            Allowed values for this property are: "CLUSTER", "AI_COMPUTE", "WORKSPACE", "PRIVATE_NETWORK_PROFILE", "CATALOG", "SCHEMA", "TABLE", "VOLUME", "FILE", "FOLDER", "WORKFLOW_JOB", "VIEW", "AGENT_FLOW", "LINEAGE_IMPORT"
        :type resource_type: str

        :param resource_name:
            The value to assign to the resource_name property of this ResourceDetails.
        :type resource_name: str

        :param full_path:
            The value to assign to the full_path property of this ResourceDetails.
        :type full_path: oci.aidataplatform_dp.models.ResourcePath

        """
        self.swagger_types = {
            'full_path_key': 'str',
            'resource_type': 'str',
            'resource_name': 'str',
            'full_path': 'ResourcePath'
        }
        self.attribute_map = {
            'full_path_key': 'fullPathKey',
            'resource_type': 'resourceType',
            'resource_name': 'resourceName',
            'full_path': 'fullPath'
        }
        self._full_path_key = None
        self._resource_type = None
        self._resource_name = None
        self._full_path = None

    @property
    def full_path_key(self):
        """
        Gets the full_path_key of this ResourceDetails.
        Resource key (e.g. for cluster: <workspaceKey>.<clusterKey>).


        :return: The full_path_key of this ResourceDetails.
        :rtype: str
        """
        return self._full_path_key

    @full_path_key.setter
    def full_path_key(self, full_path_key):
        """
        Sets the full_path_key of this ResourceDetails.
        Resource key (e.g. for cluster: <workspaceKey>.<clusterKey>).


        :param full_path_key: The full_path_key of this ResourceDetails.
        :type: str
        """
        self._full_path_key = full_path_key

    @property
    def resource_type(self):
        """
        Gets the resource_type of this ResourceDetails.
        The type of resource (e.g., CLUSTER, WORKSPACE, CATALOG).

        Allowed values for this property are: "CLUSTER", "AI_COMPUTE", "WORKSPACE", "PRIVATE_NETWORK_PROFILE", "CATALOG", "SCHEMA", "TABLE", "VOLUME", "FILE", "FOLDER", "WORKFLOW_JOB", "VIEW", "AGENT_FLOW", "LINEAGE_IMPORT"


        :return: The resource_type of this ResourceDetails.
        :rtype: str
        """
        return self._resource_type

    @resource_type.setter
    def resource_type(self, resource_type):
        """
        Sets the resource_type of this ResourceDetails.
        The type of resource (e.g., CLUSTER, WORKSPACE, CATALOG).


        :param resource_type: The resource_type of this ResourceDetails.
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
        Gets the resource_name of this ResourceDetails.
        Human-readable name of the resource.


        :return: The resource_name of this ResourceDetails.
        :rtype: str
        """
        return self._resource_name

    @resource_name.setter
    def resource_name(self, resource_name):
        """
        Sets the resource_name of this ResourceDetails.
        Human-readable name of the resource.


        :param resource_name: The resource_name of this ResourceDetails.
        :type: str
        """
        self._resource_name = resource_name

    @property
    def full_path(self):
        """
        Gets the full_path of this ResourceDetails.

        :return: The full_path of this ResourceDetails.
        :rtype: oci.aidataplatform_dp.models.ResourcePath
        """
        return self._full_path

    @full_path.setter
    def full_path(self, full_path):
        """
        Sets the full_path of this ResourceDetails.

        :param full_path: The full_path of this ResourceDetails.
        :type: oci.aidataplatform_dp.models.ResourcePath
        """
        self._full_path = full_path

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
