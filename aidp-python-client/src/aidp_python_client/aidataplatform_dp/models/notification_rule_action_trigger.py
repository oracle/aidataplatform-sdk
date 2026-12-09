# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class NotificationRuleActionTrigger(object):
    """
    An operation and optional statuses that trigger a rule. Triggers are combined with OR.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new NotificationRuleActionTrigger object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param operation_type:
            The value to assign to the operation_type property of this NotificationRuleActionTrigger.
        :type operation_type: str

        :param operation_statuses:
            The value to assign to the operation_statuses property of this NotificationRuleActionTrigger.
        :type operation_statuses: list[str]

        """
        self.swagger_types = {
            'operation_type': 'str',
            'operation_statuses': 'list[str]'
        }
        self.attribute_map = {
            'operation_type': 'operationType',
            'operation_statuses': 'operationStatuses'
        }
        self._operation_type = None
        self._operation_statuses = None

    @property
    def operation_type(self):
        """
        **[Required]** Gets the operation_type of this NotificationRuleActionTrigger.
        Operation identifier emitted by the notification producer, including SYSTEM for system-generated events. Validated for the selected resource types.


        :return: The operation_type of this NotificationRuleActionTrigger.
        :rtype: str
        """
        return self._operation_type

    @operation_type.setter
    def operation_type(self, operation_type):
        """
        Sets the operation_type of this NotificationRuleActionTrigger.
        Operation identifier emitted by the notification producer, including SYSTEM for system-generated events. Validated for the selected resource types.


        :param operation_type: The operation_type of this NotificationRuleActionTrigger.
        :type: str
        """
        self._operation_type = operation_type

    @property
    def operation_statuses(self):
        """
        Gets the operation_statuses of this NotificationRuleActionTrigger.
        Matching operation statuses from event metadata, including ERROR or WARNING for SYSTEM events. Omit to match all statuses for the operation.


        :return: The operation_statuses of this NotificationRuleActionTrigger.
        :rtype: list[str]
        """
        return self._operation_statuses

    @operation_statuses.setter
    def operation_statuses(self, operation_statuses):
        """
        Sets the operation_statuses of this NotificationRuleActionTrigger.
        Matching operation statuses from event metadata, including ERROR or WARNING for SYSTEM events. Omit to match all statuses for the operation.


        :param operation_statuses: The operation_statuses of this NotificationRuleActionTrigger.
        :type: list[str]
        """
        self._operation_statuses = operation_statuses

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
