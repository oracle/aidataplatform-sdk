# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class BundleDeployedResource(object):
    """
    Reference to a deployed resource.
    """

    #: A constant which can be used with the type property of a BundleDeployedResource.
    #: This constant has a value of "JOB"
    TYPE_JOB = "JOB"

    #: A constant which can be used with the type property of a BundleDeployedResource.
    #: This constant has a value of "AGENTFLOW"
    TYPE_AGENTFLOW = "AGENTFLOW"

    def __init__(self, **kwargs):
        """
        Initializes a new BundleDeployedResource object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param type:
            The value to assign to the type property of this BundleDeployedResource.
            Allowed values for this property are: "JOB", "AGENTFLOW", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type type: str

        :param key:
            The value to assign to the key property of this BundleDeployedResource.
        :type key: str

        :param name:
            The value to assign to the name property of this BundleDeployedResource.
        :type name: str

        :param computes:
            The value to assign to the computes property of this BundleDeployedResource.
        :type computes: list[oci.aidataplatform_dp.models.BundleComputeReference]

        """
        self.swagger_types = {
            'type': 'str',
            'key': 'str',
            'name': 'str',
            'computes': 'list[BundleComputeReference]'
        }
        self.attribute_map = {
            'type': 'type',
            'key': 'key',
            'name': 'name',
            'computes': 'computes'
        }
        self._type = None
        self._key = None
        self._name = None
        self._computes = None

    @property
    def type(self):
        """
        **[Required]** Gets the type of this BundleDeployedResource.
        Type of resource

        Allowed values for this property are: "JOB", "AGENTFLOW", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The type of this BundleDeployedResource.
        :rtype: str
        """
        return self._type

    @type.setter
    def type(self, type):
        """
        Sets the type of this BundleDeployedResource.
        Type of resource


        :param type: The type of this BundleDeployedResource.
        :type: str
        """
        allowed_values = ["JOB", "AGENTFLOW"]
        if not value_allowed_none_or_none_sentinel(type, allowed_values):
            type = 'UNKNOWN_ENUM_VALUE'
        self._type = type

    @property
    def key(self):
        """
        Gets the key of this BundleDeployedResource.
        Workspace unique key for the resource


        :return: The key of this BundleDeployedResource.
        :rtype: str
        """
        return self._key

    @key.setter
    def key(self, key):
        """
        Sets the key of this BundleDeployedResource.
        Workspace unique key for the resource


        :param key: The key of this BundleDeployedResource.
        :type: str
        """
        self._key = key

    @property
    def name(self):
        """
        **[Required]** Gets the name of this BundleDeployedResource.
        Resource name


        :return: The name of this BundleDeployedResource.
        :rtype: str
        """
        return self._name

    @name.setter
    def name(self, name):
        """
        Sets the name of this BundleDeployedResource.
        Resource name


        :param name: The name of this BundleDeployedResource.
        :type: str
        """
        self._name = name

    @property
    def computes(self):
        """
        Gets the computes of this BundleDeployedResource.
        Compute identities, names and types captured for this resource when the reported operation succeeds. Names reflect the captured snapshot, not subsequent compute renames.


        :return: The computes of this BundleDeployedResource.
        :rtype: list[oci.aidataplatform_dp.models.BundleComputeReference]
        """
        return self._computes

    @computes.setter
    def computes(self, computes):
        """
        Sets the computes of this BundleDeployedResource.
        Compute identities, names and types captured for this resource when the reported operation succeeds. Names reflect the captured snapshot, not subsequent compute renames.


        :param computes: The computes of this BundleDeployedResource.
        :type: list[oci.aidataplatform_dp.models.BundleComputeReference]
        """
        self._computes = computes

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
