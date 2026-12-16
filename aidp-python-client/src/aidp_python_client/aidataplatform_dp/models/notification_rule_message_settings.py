# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class NotificationRuleMessageSettings(object):
    """
    Optional message customization for the rule. Delivery rendering remains server-managed.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new NotificationRuleMessageSettings object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param custom_message:
            The value to assign to the custom_message property of this NotificationRuleMessageSettings.
        :type custom_message: str

        """
        self.swagger_types = {
            'custom_message': 'str'
        }
        self.attribute_map = {
            'custom_message': 'customMessage'
        }
        self._custom_message = None

    @property
    def custom_message(self):
        """
        Gets the custom_message of this NotificationRuleMessageSettings.
        Custom text appended to the standard Email or Slack notification message. An omitted or blank value uses only the standard message. Distinct custom messages from rules matching the same destination are included once. The combined delivery message is limited to 4000 UTF-8 bytes and marked when truncated.


        :return: The custom_message of this NotificationRuleMessageSettings.
        :rtype: str
        """
        return self._custom_message

    @custom_message.setter
    def custom_message(self, custom_message):
        """
        Sets the custom_message of this NotificationRuleMessageSettings.
        Custom text appended to the standard Email or Slack notification message. An omitted or blank value uses only the standard message. Distinct custom messages from rules matching the same destination are included once. The combined delivery message is limited to 4000 UTF-8 bytes and marked when truncated.


        :param custom_message: The custom_message of this NotificationRuleMessageSettings.
        :type: str
        """
        self._custom_message = custom_message

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
