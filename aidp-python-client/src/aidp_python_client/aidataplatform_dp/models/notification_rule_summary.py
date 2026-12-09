# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class NotificationRuleSummary(object):
    """
    Rule configuration for a list row. Get the complete rule before editing to obtain its version.
    """

    #: A constant which can be used with the notification_type property of a NotificationRuleSummary.
    #: This constant has a value of "JOB"
    NOTIFICATION_TYPE_JOB = "JOB"

    #: A constant which can be used with the notification_type property of a NotificationRuleSummary.
    #: This constant has a value of "USAGE"
    NOTIFICATION_TYPE_USAGE = "USAGE"

    #: A constant which can be used with the notification_type property of a NotificationRuleSummary.
    #: This constant has a value of "THRESHOLD"
    NOTIFICATION_TYPE_THRESHOLD = "THRESHOLD"

    #: A constant which can be used with the notification_type property of a NotificationRuleSummary.
    #: This constant has a value of "RESOURCE"
    NOTIFICATION_TYPE_RESOURCE = "RESOURCE"

    #: A constant which can be used with the audience_type property of a NotificationRuleSummary.
    #: This constant has a value of "USER"
    AUDIENCE_TYPE_USER = "USER"

    #: A constant which can be used with the audience_type property of a NotificationRuleSummary.
    #: This constant has a value of "ADMIN"
    AUDIENCE_TYPE_ADMIN = "ADMIN"

    def __init__(self, **kwargs):
        """
        Initializes a new NotificationRuleSummary object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param key:
            The value to assign to the key property of this NotificationRuleSummary.
        :type key: str

        :param data_lake_id:
            The value to assign to the data_lake_id property of this NotificationRuleSummary.
        :type data_lake_id: str

        :param workspace_key:
            The value to assign to the workspace_key property of this NotificationRuleSummary.
        :type workspace_key: str

        :param display_name:
            The value to assign to the display_name property of this NotificationRuleSummary.
        :type display_name: str

        :param owner_user_id:
            The value to assign to the owner_user_id property of this NotificationRuleSummary.
        :type owner_user_id: str

        :param notification_type:
            The value to assign to the notification_type property of this NotificationRuleSummary.
            Allowed values for this property are: "JOB", "USAGE", "THRESHOLD", "RESOURCE", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type notification_type: str

        :param audience_type:
            The value to assign to the audience_type property of this NotificationRuleSummary.
            Allowed values for this property are: "USER", "ADMIN", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type audience_type: str

        :param rule_definition:
            The value to assign to the rule_definition property of this NotificationRuleSummary.
        :type rule_definition: oci.aidataplatform_dp.models.NotificationRuleDefinition

        :param destination_keys:
            The value to assign to the destination_keys property of this NotificationRuleSummary.
        :type destination_keys: list[str]

        :param is_enabled:
            The value to assign to the is_enabled property of this NotificationRuleSummary.
        :type is_enabled: bool

        :param lifecycle_state:
            The value to assign to the lifecycle_state property of this NotificationRuleSummary.
        :type lifecycle_state: str

        :param time_created:
            The value to assign to the time_created property of this NotificationRuleSummary.
        :type time_created: datetime

        :param time_updated:
            The value to assign to the time_updated property of this NotificationRuleSummary.
        :type time_updated: datetime

        """
        self.swagger_types = {
            'key': 'str',
            'data_lake_id': 'str',
            'workspace_key': 'str',
            'display_name': 'str',
            'owner_user_id': 'str',
            'notification_type': 'str',
            'audience_type': 'str',
            'rule_definition': 'NotificationRuleDefinition',
            'destination_keys': 'list[str]',
            'is_enabled': 'bool',
            'lifecycle_state': 'str',
            'time_created': 'datetime',
            'time_updated': 'datetime'
        }
        self.attribute_map = {
            'key': 'key',
            'data_lake_id': 'dataLakeId',
            'workspace_key': 'workspaceKey',
            'display_name': 'displayName',
            'owner_user_id': 'ownerUserId',
            'notification_type': 'notificationType',
            'audience_type': 'audienceType',
            'rule_definition': 'ruleDefinition',
            'destination_keys': 'destinationKeys',
            'is_enabled': 'isEnabled',
            'lifecycle_state': 'lifecycleState',
            'time_created': 'timeCreated',
            'time_updated': 'timeUpdated'
        }
        self._key = None
        self._data_lake_id = None
        self._workspace_key = None
        self._display_name = None
        self._owner_user_id = None
        self._notification_type = None
        self._audience_type = None
        self._rule_definition = None
        self._destination_keys = None
        self._is_enabled = None
        self._lifecycle_state = None
        self._time_created = None
        self._time_updated = None

    @property
    def key(self):
        """
        **[Required]** Gets the key of this NotificationRuleSummary.
        Server-generated notification rule key.


        :return: The key of this NotificationRuleSummary.
        :rtype: str
        """
        return self._key

    @key.setter
    def key(self, key):
        """
        Sets the key of this NotificationRuleSummary.
        Server-generated notification rule key.


        :param key: The key of this NotificationRuleSummary.
        :type: str
        """
        self._key = key

    @property
    def data_lake_id(self):
        """
        **[Required]** Gets the data_lake_id of this NotificationRuleSummary.
        OCID of the data lake containing the rule.


        :return: The data_lake_id of this NotificationRuleSummary.
        :rtype: str
        """
        return self._data_lake_id

    @data_lake_id.setter
    def data_lake_id(self, data_lake_id):
        """
        Sets the data_lake_id of this NotificationRuleSummary.
        OCID of the data lake containing the rule.


        :param data_lake_id: The data_lake_id of this NotificationRuleSummary.
        :type: str
        """
        self._data_lake_id = data_lake_id

    @property
    def workspace_key(self):
        """
        Gets the workspace_key of this NotificationRuleSummary.
        Workspace scope. Omitted or null for data-lake-wide scope. Immutable after creation.


        :return: The workspace_key of this NotificationRuleSummary.
        :rtype: str
        """
        return self._workspace_key

    @workspace_key.setter
    def workspace_key(self, workspace_key):
        """
        Sets the workspace_key of this NotificationRuleSummary.
        Workspace scope. Omitted or null for data-lake-wide scope. Immutable after creation.


        :param workspace_key: The workspace_key of this NotificationRuleSummary.
        :type: str
        """
        self._workspace_key = workspace_key

    @property
    def display_name(self):
        """
        **[Required]** Gets the display_name of this NotificationRuleSummary.
        Nonblank display name, at most 255 UTF-8 bytes.


        :return: The display_name of this NotificationRuleSummary.
        :rtype: str
        """
        return self._display_name

    @display_name.setter
    def display_name(self, display_name):
        """
        Sets the display_name of this NotificationRuleSummary.
        Nonblank display name, at most 255 UTF-8 bytes.


        :param display_name: The display_name of this NotificationRuleSummary.
        :type: str
        """
        self._display_name = display_name

    @property
    def owner_user_id(self):
        """
        Gets the owner_user_id of this NotificationRuleSummary.
        Owner identity derived from the authenticated caller at creation.


        :return: The owner_user_id of this NotificationRuleSummary.
        :rtype: str
        """
        return self._owner_user_id

    @owner_user_id.setter
    def owner_user_id(self, owner_user_id):
        """
        Sets the owner_user_id of this NotificationRuleSummary.
        Owner identity derived from the authenticated caller at creation.


        :param owner_user_id: The owner_user_id of this NotificationRuleSummary.
        :type: str
        """
        self._owner_user_id = owner_user_id

    @property
    def notification_type(self):
        """
        **[Required]** Gets the notification_type of this NotificationRuleSummary.
        Notification category.

        Allowed values for this property are: "JOB", "USAGE", "THRESHOLD", "RESOURCE", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The notification_type of this NotificationRuleSummary.
        :rtype: str
        """
        return self._notification_type

    @notification_type.setter
    def notification_type(self, notification_type):
        """
        Sets the notification_type of this NotificationRuleSummary.
        Notification category.


        :param notification_type: The notification_type of this NotificationRuleSummary.
        :type: str
        """
        allowed_values = ["JOB", "USAGE", "THRESHOLD", "RESOURCE"]
        if not value_allowed_none_or_none_sentinel(notification_type, allowed_values):
            notification_type = 'UNKNOWN_ENUM_VALUE'
        self._notification_type = notification_type

    @property
    def audience_type(self):
        """
        **[Required]** Gets the audience_type of this NotificationRuleSummary.
        Notification audience. ADMIN requires administrative authorization.

        Allowed values for this property are: "USER", "ADMIN", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The audience_type of this NotificationRuleSummary.
        :rtype: str
        """
        return self._audience_type

    @audience_type.setter
    def audience_type(self, audience_type):
        """
        Sets the audience_type of this NotificationRuleSummary.
        Notification audience. ADMIN requires administrative authorization.


        :param audience_type: The audience_type of this NotificationRuleSummary.
        :type: str
        """
        allowed_values = ["USER", "ADMIN"]
        if not value_allowed_none_or_none_sentinel(audience_type, allowed_values):
            audience_type = 'UNKNOWN_ENUM_VALUE'
        self._audience_type = audience_type

    @property
    def rule_definition(self):
        """
        **[Required]** Gets the rule_definition of this NotificationRuleSummary.

        :return: The rule_definition of this NotificationRuleSummary.
        :rtype: oci.aidataplatform_dp.models.NotificationRuleDefinition
        """
        return self._rule_definition

    @rule_definition.setter
    def rule_definition(self, rule_definition):
        """
        Sets the rule_definition of this NotificationRuleSummary.

        :param rule_definition: The rule_definition of this NotificationRuleSummary.
        :type: oci.aidataplatform_dp.models.NotificationRuleDefinition
        """
        self._rule_definition = rule_definition

    @property
    def destination_keys(self):
        """
        **[Required]** Gets the destination_keys of this NotificationRuleSummary.
        References to configured destinations accessible to the caller under USER, WORKSPACE, or AIDP scope. Empty removes all destinations. Replaced in full on update. A referenced destination cannot be deleted, even when the rule is disabled.


        :return: The destination_keys of this NotificationRuleSummary.
        :rtype: list[str]
        """
        return self._destination_keys

    @destination_keys.setter
    def destination_keys(self, destination_keys):
        """
        Sets the destination_keys of this NotificationRuleSummary.
        References to configured destinations accessible to the caller under USER, WORKSPACE, or AIDP scope. Empty removes all destinations. Replaced in full on update. A referenced destination cannot be deleted, even when the rule is disabled.


        :param destination_keys: The destination_keys of this NotificationRuleSummary.
        :type: list[str]
        """
        self._destination_keys = destination_keys

    @property
    def is_enabled(self):
        """
        **[Required]** Gets the is_enabled of this NotificationRuleSummary.
        Whether the rule participates in notification matching. Defaults to true on creation.


        :return: The is_enabled of this NotificationRuleSummary.
        :rtype: bool
        """
        return self._is_enabled

    @is_enabled.setter
    def is_enabled(self, is_enabled):
        """
        Sets the is_enabled of this NotificationRuleSummary.
        Whether the rule participates in notification matching. Defaults to true on creation.


        :param is_enabled: The is_enabled of this NotificationRuleSummary.
        :type: bool
        """
        self._is_enabled = is_enabled

    @property
    def lifecycle_state(self):
        """
        **[Required]** Gets the lifecycle_state of this NotificationRuleSummary.
        Server-managed persistence state.


        :return: The lifecycle_state of this NotificationRuleSummary.
        :rtype: str
        """
        return self._lifecycle_state

    @lifecycle_state.setter
    def lifecycle_state(self, lifecycle_state):
        """
        Sets the lifecycle_state of this NotificationRuleSummary.
        Server-managed persistence state.


        :param lifecycle_state: The lifecycle_state of this NotificationRuleSummary.
        :type: str
        """
        self._lifecycle_state = lifecycle_state

    @property
    def time_created(self):
        """
        **[Required]** Gets the time_created of this NotificationRuleSummary.
        Creation timestamp in RFC 3339 format.


        :return: The time_created of this NotificationRuleSummary.
        :rtype: datetime
        """
        return self._time_created

    @time_created.setter
    def time_created(self, time_created):
        """
        Sets the time_created of this NotificationRuleSummary.
        Creation timestamp in RFC 3339 format.


        :param time_created: The time_created of this NotificationRuleSummary.
        :type: datetime
        """
        self._time_created = time_created

    @property
    def time_updated(self):
        """
        **[Required]** Gets the time_updated of this NotificationRuleSummary.
        Last modification timestamp in RFC 3339 format.


        :return: The time_updated of this NotificationRuleSummary.
        :rtype: datetime
        """
        return self._time_updated

    @time_updated.setter
    def time_updated(self, time_updated):
        """
        Sets the time_updated of this NotificationRuleSummary.
        Last modification timestamp in RFC 3339 format.


        :param time_updated: The time_updated of this NotificationRuleSummary.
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
