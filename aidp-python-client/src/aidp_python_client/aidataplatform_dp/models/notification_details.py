# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class NotificationDetails(object):
    """
    Details of the notification content and metadata.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new NotificationDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param message:
            The value to assign to the message property of this NotificationDetails.
        :type message: str

        :param metadata:
            The value to assign to the metadata property of this NotificationDetails.
        :type metadata: oci.aidataplatform_dp.models.MetadataDetails

        """
        self.swagger_types = {
            'message': 'str',
            'metadata': 'MetadataDetails'
        }
        self.attribute_map = {
            'message': 'message',
            'metadata': 'metadata'
        }
        self._message = None
        self._metadata = None

    @property
    def message(self):
        """
        Gets the message of this NotificationDetails.
        The notification content.


        :return: The message of this NotificationDetails.
        :rtype: str
        """
        return self._message

    @message.setter
    def message(self, message):
        """
        Sets the message of this NotificationDetails.
        The notification content.


        :param message: The message of this NotificationDetails.
        :type: str
        """
        self._message = message

    @property
    def metadata(self):
        """
        Gets the metadata of this NotificationDetails.

        :return: The metadata of this NotificationDetails.
        :rtype: oci.aidataplatform_dp.models.MetadataDetails
        """
        return self._metadata

    @metadata.setter
    def metadata(self, metadata):
        """
        Sets the metadata of this NotificationDetails.

        :param metadata: The metadata of this NotificationDetails.
        :type: oci.aidataplatform_dp.models.MetadataDetails
        """
        self._metadata = metadata

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
