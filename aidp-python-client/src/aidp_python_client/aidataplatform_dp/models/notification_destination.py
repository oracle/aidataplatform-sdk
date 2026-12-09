# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class NotificationDestination(object):
    """
    A reusable Email, Slack, or In App notification destination. Scope, channel, owner and owning
    workspace cannot be changed. isEnabled controls ordinary delivery.
    IN_APP supports only USER scope and delivers to its owner.
    """

    #: A constant which can be used with the channel_type property of a NotificationDestination.
    #: This constant has a value of "EMAIL"
    CHANNEL_TYPE_EMAIL = "EMAIL"

    #: A constant which can be used with the channel_type property of a NotificationDestination.
    #: This constant has a value of "SLACK"
    CHANNEL_TYPE_SLACK = "SLACK"

    #: A constant which can be used with the channel_type property of a NotificationDestination.
    #: This constant has a value of "IN_APP"
    CHANNEL_TYPE_IN_APP = "IN_APP"

    #: A constant which can be used with the visibility_scope property of a NotificationDestination.
    #: This constant has a value of "USER"
    VISIBILITY_SCOPE_USER = "USER"

    #: A constant which can be used with the visibility_scope property of a NotificationDestination.
    #: This constant has a value of "WORKSPACE"
    VISIBILITY_SCOPE_WORKSPACE = "WORKSPACE"

    #: A constant which can be used with the visibility_scope property of a NotificationDestination.
    #: This constant has a value of "AIDP"
    VISIBILITY_SCOPE_AIDP = "AIDP"

    def __init__(self, **kwargs):
        """
        Initializes a new NotificationDestination object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param key:
            The value to assign to the key property of this NotificationDestination.
        :type key: str

        :param display_name:
            The value to assign to the display_name property of this NotificationDestination.
        :type display_name: str

        :param description:
            The value to assign to the description property of this NotificationDestination.
        :type description: str

        :param channel_type:
            The value to assign to the channel_type property of this NotificationDestination.
            Allowed values for this property are: "EMAIL", "SLACK", "IN_APP", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type channel_type: str

        :param visibility_scope:
            The value to assign to the visibility_scope property of this NotificationDestination.
            Allowed values for this property are: "USER", "WORKSPACE", "AIDP", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type visibility_scope: str

        :param workspace_key:
            The value to assign to the workspace_key property of this NotificationDestination.
        :type workspace_key: str

        :param owner_user_id:
            The value to assign to the owner_user_id property of this NotificationDestination.
        :type owner_user_id: str

        :param destination_config:
            The value to assign to the destination_config property of this NotificationDestination.
        :type destination_config: oci.aidataplatform_dp.models.NotificationDestinationConfig

        :param is_enabled:
            The value to assign to the is_enabled property of this NotificationDestination.
        :type is_enabled: bool

        :param created_by:
            The value to assign to the created_by property of this NotificationDestination.
        :type created_by: str

        :param updated_by:
            The value to assign to the updated_by property of this NotificationDestination.
        :type updated_by: str

        :param version:
            The value to assign to the version property of this NotificationDestination.
        :type version: int

        :param time_created:
            The value to assign to the time_created property of this NotificationDestination.
        :type time_created: datetime

        :param time_updated:
            The value to assign to the time_updated property of this NotificationDestination.
        :type time_updated: datetime

        """
        self.swagger_types = {
            'key': 'str',
            'display_name': 'str',
            'description': 'str',
            'channel_type': 'str',
            'visibility_scope': 'str',
            'workspace_key': 'str',
            'owner_user_id': 'str',
            'destination_config': 'NotificationDestinationConfig',
            'is_enabled': 'bool',
            'created_by': 'str',
            'updated_by': 'str',
            'version': 'int',
            'time_created': 'datetime',
            'time_updated': 'datetime'
        }
        self.attribute_map = {
            'key': 'key',
            'display_name': 'displayName',
            'description': 'description',
            'channel_type': 'channelType',
            'visibility_scope': 'visibilityScope',
            'workspace_key': 'workspaceKey',
            'owner_user_id': 'ownerUserId',
            'destination_config': 'destinationConfig',
            'is_enabled': 'isEnabled',
            'created_by': 'createdBy',
            'updated_by': 'updatedBy',
            'version': 'version',
            'time_created': 'timeCreated',
            'time_updated': 'timeUpdated'
        }
        self._key = None
        self._display_name = None
        self._description = None
        self._channel_type = None
        self._visibility_scope = None
        self._workspace_key = None
        self._owner_user_id = None
        self._destination_config = None
        self._is_enabled = None
        self._created_by = None
        self._updated_by = None
        self._version = None
        self._time_created = None
        self._time_updated = None

    @property
    def key(self):
        """
        **[Required]** Gets the key of this NotificationDestination.
        Immutable destination key.


        :return: The key of this NotificationDestination.
        :rtype: str
        """
        return self._key

    @key.setter
    def key(self, key):
        """
        Sets the key of this NotificationDestination.
        Immutable destination key.


        :param key: The key of this NotificationDestination.
        :type: str
        """
        self._key = key

    @property
    def display_name(self):
        """
        **[Required]** Gets the display_name of this NotificationDestination.
        User-visible name; duplicate names are allowed. Maximum 255 UTF-8 bytes.


        :return: The display_name of this NotificationDestination.
        :rtype: str
        """
        return self._display_name

    @display_name.setter
    def display_name(self, display_name):
        """
        Sets the display_name of this NotificationDestination.
        User-visible name; duplicate names are allowed. Maximum 255 UTF-8 bytes.


        :param display_name: The display_name of this NotificationDestination.
        :type: str
        """
        self._display_name = display_name

    @property
    def description(self):
        """
        Gets the description of this NotificationDestination.
        Optional description, limited to 1000 UTF-8 bytes.


        :return: The description of this NotificationDestination.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this NotificationDestination.
        Optional description, limited to 1000 UTF-8 bytes.


        :param description: The description of this NotificationDestination.
        :type: str
        """
        self._description = description

    @property
    def channel_type(self):
        """
        **[Required]** Gets the channel_type of this NotificationDestination.
        Immutable delivery channel.

        Allowed values for this property are: "EMAIL", "SLACK", "IN_APP", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The channel_type of this NotificationDestination.
        :rtype: str
        """
        return self._channel_type

    @channel_type.setter
    def channel_type(self, channel_type):
        """
        Sets the channel_type of this NotificationDestination.
        Immutable delivery channel.


        :param channel_type: The channel_type of this NotificationDestination.
        :type: str
        """
        allowed_values = ["EMAIL", "SLACK", "IN_APP"]
        if not value_allowed_none_or_none_sentinel(channel_type, allowed_values):
            channel_type = 'UNKNOWN_ENUM_VALUE'
        self._channel_type = channel_type

    @property
    def visibility_scope(self):
        """
        **[Required]** Gets the visibility_scope of this NotificationDestination.
        Immutable visibility scope.

        Allowed values for this property are: "USER", "WORKSPACE", "AIDP", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The visibility_scope of this NotificationDestination.
        :rtype: str
        """
        return self._visibility_scope

    @visibility_scope.setter
    def visibility_scope(self, visibility_scope):
        """
        Sets the visibility_scope of this NotificationDestination.
        Immutable visibility scope.


        :param visibility_scope: The visibility_scope of this NotificationDestination.
        :type: str
        """
        allowed_values = ["USER", "WORKSPACE", "AIDP"]
        if not value_allowed_none_or_none_sentinel(visibility_scope, allowed_values):
            visibility_scope = 'UNKNOWN_ENUM_VALUE'
        self._visibility_scope = visibility_scope

    @property
    def workspace_key(self):
        """
        Gets the workspace_key of this NotificationDestination.
        Required owning workspace for WORKSPACE scope; must be absent for USER and AIDP.


        :return: The workspace_key of this NotificationDestination.
        :rtype: str
        """
        return self._workspace_key

    @workspace_key.setter
    def workspace_key(self, workspace_key):
        """
        Sets the workspace_key of this NotificationDestination.
        Required owning workspace for WORKSPACE scope; must be absent for USER and AIDP.


        :param workspace_key: The workspace_key of this NotificationDestination.
        :type: str
        """
        self._workspace_key = workspace_key

    @property
    def owner_user_id(self):
        """
        **[Required]** Gets the owner_user_id of this NotificationDestination.
        Identifier of the authenticated creator who owns the destination, derived by API Handler.
        For IN_APP, this is also the recipient; callers cannot select another user.


        :return: The owner_user_id of this NotificationDestination.
        :rtype: str
        """
        return self._owner_user_id

    @owner_user_id.setter
    def owner_user_id(self, owner_user_id):
        """
        Sets the owner_user_id of this NotificationDestination.
        Identifier of the authenticated creator who owns the destination, derived by API Handler.
        For IN_APP, this is also the recipient; callers cannot select another user.


        :param owner_user_id: The owner_user_id of this NotificationDestination.
        :type: str
        """
        self._owner_user_id = owner_user_id

    @property
    def destination_config(self):
        """
        **[Required]** Gets the destination_config of this NotificationDestination.

        :return: The destination_config of this NotificationDestination.
        :rtype: oci.aidataplatform_dp.models.NotificationDestinationConfig
        """
        return self._destination_config

    @destination_config.setter
    def destination_config(self, destination_config):
        """
        Sets the destination_config of this NotificationDestination.

        :param destination_config: The destination_config of this NotificationDestination.
        :type: oci.aidataplatform_dp.models.NotificationDestinationConfig
        """
        self._destination_config = destination_config

    @property
    def is_enabled(self):
        """
        **[Required]** Gets the is_enabled of this NotificationDestination.
        Whether ordinary delivery may use this destination.


        :return: The is_enabled of this NotificationDestination.
        :rtype: bool
        """
        return self._is_enabled

    @is_enabled.setter
    def is_enabled(self, is_enabled):
        """
        Sets the is_enabled of this NotificationDestination.
        Whether ordinary delivery may use this destination.


        :param is_enabled: The is_enabled of this NotificationDestination.
        :type: bool
        """
        self._is_enabled = is_enabled

    @property
    def created_by(self):
        """
        **[Required]** Gets the created_by of this NotificationDestination.
        Identifier of the user who created the destination.


        :return: The created_by of this NotificationDestination.
        :rtype: str
        """
        return self._created_by

    @created_by.setter
    def created_by(self, created_by):
        """
        Sets the created_by of this NotificationDestination.
        Identifier of the user who created the destination.


        :param created_by: The created_by of this NotificationDestination.
        :type: str
        """
        self._created_by = created_by

    @property
    def updated_by(self):
        """
        Gets the updated_by of this NotificationDestination.
        Identifier of the user who last updated the destination.


        :return: The updated_by of this NotificationDestination.
        :rtype: str
        """
        return self._updated_by

    @updated_by.setter
    def updated_by(self, updated_by):
        """
        Sets the updated_by of this NotificationDestination.
        Identifier of the user who last updated the destination.


        :param updated_by: The updated_by of this NotificationDestination.
        :type: str
        """
        self._updated_by = updated_by

    @property
    def version(self):
        """
        **[Required]** Gets the version of this NotificationDestination.
        Destination version. Use the ETag response header for conditional requests.


        :return: The version of this NotificationDestination.
        :rtype: int
        """
        return self._version

    @version.setter
    def version(self, version):
        """
        Sets the version of this NotificationDestination.
        Destination version. Use the ETag response header for conditional requests.


        :param version: The version of this NotificationDestination.
        :type: int
        """
        self._version = version

    @property
    def time_created(self):
        """
        **[Required]** Gets the time_created of this NotificationDestination.
        Creation time in RFC 3339 format.


        :return: The time_created of this NotificationDestination.
        :rtype: datetime
        """
        return self._time_created

    @time_created.setter
    def time_created(self, time_created):
        """
        Sets the time_created of this NotificationDestination.
        Creation time in RFC 3339 format.


        :param time_created: The time_created of this NotificationDestination.
        :type: datetime
        """
        self._time_created = time_created

    @property
    def time_updated(self):
        """
        Gets the time_updated of this NotificationDestination.
        Last update time in RFC 3339 format.


        :return: The time_updated of this NotificationDestination.
        :rtype: datetime
        """
        return self._time_updated

    @time_updated.setter
    def time_updated(self, time_updated):
        """
        Sets the time_updated of this NotificationDestination.
        Last update time in RFC 3339 format.


        :param time_updated: The time_updated of this NotificationDestination.
        :type: datetime
        """
        self._time_updated = time_updated

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
