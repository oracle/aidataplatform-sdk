# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class NotificationRule(object):
    """
    A notification rule in a data lake. Ownership and audit identities are assigned by the server.
    """

    #: A constant which can be used with the notification_type property of a NotificationRule.
    #: This constant has a value of "JOB"
    NOTIFICATION_TYPE_JOB = "JOB"

    #: A constant which can be used with the notification_type property of a NotificationRule.
    #: This constant has a value of "USAGE"
    NOTIFICATION_TYPE_USAGE = "USAGE"

    #: A constant which can be used with the notification_type property of a NotificationRule.
    #: This constant has a value of "THRESHOLD"
    NOTIFICATION_TYPE_THRESHOLD = "THRESHOLD"

    #: A constant which can be used with the notification_type property of a NotificationRule.
    #: This constant has a value of "RESOURCE"
    NOTIFICATION_TYPE_RESOURCE = "RESOURCE"

    #: A constant which can be used with the audience_type property of a NotificationRule.
    #: This constant has a value of "USER"
    AUDIENCE_TYPE_USER = "USER"

    #: A constant which can be used with the audience_type property of a NotificationRule.
    #: This constant has a value of "ADMIN"
    AUDIENCE_TYPE_ADMIN = "ADMIN"

    #: A constant which can be used with the lifecycle_state property of a NotificationRule.
    #: This constant has a value of "ACTIVE"
    LIFECYCLE_STATE_ACTIVE = "ACTIVE"

    def __init__(self, **kwargs):
        """
        Initializes a new NotificationRule object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param key:
            The value to assign to the key property of this NotificationRule.
        :type key: str

        :param data_lake_id:
            The value to assign to the data_lake_id property of this NotificationRule.
        :type data_lake_id: str

        :param workspace_key:
            The value to assign to the workspace_key property of this NotificationRule.
        :type workspace_key: str

        :param display_name:
            The value to assign to the display_name property of this NotificationRule.
        :type display_name: str

        :param description:
            The value to assign to the description property of this NotificationRule.
        :type description: str

        :param owner_user_id:
            The value to assign to the owner_user_id property of this NotificationRule.
        :type owner_user_id: str

        :param notification_type:
            The value to assign to the notification_type property of this NotificationRule.
            Allowed values for this property are: "JOB", "USAGE", "THRESHOLD", "RESOURCE", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type notification_type: str

        :param audience_type:
            The value to assign to the audience_type property of this NotificationRule.
            Allowed values for this property are: "USER", "ADMIN", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type audience_type: str

        :param rule_definition:
            The value to assign to the rule_definition property of this NotificationRule.
        :type rule_definition: oci.aidataplatform_dp.models.NotificationRuleDefinition

        :param destination_keys:
            The value to assign to the destination_keys property of this NotificationRule.
        :type destination_keys: list[str]

        :param is_enabled:
            The value to assign to the is_enabled property of this NotificationRule.
        :type is_enabled: bool

        :param lifecycle_state:
            The value to assign to the lifecycle_state property of this NotificationRule.
            Allowed values for this property are: "ACTIVE", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type lifecycle_state: str

        :param version:
            The value to assign to the version property of this NotificationRule.
        :type version: int

        :param created_by:
            The value to assign to the created_by property of this NotificationRule.
        :type created_by: str

        :param updated_by:
            The value to assign to the updated_by property of this NotificationRule.
        :type updated_by: str

        :param time_created:
            The value to assign to the time_created property of this NotificationRule.
        :type time_created: datetime

        :param time_updated:
            The value to assign to the time_updated property of this NotificationRule.
        :type time_updated: datetime

        """
        self.swagger_types = {
            'key': 'str',
            'data_lake_id': 'str',
            'workspace_key': 'str',
            'display_name': 'str',
            'description': 'str',
            'owner_user_id': 'str',
            'notification_type': 'str',
            'audience_type': 'str',
            'rule_definition': 'NotificationRuleDefinition',
            'destination_keys': 'list[str]',
            'is_enabled': 'bool',
            'lifecycle_state': 'str',
            'version': 'int',
            'created_by': 'str',
            'updated_by': 'str',
            'time_created': 'datetime',
            'time_updated': 'datetime'
        }
        self.attribute_map = {
            'key': 'key',
            'data_lake_id': 'dataLakeId',
            'workspace_key': 'workspaceKey',
            'display_name': 'displayName',
            'description': 'description',
            'owner_user_id': 'ownerUserId',
            'notification_type': 'notificationType',
            'audience_type': 'audienceType',
            'rule_definition': 'ruleDefinition',
            'destination_keys': 'destinationKeys',
            'is_enabled': 'isEnabled',
            'lifecycle_state': 'lifecycleState',
            'version': 'version',
            'created_by': 'createdBy',
            'updated_by': 'updatedBy',
            'time_created': 'timeCreated',
            'time_updated': 'timeUpdated'
        }
        self._key = None
        self._data_lake_id = None
        self._workspace_key = None
        self._display_name = None
        self._description = None
        self._owner_user_id = None
        self._notification_type = None
        self._audience_type = None
        self._rule_definition = None
        self._destination_keys = None
        self._is_enabled = None
        self._lifecycle_state = None
        self._version = None
        self._created_by = None
        self._updated_by = None
        self._time_created = None
        self._time_updated = None

    @property
    def key(self):
        """
        **[Required]** Gets the key of this NotificationRule.
        Server-generated notification rule key.


        :return: The key of this NotificationRule.
        :rtype: str
        """
        return self._key

    @key.setter
    def key(self, key):
        """
        Sets the key of this NotificationRule.
        Server-generated notification rule key.


        :param key: The key of this NotificationRule.
        :type: str
        """
        self._key = key

    @property
    def data_lake_id(self):
        """
        **[Required]** Gets the data_lake_id of this NotificationRule.
        OCID of the data lake containing the rule.


        :return: The data_lake_id of this NotificationRule.
        :rtype: str
        """
        return self._data_lake_id

    @data_lake_id.setter
    def data_lake_id(self, data_lake_id):
        """
        Sets the data_lake_id of this NotificationRule.
        OCID of the data lake containing the rule.


        :param data_lake_id: The data_lake_id of this NotificationRule.
        :type: str
        """
        self._data_lake_id = data_lake_id

    @property
    def workspace_key(self):
        """
        Gets the workspace_key of this NotificationRule.
        Workspace scope. Omitted or null for data-lake-wide scope. Immutable after creation.


        :return: The workspace_key of this NotificationRule.
        :rtype: str
        """
        return self._workspace_key

    @workspace_key.setter
    def workspace_key(self, workspace_key):
        """
        Sets the workspace_key of this NotificationRule.
        Workspace scope. Omitted or null for data-lake-wide scope. Immutable after creation.


        :param workspace_key: The workspace_key of this NotificationRule.
        :type: str
        """
        self._workspace_key = workspace_key

    @property
    def display_name(self):
        """
        **[Required]** Gets the display_name of this NotificationRule.
        Nonblank display name, at most 255 UTF-8 bytes.


        :return: The display_name of this NotificationRule.
        :rtype: str
        """
        return self._display_name

    @display_name.setter
    def display_name(self, display_name):
        """
        Sets the display_name of this NotificationRule.
        Nonblank display name, at most 255 UTF-8 bytes.


        :param display_name: The display_name of this NotificationRule.
        :type: str
        """
        self._display_name = display_name

    @property
    def description(self):
        """
        Gets the description of this NotificationRule.
        Optional description, at most 1000 UTF-8 bytes. An empty string clears it on update.


        :return: The description of this NotificationRule.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this NotificationRule.
        Optional description, at most 1000 UTF-8 bytes. An empty string clears it on update.


        :param description: The description of this NotificationRule.
        :type: str
        """
        self._description = description

    @property
    def owner_user_id(self):
        """
        **[Required]** Gets the owner_user_id of this NotificationRule.
        Owner identity derived from the authenticated caller at creation.


        :return: The owner_user_id of this NotificationRule.
        :rtype: str
        """
        return self._owner_user_id

    @owner_user_id.setter
    def owner_user_id(self, owner_user_id):
        """
        Sets the owner_user_id of this NotificationRule.
        Owner identity derived from the authenticated caller at creation.


        :param owner_user_id: The owner_user_id of this NotificationRule.
        :type: str
        """
        self._owner_user_id = owner_user_id

    @property
    def notification_type(self):
        """
        **[Required]** Gets the notification_type of this NotificationRule.
        Notification category.

        Allowed values for this property are: "JOB", "USAGE", "THRESHOLD", "RESOURCE", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The notification_type of this NotificationRule.
        :rtype: str
        """
        return self._notification_type

    @notification_type.setter
    def notification_type(self, notification_type):
        """
        Sets the notification_type of this NotificationRule.
        Notification category.


        :param notification_type: The notification_type of this NotificationRule.
        :type: str
        """
        allowed_values = ["JOB", "USAGE", "THRESHOLD", "RESOURCE"]
        if not value_allowed_none_or_none_sentinel(notification_type, allowed_values):
            notification_type = 'UNKNOWN_ENUM_VALUE'
        self._notification_type = notification_type

    @property
    def audience_type(self):
        """
        **[Required]** Gets the audience_type of this NotificationRule.
        Notification audience. ADMIN requires administrative authorization.

        Allowed values for this property are: "USER", "ADMIN", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The audience_type of this NotificationRule.
        :rtype: str
        """
        return self._audience_type

    @audience_type.setter
    def audience_type(self, audience_type):
        """
        Sets the audience_type of this NotificationRule.
        Notification audience. ADMIN requires administrative authorization.


        :param audience_type: The audience_type of this NotificationRule.
        :type: str
        """
        allowed_values = ["USER", "ADMIN"]
        if not value_allowed_none_or_none_sentinel(audience_type, allowed_values):
            audience_type = 'UNKNOWN_ENUM_VALUE'
        self._audience_type = audience_type

    @property
    def rule_definition(self):
        """
        **[Required]** Gets the rule_definition of this NotificationRule.

        :return: The rule_definition of this NotificationRule.
        :rtype: oci.aidataplatform_dp.models.NotificationRuleDefinition
        """
        return self._rule_definition

    @rule_definition.setter
    def rule_definition(self, rule_definition):
        """
        Sets the rule_definition of this NotificationRule.

        :param rule_definition: The rule_definition of this NotificationRule.
        :type: oci.aidataplatform_dp.models.NotificationRuleDefinition
        """
        self._rule_definition = rule_definition

    @property
    def destination_keys(self):
        """
        **[Required]** Gets the destination_keys of this NotificationRule.
        References to configured destinations accessible to the caller under USER, WORKSPACE, or AIDP scope. Empty removes all destinations. Replaced in full on update. A referenced destination cannot be deleted, even when the rule is disabled.


        :return: The destination_keys of this NotificationRule.
        :rtype: list[str]
        """
        return self._destination_keys

    @destination_keys.setter
    def destination_keys(self, destination_keys):
        """
        Sets the destination_keys of this NotificationRule.
        References to configured destinations accessible to the caller under USER, WORKSPACE, or AIDP scope. Empty removes all destinations. Replaced in full on update. A referenced destination cannot be deleted, even when the rule is disabled.


        :param destination_keys: The destination_keys of this NotificationRule.
        :type: list[str]
        """
        self._destination_keys = destination_keys

    @property
    def is_enabled(self):
        """
        **[Required]** Gets the is_enabled of this NotificationRule.
        Whether the rule participates in notification matching. Defaults to true on creation.


        :return: The is_enabled of this NotificationRule.
        :rtype: bool
        """
        return self._is_enabled

    @is_enabled.setter
    def is_enabled(self, is_enabled):
        """
        Sets the is_enabled of this NotificationRule.
        Whether the rule participates in notification matching. Defaults to true on creation.


        :param is_enabled: The is_enabled of this NotificationRule.
        :type: bool
        """
        self._is_enabled = is_enabled

    @property
    def lifecycle_state(self):
        """
        **[Required]** Gets the lifecycle_state of this NotificationRule.
        Server-managed persistence state. Disabled rules remain ACTIVE.

        Allowed values for this property are: "ACTIVE", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The lifecycle_state of this NotificationRule.
        :rtype: str
        """
        return self._lifecycle_state

    @lifecycle_state.setter
    def lifecycle_state(self, lifecycle_state):
        """
        Sets the lifecycle_state of this NotificationRule.
        Server-managed persistence state. Disabled rules remain ACTIVE.


        :param lifecycle_state: The lifecycle_state of this NotificationRule.
        :type: str
        """
        allowed_values = ["ACTIVE"]
        if not value_allowed_none_or_none_sentinel(lifecycle_state, allowed_values):
            lifecycle_state = 'UNKNOWN_ENUM_VALUE'
        self._lifecycle_state = lifecycle_state

    @property
    def version(self):
        """
        **[Required]** Gets the version of this NotificationRule.
        Optimistic-locking version. Required in update requests; stale values return 412.


        :return: The version of this NotificationRule.
        :rtype: int
        """
        return self._version

    @version.setter
    def version(self, version):
        """
        Sets the version of this NotificationRule.
        Optimistic-locking version. Required in update requests; stale values return 412.


        :param version: The version of this NotificationRule.
        :type: int
        """
        self._version = version

    @property
    def created_by(self):
        """
        Gets the created_by of this NotificationRule.
        Creating user identity assigned by the server.


        :return: The created_by of this NotificationRule.
        :rtype: str
        """
        return self._created_by

    @created_by.setter
    def created_by(self, created_by):
        """
        Sets the created_by of this NotificationRule.
        Creating user identity assigned by the server.


        :param created_by: The created_by of this NotificationRule.
        :type: str
        """
        self._created_by = created_by

    @property
    def updated_by(self):
        """
        Gets the updated_by of this NotificationRule.
        Last updating user identity assigned by the server.


        :return: The updated_by of this NotificationRule.
        :rtype: str
        """
        return self._updated_by

    @updated_by.setter
    def updated_by(self, updated_by):
        """
        Sets the updated_by of this NotificationRule.
        Last updating user identity assigned by the server.


        :param updated_by: The updated_by of this NotificationRule.
        :type: str
        """
        self._updated_by = updated_by

    @property
    def time_created(self):
        """
        **[Required]** Gets the time_created of this NotificationRule.
        Creation timestamp in RFC 3339 format.


        :return: The time_created of this NotificationRule.
        :rtype: datetime
        """
        return self._time_created

    @time_created.setter
    def time_created(self, time_created):
        """
        Sets the time_created of this NotificationRule.
        Creation timestamp in RFC 3339 format.


        :param time_created: The time_created of this NotificationRule.
        :type: datetime
        """
        self._time_created = time_created

    @property
    def time_updated(self):
        """
        **[Required]** Gets the time_updated of this NotificationRule.
        Last modification timestamp in RFC 3339 format.


        :return: The time_updated of this NotificationRule.
        :rtype: datetime
        """
        return self._time_updated

    @time_updated.setter
    def time_updated(self, time_updated):
        """
        Sets the time_updated of this NotificationRule.
        Last modification timestamp in RFC 3339 format.


        :param time_updated: The time_updated of this NotificationRule.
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
