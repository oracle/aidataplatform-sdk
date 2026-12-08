# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class UpdateBundleDetails(object):
    """
    Manifest metadata and optional new bundle root path.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new UpdateBundleDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param name:
            The value to assign to the name property of this UpdateBundleDetails.
        :type name: str

        :param description:
            The value to assign to the description property of this UpdateBundleDetails.
        :type description: str

        :param path:
            The value to assign to the path property of this UpdateBundleDetails.
        :type path: str

        """
        self.swagger_types = {
            'name': 'str',
            'description': 'str',
            'path': 'str'
        }
        self.attribute_map = {
            'name': 'name',
            'description': 'description',
            'path': 'path'
        }
        self._name = None
        self._description = None
        self._path = None

    @property
    def name(self):
        """
        Gets the name of this UpdateBundleDetails.
        New bundle metadata name; this does not rename its folder. Use letters, digits and underscores, up to 128 characters.


        :return: The name of this UpdateBundleDetails.
        :rtype: str
        """
        return self._name

    @name.setter
    def name(self, name):
        """
        Sets the name of this UpdateBundleDetails.
        New bundle metadata name; this does not rename its folder. Use letters, digits and underscores, up to 128 characters.


        :param name: The name of this UpdateBundleDetails.
        :type: str
        """
        self._name = name

    @property
    def description(self):
        """
        Gets the description of this UpdateBundleDetails.
        New bundle description.


        :return: The description of this UpdateBundleDetails.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this UpdateBundleDetails.
        New bundle description.


        :param description: The description of this UpdateBundleDetails.
        :type: str
        """
        self._description = description

    @property
    def path(self):
        """
        Gets the path of this UpdateBundleDetails.
        Optional complete destination root path, such as /Workspace/shared/demo. The destination must be available; the bundle key stays unchanged.


        :return: The path of this UpdateBundleDetails.
        :rtype: str
        """
        return self._path

    @path.setter
    def path(self, path):
        """
        Sets the path of this UpdateBundleDetails.
        Optional complete destination root path, such as /Workspace/shared/demo. The destination must be available; the bundle key stays unchanged.


        :param path: The path of this UpdateBundleDetails.
        :type: str
        """
        self._path = path

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
