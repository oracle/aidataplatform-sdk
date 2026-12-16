# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class CreateNotificationRuleDetails(object):
    """
    Configuration for a new notification rule. Caller identity supplies ownership and audit fields.
    """

    #: A constant which can be used with the notification_type property of a CreateNotificationRuleDetails.
    #: This constant has a value of "JOB"
    NOTIFICATION_TYPE_JOB = "JOB"

    #: A constant which can be used with the notification_type property of a CreateNotificationRuleDetails.
    #: This constant has a value of "USAGE"
    NOTIFICATION_TYPE_USAGE = "USAGE"

    #: A constant which can be used with the notification_type property of a CreateNotificationRuleDetails.
    #: This constant has a value of "THRESHOLD"
    NOTIFICATION_TYPE_THRESHOLD = "THRESHOLD"

    #: A constant which can be used with the notification_type property of a CreateNotificationRuleDetails.
    #: This constant has a value of "RESOURCE"
    NOTIFICATION_TYPE_RESOURCE = "RESOURCE"

    #: A constant which can be used with the audience_type property of a CreateNotificationRuleDetails.
    #: This constant has a value of "USER"
    AUDIENCE_TYPE_USER = "USER"

    #: A constant which can be used with the audience_type property of a CreateNotificationRuleDetails.
    #: This constant has a value of "ADMIN"
    AUDIENCE_TYPE_ADMIN = "ADMIN"

    def __init__(self, **kwargs):
        """
        Initializes a new CreateNotificationRuleDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param workspace_key:
            The value to assign to the workspace_key property of this CreateNotificationRuleDetails.
        :type workspace_key: str

        :param display_name:
            The value to assign to the display_name property of this CreateNotificationRuleDetails.
        :type display_name: str

        :param description:
            The value to assign to the description property of this CreateNotificationRuleDetails.
        :type description: str

        :param notification_type:
            The value to assign to the notification_type property of this CreateNotificationRuleDetails.
            Allowed values for this property are: "JOB", "USAGE", "THRESHOLD", "RESOURCE"
        :type notification_type: str

        :param audience_type:
            The value to assign to the audience_type property of this CreateNotificationRuleDetails.
            Allowed values for this property are: "USER", "ADMIN"
        :type audience_type: str

        :param rule_definition:
            The value to assign to the rule_definition property of this CreateNotificationRuleDetails.
        :type rule_definition: oci.aidataplatform_dp.models.NotificationRuleDefinition

        :param destination_keys:
            The value to assign to the destination_keys property of this CreateNotificationRuleDetails.
        :type destination_keys: list[str]

        :param is_enabled:
            The value to assign to the is_enabled property of this CreateNotificationRuleDetails.
        :type is_enabled: bool

        """
        self.swagger_types = {
            'workspace_key': 'str',
            'display_name': 'str',
            'description': 'str',
            'notification_type': 'str',
            'audience_type': 'str',
            'rule_definition': 'NotificationRuleDefinition',
            'destination_keys': 'list[str]',
            'is_enabled': 'bool'
        }
        self.attribute_map = {
            'workspace_key': 'workspaceKey',
            'display_name': 'displayName',
            'description': 'description',
            'notification_type': 'notificationType',
            'audience_type': 'audienceType',
            'rule_definition': 'ruleDefinition',
            'destination_keys': 'destinationKeys',
            'is_enabled': 'isEnabled'
        }
        self._workspace_key = None
        self._display_name = None
        self._description = None
        self._notification_type = None
        self._audience_type = None
        self._rule_definition = None
        self._destination_keys = None
        self._is_enabled = None

    @property
    def workspace_key(self):
        """
        Gets the workspace_key of this CreateNotificationRuleDetails.
        Workspace scope. Omitted or null for data-lake-wide scope. Immutable after creation.


        :return: The workspace_key of this CreateNotificationRuleDetails.
        :rtype: str
        """
        return self._workspace_key

    @workspace_key.setter
    def workspace_key(self, workspace_key):
        """
        Sets the workspace_key of this CreateNotificationRuleDetails.
        Workspace scope. Omitted or null for data-lake-wide scope. Immutable after creation.


        :param workspace_key: The workspace_key of this CreateNotificationRuleDetails.
        :type: str
        """
        self._workspace_key = workspace_key

    @property
    def display_name(self):
        """
        **[Required]** Gets the display_name of this CreateNotificationRuleDetails.
        Nonblank display name, at most 255 UTF-8 bytes.


        :return: The display_name of this CreateNotificationRuleDetails.
        :rtype: str
        """
        return self._display_name

    @display_name.setter
    def display_name(self, display_name):
        """
        Sets the display_name of this CreateNotificationRuleDetails.
        Nonblank display name, at most 255 UTF-8 bytes.


        :param display_name: The display_name of this CreateNotificationRuleDetails.
        :type: str
        """
        self._display_name = display_name

    @property
    def description(self):
        """
        Gets the description of this CreateNotificationRuleDetails.
        Optional description, at most 1000 UTF-8 bytes. An empty string clears it on update.


        :return: The description of this CreateNotificationRuleDetails.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this CreateNotificationRuleDetails.
        Optional description, at most 1000 UTF-8 bytes. An empty string clears it on update.


        :param description: The description of this CreateNotificationRuleDetails.
        :type: str
        """
        self._description = description

    @property
    def notification_type(self):
        """
        **[Required]** Gets the notification_type of this CreateNotificationRuleDetails.
        Notification category.

        Allowed values for this property are: "JOB", "USAGE", "THRESHOLD", "RESOURCE"


        :return: The notification_type of this CreateNotificationRuleDetails.
        :rtype: str
        """
        return self._notification_type

    @notification_type.setter
    def notification_type(self, notification_type):
        """
        Sets the notification_type of this CreateNotificationRuleDetails.
        Notification category.


        :param notification_type: The notification_type of this CreateNotificationRuleDetails.
        :type: str
        """
        allowed_values = ["JOB", "USAGE", "THRESHOLD", "RESOURCE"]
        if not value_allowed_none_or_none_sentinel(notification_type, allowed_values):
            raise ValueError(
                f"Invalid value for `notification_type`, must be None or one of {allowed_values}"
            )
        self._notification_type = notification_type

    @property
    def audience_type(self):
        """
        **[Required]** Gets the audience_type of this CreateNotificationRuleDetails.
        Notification audience. ADMIN requires administrative authorization.

        Allowed values for this property are: "USER", "ADMIN"


        :return: The audience_type of this CreateNotificationRuleDetails.
        :rtype: str
        """
        return self._audience_type

    @audience_type.setter
    def audience_type(self, audience_type):
        """
        Sets the audience_type of this CreateNotificationRuleDetails.
        Notification audience. ADMIN requires administrative authorization.


        :param audience_type: The audience_type of this CreateNotificationRuleDetails.
        :type: str
        """
        allowed_values = ["USER", "ADMIN"]
        if not value_allowed_none_or_none_sentinel(audience_type, allowed_values):
            raise ValueError(
                f"Invalid value for `audience_type`, must be None or one of {allowed_values}"
            )
        self._audience_type = audience_type

    @property
    def rule_definition(self):
        """
        **[Required]** Gets the rule_definition of this CreateNotificationRuleDetails.

        :return: The rule_definition of this CreateNotificationRuleDetails.
        :rtype: oci.aidataplatform_dp.models.NotificationRuleDefinition
        """
        return self._rule_definition

    @rule_definition.setter
    def rule_definition(self, rule_definition):
        """
        Sets the rule_definition of this CreateNotificationRuleDetails.

        :param rule_definition: The rule_definition of this CreateNotificationRuleDetails.
        :type: oci.aidataplatform_dp.models.NotificationRuleDefinition
        """
        self._rule_definition = rule_definition

    @property
    def destination_keys(self):
        """
        **[Required]** Gets the destination_keys of this CreateNotificationRuleDetails.
        References to configured destinations accessible to the caller under USER, WORKSPACE, or AIDP scope. Empty removes all destinations. Replaced in full on update. A referenced destination cannot be deleted, even when the rule is disabled.


        :return: The destination_keys of this CreateNotificationRuleDetails.
        :rtype: list[str]
        """
        return self._destination_keys

    @destination_keys.setter
    def destination_keys(self, destination_keys):
        """
        Sets the destination_keys of this CreateNotificationRuleDetails.
        References to configured destinations accessible to the caller under USER, WORKSPACE, or AIDP scope. Empty removes all destinations. Replaced in full on update. A referenced destination cannot be deleted, even when the rule is disabled.


        :param destination_keys: The destination_keys of this CreateNotificationRuleDetails.
        :type: list[str]
        """
        self._destination_keys = destination_keys

    @property
    def is_enabled(self):
        """
        Gets the is_enabled of this CreateNotificationRuleDetails.
        Whether the rule participates in notification matching. Defaults to true on creation.


        :return: The is_enabled of this CreateNotificationRuleDetails.
        :rtype: bool
        """
        return self._is_enabled

    @is_enabled.setter
    def is_enabled(self, is_enabled):
        """
        Sets the is_enabled of this CreateNotificationRuleDetails.
        Whether the rule participates in notification matching. Defaults to true on creation.


        :param is_enabled: The is_enabled of this CreateNotificationRuleDetails.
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
