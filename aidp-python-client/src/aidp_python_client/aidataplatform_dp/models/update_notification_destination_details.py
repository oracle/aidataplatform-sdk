# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class UpdateNotificationDestinationDetails(object):
    """
    Partial update. Omitted or null optional fields are unchanged. An empty description
    clears it. Supply a nonempty recipient list to replace all Email recipients, or a
    nonempty webhookCredentialKey to replace the Slack credential reference. For IN_APP, destinationConfig may be
    omitted or empty; recipient, scope, and channel cannot be changed.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new UpdateNotificationDestinationDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param display_name:
            The value to assign to the display_name property of this UpdateNotificationDestinationDetails.
        :type display_name: str

        :param description:
            The value to assign to the description property of this UpdateNotificationDestinationDetails.
        :type description: str

        :param destination_config:
            The value to assign to the destination_config property of this UpdateNotificationDestinationDetails.
        :type destination_config: oci.aidataplatform_dp.models.UpdateNotificationDestinationConfig

        :param is_enabled:
            The value to assign to the is_enabled property of this UpdateNotificationDestinationDetails.
        :type is_enabled: bool

        """
        self.swagger_types = {
            'display_name': 'str',
            'description': 'str',
            'destination_config': 'UpdateNotificationDestinationConfig',
            'is_enabled': 'bool'
        }
        self.attribute_map = {
            'display_name': 'displayName',
            'description': 'description',
            'destination_config': 'destinationConfig',
            'is_enabled': 'isEnabled'
        }
        self._display_name = None
        self._description = None
        self._destination_config = None
        self._is_enabled = None

    @property
    def display_name(self):
        """
        Gets the display_name of this UpdateNotificationDestinationDetails.
        User-visible name; duplicate names are allowed. Maximum 255 UTF-8 bytes.


        :return: The display_name of this UpdateNotificationDestinationDetails.
        :rtype: str
        """
        return self._display_name

    @display_name.setter
    def display_name(self, display_name):
        """
        Sets the display_name of this UpdateNotificationDestinationDetails.
        User-visible name; duplicate names are allowed. Maximum 255 UTF-8 bytes.


        :param display_name: The display_name of this UpdateNotificationDestinationDetails.
        :type: str
        """
        self._display_name = display_name

    @property
    def description(self):
        """
        Gets the description of this UpdateNotificationDestinationDetails.
        Optional description, limited to 1000 UTF-8 bytes.


        :return: The description of this UpdateNotificationDestinationDetails.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this UpdateNotificationDestinationDetails.
        Optional description, limited to 1000 UTF-8 bytes.


        :param description: The description of this UpdateNotificationDestinationDetails.
        :type: str
        """
        self._description = description

    @property
    def destination_config(self):
        """
        Gets the destination_config of this UpdateNotificationDestinationDetails.

        :return: The destination_config of this UpdateNotificationDestinationDetails.
        :rtype: oci.aidataplatform_dp.models.UpdateNotificationDestinationConfig
        """
        return self._destination_config

    @destination_config.setter
    def destination_config(self, destination_config):
        """
        Sets the destination_config of this UpdateNotificationDestinationDetails.

        :param destination_config: The destination_config of this UpdateNotificationDestinationDetails.
        :type: oci.aidataplatform_dp.models.UpdateNotificationDestinationConfig
        """
        self._destination_config = destination_config

    @property
    def is_enabled(self):
        """
        Gets the is_enabled of this UpdateNotificationDestinationDetails.
        Whether ordinary delivery may use this destination.


        :return: The is_enabled of this UpdateNotificationDestinationDetails.
        :rtype: bool
        """
        return self._is_enabled

    @is_enabled.setter
    def is_enabled(self, is_enabled):
        """
        Sets the is_enabled of this UpdateNotificationDestinationDetails.
        Whether ordinary delivery may use this destination.


        :param is_enabled: The is_enabled of this UpdateNotificationDestinationDetails.
        :type: bool
        """
        self._is_enabled = is_enabled

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
