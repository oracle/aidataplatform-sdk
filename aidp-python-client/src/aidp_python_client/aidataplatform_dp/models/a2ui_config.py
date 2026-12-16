# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class A2uiConfig(object):
    """
    A2UI output settings for the Chat Trigger (START_NODE). Enabling requires exactly one Chat Trigger. Changes apply after regeneration and redeployment.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new A2uiConfig object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param is_enabled:
            The value to assign to the is_enabled property of this A2uiConfig.
        :type is_enabled: bool

        :param version:
            The value to assign to the version property of this A2uiConfig.
        :type version: str

        :param ui_description:
            The value to assign to the ui_description property of this A2uiConfig.
        :type ui_description: str

        """
        self.swagger_types = {
            'is_enabled': 'bool',
            'version': 'str',
            'ui_description': 'str'
        }
        self.attribute_map = {
            'is_enabled': 'isEnabled',
            'version': 'version',
            'ui_description': 'uiDescription'
        }
        self._is_enabled = None
        self._version = None
        self._ui_description = None

    @property
    def is_enabled(self):
        """
        Gets the is_enabled of this A2uiConfig.
        Whether A2UI output is enabled. Omitted or false preserves text output.


        :return: The is_enabled of this A2uiConfig.
        :rtype: bool
        """
        return self._is_enabled

    @is_enabled.setter
    def is_enabled(self, is_enabled):
        """
        Sets the is_enabled of this A2uiConfig.
        Whether A2UI output is enabled. Omitted or false preserves text output.


        :param is_enabled: The is_enabled of this A2uiConfig.
        :type: bool
        """
        self._is_enabled = is_enabled

    @property
    def version(self):
        """
        Gets the version of this A2uiConfig.
        A2UI protocol version. Omitted defaults to v0.9, the only supported value. Validated before generation.


        :return: The version of this A2uiConfig.
        :rtype: str
        """
        return self._version

    @version.setter
    def version(self, version):
        """
        Sets the version of this A2uiConfig.
        A2UI protocol version. Omitted defaults to v0.9, the only supported value. Validated before generation.


        :param version: The version of this A2uiConfig.
        :type: str
        """
        self._version = version

    @property
    def ui_description(self):
        """
        Gets the ui_description of this A2uiConfig.
        Optional interface description, up to 4000 Unicode code points. Null or blank uses the default interface. Preserved when disabled.


        :return: The ui_description of this A2uiConfig.
        :rtype: str
        """
        return self._ui_description

    @ui_description.setter
    def ui_description(self, ui_description):
        """
        Sets the ui_description of this A2uiConfig.
        Optional interface description, up to 4000 Unicode code points. Null or blank uses the default interface. Preserved when disabled.


        :param ui_description: The ui_description of this A2uiConfig.
        :type: str
        """
        self._ui_description = ui_description

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
