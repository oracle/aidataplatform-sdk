# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class BulkDeleteNotificationDetails(object):
    """
    The request payload to perform an action on notifications.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new BulkDeleteNotificationDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param keys:
            The value to assign to the keys property of this BulkDeleteNotificationDetails.
        :type keys: list[str]

        """
        self.swagger_types = {
            'keys': 'list[str]'
        }
        self.attribute_map = {
            'keys': 'keys'
        }
        self._keys = None

    @property
    def keys(self):
        """
        **[Required]** Gets the keys of this BulkDeleteNotificationDetails.
        The list of notification IDs to perform the action on.


        :return: The keys of this BulkDeleteNotificationDetails.
        :rtype: list[str]
        """
        return self._keys

    @keys.setter
    def keys(self, keys):
        """
        Sets the keys of this BulkDeleteNotificationDetails.
        The list of notification IDs to perform the action on.


        :param keys: The keys of this BulkDeleteNotificationDetails.
        :type: list[str]
        """
        self._keys = keys

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
