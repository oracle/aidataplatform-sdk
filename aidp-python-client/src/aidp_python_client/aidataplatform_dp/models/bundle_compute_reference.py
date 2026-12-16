# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class BundleComputeReference(object):
    """
    Compute identity, display name and type captured at the latest successful publish. Status reads do not refresh this historical snapshot from live compute resources.
    """

    #: A constant which can be used with the type property of a BundleComputeReference.
    #: This constant has a value of "JOB_COMPUTE"
    TYPE_JOB_COMPUTE = "JOB_COMPUTE"

    #: A constant which can be used with the type property of a BundleComputeReference.
    #: This constant has a value of "AI_COMPUTE"
    TYPE_AI_COMPUTE = "AI_COMPUTE"

    def __init__(self, **kwargs):
        """
        Initializes a new BundleComputeReference object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param id:
            The value to assign to the id property of this BundleComputeReference.
        :type id: str

        :param name:
            The value to assign to the name property of this BundleComputeReference.
        :type name: str

        :param type:
            The value to assign to the type property of this BundleComputeReference.
            Allowed values for this property are: "JOB_COMPUTE", "AI_COMPUTE", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type type: str

        """
        self.swagger_types = {
            'id': 'str',
            'name': 'str',
            'type': 'str'
        }
        self.attribute_map = {
            'id': 'id',
            'name': 'name',
            'type': 'type'
        }
        self._id = None
        self._name = None
        self._type = None

    @property
    def id(self):
        """
        **[Required]** Gets the id of this BundleComputeReference.
        Stable workspace compute key/OCID used for subsequent compute lookups.


        :return: The id of this BundleComputeReference.
        :rtype: str
        """
        return self._id

    @id.setter
    def id(self, id):
        """
        Sets the id of this BundleComputeReference.
        Stable workspace compute key/OCID used for subsequent compute lookups.


        :param id: The id of this BundleComputeReference.
        :type: str
        """
        self._id = id

    @property
    def name(self):
        """
        Gets the name of this BundleComputeReference.
        Display name captured at publish time. Omitted if unavailable in that snapshot.


        :return: The name of this BundleComputeReference.
        :rtype: str
        """
        return self._name

    @name.setter
    def name(self, name):
        """
        Sets the name of this BundleComputeReference.
        Display name captured at publish time. Omitted if unavailable in that snapshot.


        :param name: The name of this BundleComputeReference.
        :type: str
        """
        self._name = name

    @property
    def type(self):
        """
        Gets the type of this BundleComputeReference.
        Compute category captured from the bundle dependency graph.

        Allowed values for this property are: "JOB_COMPUTE", "AI_COMPUTE", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The type of this BundleComputeReference.
        :rtype: str
        """
        return self._type

    @type.setter
    def type(self, type):
        """
        Sets the type of this BundleComputeReference.
        Compute category captured from the bundle dependency graph.


        :param type: The type of this BundleComputeReference.
        :type: str
        """
        allowed_values = ["JOB_COMPUTE", "AI_COMPUTE"]
        if not value_allowed_none_or_none_sentinel(type, allowed_values):
            type = 'UNKNOWN_ENUM_VALUE'
        self._type = type

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
