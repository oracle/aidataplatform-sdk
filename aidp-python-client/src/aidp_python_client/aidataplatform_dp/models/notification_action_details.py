# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class NotificationActionDetails(object):
    """
    The request payload to perform an action on notifications.
    """

    #: A constant which can be used with the action property of a NotificationActionDetails.
    #: This constant has a value of "SENT"
    ACTION_SENT = "SENT"

    #: A constant which can be used with the action property of a NotificationActionDetails.
    #: This constant has a value of "READ"
    ACTION_READ = "READ"

    def __init__(self, **kwargs):
        """
        Initializes a new NotificationActionDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param ids:
            The value to assign to the ids property of this NotificationActionDetails.
        :type ids: list[str]

        :param action:
            The value to assign to the action property of this NotificationActionDetails.
            Allowed values for this property are: "SENT", "READ"
        :type action: str

        """
        self.swagger_types = {
            'ids': 'list[str]',
            'action': 'str'
        }
        self.attribute_map = {
            'ids': 'ids',
            'action': 'action'
        }
        self._ids = None
        self._action = None

    @property
    def ids(self):
        """
        **[Required]** Gets the ids of this NotificationActionDetails.
        The list of notification IDs to perform the action on.


        :return: The ids of this NotificationActionDetails.
        :rtype: list[str]
        """
        return self._ids

    @ids.setter
    def ids(self, ids):
        """
        Sets the ids of this NotificationActionDetails.
        The list of notification IDs to perform the action on.


        :param ids: The ids of this NotificationActionDetails.
        :type: list[str]
        """
        self._ids = ids

    @property
    def action(self):
        """
        **[Required]** Gets the action of this NotificationActionDetails.
        The action to be performed (e.g., sent, read).

        Allowed values for this property are: "SENT", "READ"


        :return: The action of this NotificationActionDetails.
        :rtype: str
        """
        return self._action

    @action.setter
    def action(self, action):
        """
        Sets the action of this NotificationActionDetails.
        The action to be performed (e.g., sent, read).


        :param action: The action of this NotificationActionDetails.
        :type: str
        """
        allowed_values = ["SENT", "READ"]
        if not value_allowed_none_or_none_sentinel(action, allowed_values):
            raise ValueError(
                f"Invalid value for `action`, must be None or one of {allowed_values}"
            )
        self._action = action

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
