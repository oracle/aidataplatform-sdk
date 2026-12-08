# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class CreateNotificationDestinationDetails(object):
    """
    Details for a new destination. Channel, visibility scope, and owning workspace cannot
    change after creation. USER is the default scope. IN_APP requires USER scope, an absent
    workspaceKey, and an empty destinationConfig object. Its recipient is the authenticated
    creator; no recipient override is accepted.
    """

    #: A constant which can be used with the channel_type property of a CreateNotificationDestinationDetails.
    #: This constant has a value of "EMAIL"
    CHANNEL_TYPE_EMAIL = "EMAIL"

    #: A constant which can be used with the channel_type property of a CreateNotificationDestinationDetails.
    #: This constant has a value of "SLACK"
    CHANNEL_TYPE_SLACK = "SLACK"

    #: A constant which can be used with the channel_type property of a CreateNotificationDestinationDetails.
    #: This constant has a value of "IN_APP"
    CHANNEL_TYPE_IN_APP = "IN_APP"

    #: A constant which can be used with the visibility_scope property of a CreateNotificationDestinationDetails.
    #: This constant has a value of "USER"
    VISIBILITY_SCOPE_USER = "USER"

    #: A constant which can be used with the visibility_scope property of a CreateNotificationDestinationDetails.
    #: This constant has a value of "WORKSPACE"
    VISIBILITY_SCOPE_WORKSPACE = "WORKSPACE"

    #: A constant which can be used with the visibility_scope property of a CreateNotificationDestinationDetails.
    #: This constant has a value of "AIDP"
    VISIBILITY_SCOPE_AIDP = "AIDP"

    def __init__(self, **kwargs):
        """
        Initializes a new CreateNotificationDestinationDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param display_name:
            The value to assign to the display_name property of this CreateNotificationDestinationDetails.
        :type display_name: str

        :param description:
            The value to assign to the description property of this CreateNotificationDestinationDetails.
        :type description: str

        :param channel_type:
            The value to assign to the channel_type property of this CreateNotificationDestinationDetails.
            Allowed values for this property are: "EMAIL", "SLACK", "IN_APP"
        :type channel_type: str

        :param visibility_scope:
            The value to assign to the visibility_scope property of this CreateNotificationDestinationDetails.
            Allowed values for this property are: "USER", "WORKSPACE", "AIDP"
        :type visibility_scope: str

        :param workspace_key:
            The value to assign to the workspace_key property of this CreateNotificationDestinationDetails.
        :type workspace_key: str

        :param destination_config:
            The value to assign to the destination_config property of this CreateNotificationDestinationDetails.
        :type destination_config: oci.aidataplatform_dp.models.NotificationDestinationInputConfig

        :param is_enabled:
            The value to assign to the is_enabled property of this CreateNotificationDestinationDetails.
        :type is_enabled: bool

        """
        self.swagger_types = {
            'display_name': 'str',
            'description': 'str',
            'channel_type': 'str',
            'visibility_scope': 'str',
            'workspace_key': 'str',
            'destination_config': 'NotificationDestinationInputConfig',
            'is_enabled': 'bool'
        }
        self.attribute_map = {
            'display_name': 'displayName',
            'description': 'description',
            'channel_type': 'channelType',
            'visibility_scope': 'visibilityScope',
            'workspace_key': 'workspaceKey',
            'destination_config': 'destinationConfig',
            'is_enabled': 'isEnabled'
        }
        self._display_name = None
        self._description = None
        self._channel_type = None
        self._visibility_scope = None
        self._workspace_key = None
        self._destination_config = None
        self._is_enabled = None

    @property
    def display_name(self):
        """
        **[Required]** Gets the display_name of this CreateNotificationDestinationDetails.
        User-visible name; duplicate names are allowed. Maximum 255 UTF-8 bytes.


        :return: The display_name of this CreateNotificationDestinationDetails.
        :rtype: str
        """
        return self._display_name

    @display_name.setter
    def display_name(self, display_name):
        """
        Sets the display_name of this CreateNotificationDestinationDetails.
        User-visible name; duplicate names are allowed. Maximum 255 UTF-8 bytes.


        :param display_name: The display_name of this CreateNotificationDestinationDetails.
        :type: str
        """
        self._display_name = display_name

    @property
    def description(self):
        """
        Gets the description of this CreateNotificationDestinationDetails.
        Optional description, limited to 1000 UTF-8 bytes.


        :return: The description of this CreateNotificationDestinationDetails.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this CreateNotificationDestinationDetails.
        Optional description, limited to 1000 UTF-8 bytes.


        :param description: The description of this CreateNotificationDestinationDetails.
        :type: str
        """
        self._description = description

    @property
    def channel_type(self):
        """
        **[Required]** Gets the channel_type of this CreateNotificationDestinationDetails.
        Immutable delivery channel.

        Allowed values for this property are: "EMAIL", "SLACK", "IN_APP"


        :return: The channel_type of this CreateNotificationDestinationDetails.
        :rtype: str
        """
        return self._channel_type

    @channel_type.setter
    def channel_type(self, channel_type):
        """
        Sets the channel_type of this CreateNotificationDestinationDetails.
        Immutable delivery channel.


        :param channel_type: The channel_type of this CreateNotificationDestinationDetails.
        :type: str
        """
        allowed_values = ["EMAIL", "SLACK", "IN_APP"]
        if not value_allowed_none_or_none_sentinel(channel_type, allowed_values):
            raise ValueError(
                f"Invalid value for `channel_type`, must be None or one of {allowed_values}"
            )
        self._channel_type = channel_type

    @property
    def visibility_scope(self):
        """
        Gets the visibility_scope of this CreateNotificationDestinationDetails.
        Visibility scope; defaults to USER.

        Allowed values for this property are: "USER", "WORKSPACE", "AIDP"


        :return: The visibility_scope of this CreateNotificationDestinationDetails.
        :rtype: str
        """
        return self._visibility_scope

    @visibility_scope.setter
    def visibility_scope(self, visibility_scope):
        """
        Sets the visibility_scope of this CreateNotificationDestinationDetails.
        Visibility scope; defaults to USER.


        :param visibility_scope: The visibility_scope of this CreateNotificationDestinationDetails.
        :type: str
        """
        allowed_values = ["USER", "WORKSPACE", "AIDP"]
        if not value_allowed_none_or_none_sentinel(visibility_scope, allowed_values):
            raise ValueError(
                f"Invalid value for `visibility_scope`, must be None or one of {allowed_values}"
            )
        self._visibility_scope = visibility_scope

    @property
    def workspace_key(self):
        """
        Gets the workspace_key of this CreateNotificationDestinationDetails.
        Required owning workspace for WORKSPACE scope; must be absent for USER and AIDP.


        :return: The workspace_key of this CreateNotificationDestinationDetails.
        :rtype: str
        """
        return self._workspace_key

    @workspace_key.setter
    def workspace_key(self, workspace_key):
        """
        Sets the workspace_key of this CreateNotificationDestinationDetails.
        Required owning workspace for WORKSPACE scope; must be absent for USER and AIDP.


        :param workspace_key: The workspace_key of this CreateNotificationDestinationDetails.
        :type: str
        """
        self._workspace_key = workspace_key

    @property
    def destination_config(self):
        """
        **[Required]** Gets the destination_config of this CreateNotificationDestinationDetails.

        :return: The destination_config of this CreateNotificationDestinationDetails.
        :rtype: oci.aidataplatform_dp.models.NotificationDestinationInputConfig
        """
        return self._destination_config

    @destination_config.setter
    def destination_config(self, destination_config):
        """
        Sets the destination_config of this CreateNotificationDestinationDetails.

        :param destination_config: The destination_config of this CreateNotificationDestinationDetails.
        :type: oci.aidataplatform_dp.models.NotificationDestinationInputConfig
        """
        self._destination_config = destination_config

    @property
    def is_enabled(self):
        """
        Gets the is_enabled of this CreateNotificationDestinationDetails.
        Whether ordinary delivery may use the destination; defaults to true.


        :return: The is_enabled of this CreateNotificationDestinationDetails.
        :rtype: bool
        """
        return self._is_enabled

    @is_enabled.setter
    def is_enabled(self, is_enabled):
        """
        Sets the is_enabled of this CreateNotificationDestinationDetails.
        Whether ordinary delivery may use the destination; defaults to true.


        :param is_enabled: The is_enabled of this CreateNotificationDestinationDetails.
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
