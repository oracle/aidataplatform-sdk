# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class MetadataDetails(object):
    """
    Metadata related to the notification.
    """

    #: A constant which can be used with the audience_type property of a MetadataDetails.
    #: This constant has a value of "USER"
    AUDIENCE_TYPE_USER = "USER"

    #: A constant which can be used with the audience_type property of a MetadataDetails.
    #: This constant has a value of "ADMIN"
    AUDIENCE_TYPE_ADMIN = "ADMIN"

    #: A constant which can be used with the stickiness_type property of a MetadataDetails.
    #: This constant has a value of "TRANSIENT"
    STICKINESS_TYPE_TRANSIENT = "TRANSIENT"

    #: A constant which can be used with the operation_status property of a MetadataDetails.
    #: This constant has a value of "SUCCESS"
    OPERATION_STATUS_SUCCESS = "SUCCESS"

    #: A constant which can be used with the operation_status property of a MetadataDetails.
    #: This constant has a value of "FAILED"
    OPERATION_STATUS_FAILED = "FAILED"

    #: A constant which can be used with the operation_status property of a MetadataDetails.
    #: This constant has a value of "WARNING"
    OPERATION_STATUS_WARNING = "WARNING"

    #: A constant which can be used with the operation_status property of a MetadataDetails.
    #: This constant has a value of "ERROR"
    OPERATION_STATUS_ERROR = "ERROR"

    def __init__(self, **kwargs):
        """
        Initializes a new MetadataDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param audience_type:
            The value to assign to the audience_type property of this MetadataDetails.
            Allowed values for this property are: "USER", "ADMIN"
        :type audience_type: str

        :param stickiness_type:
            The value to assign to the stickiness_type property of this MetadataDetails.
            Allowed values for this property are: "TRANSIENT"
        :type stickiness_type: str

        :param operation_type:
            The value to assign to the operation_type property of this MetadataDetails.
        :type operation_type: str

        :param operation_status:
            The value to assign to the operation_status property of this MetadataDetails.
            Allowed values for this property are: "SUCCESS", "FAILED", "WARNING", "ERROR"
        :type operation_status: str

        """
        self.swagger_types = {
            'audience_type': 'str',
            'stickiness_type': 'str',
            'operation_type': 'str',
            'operation_status': 'str'
        }
        self.attribute_map = {
            'audience_type': 'audienceType',
            'stickiness_type': 'stickinessType',
            'operation_type': 'operationType',
            'operation_status': 'operationStatus'
        }
        self._audience_type = None
        self._stickiness_type = None
        self._operation_type = None
        self._operation_status = None

    @property
    def audience_type(self):
        """
        Gets the audience_type of this MetadataDetails.
        Type of audience for the notification.

        Allowed values for this property are: "USER", "ADMIN"


        :return: The audience_type of this MetadataDetails.
        :rtype: str
        """
        return self._audience_type

    @audience_type.setter
    def audience_type(self, audience_type):
        """
        Sets the audience_type of this MetadataDetails.
        Type of audience for the notification.


        :param audience_type: The audience_type of this MetadataDetails.
        :type: str
        """
        allowed_values = ["USER", "ADMIN"]
        if not value_allowed_none_or_none_sentinel(audience_type, allowed_values):
            raise ValueError(
                f"Invalid value for `audience_type`, must be None or one of {allowed_values}"
            )
        self._audience_type = audience_type

    @property
    def stickiness_type(self):
        """
        Gets the stickiness_type of this MetadataDetails.
        Depicts if the local toast should close (transient) on its own in some time.

        Allowed values for this property are: "TRANSIENT"


        :return: The stickiness_type of this MetadataDetails.
        :rtype: str
        """
        return self._stickiness_type

    @stickiness_type.setter
    def stickiness_type(self, stickiness_type):
        """
        Sets the stickiness_type of this MetadataDetails.
        Depicts if the local toast should close (transient) on its own in some time.


        :param stickiness_type: The stickiness_type of this MetadataDetails.
        :type: str
        """
        allowed_values = ["TRANSIENT"]
        if not value_allowed_none_or_none_sentinel(stickiness_type, allowed_values):
            raise ValueError(
                f"Invalid value for `stickiness_type`, must be None or one of {allowed_values}"
            )
        self._stickiness_type = stickiness_type

    @property
    def operation_type(self):
        """
        Gets the operation_type of this MetadataDetails.
        Type of operation that triggered the notification.


        :return: The operation_type of this MetadataDetails.
        :rtype: str
        """
        return self._operation_type

    @operation_type.setter
    def operation_type(self, operation_type):
        """
        Sets the operation_type of this MetadataDetails.
        Type of operation that triggered the notification.


        :param operation_type: The operation_type of this MetadataDetails.
        :type: str
        """
        self._operation_type = operation_type

    @property
    def operation_status(self):
        """
        Gets the operation_status of this MetadataDetails.
        Type of audience for the notification.

        Allowed values for this property are: "SUCCESS", "FAILED", "WARNING", "ERROR"


        :return: The operation_status of this MetadataDetails.
        :rtype: str
        """
        return self._operation_status

    @operation_status.setter
    def operation_status(self, operation_status):
        """
        Sets the operation_status of this MetadataDetails.
        Type of audience for the notification.


        :param operation_status: The operation_status of this MetadataDetails.
        :type: str
        """
        allowed_values = ["SUCCESS", "FAILED", "WARNING", "ERROR"]
        if not value_allowed_none_or_none_sentinel(operation_status, allowed_values):
            raise ValueError(
                f"Invalid value for `operation_status`, must be None or one of {allowed_values}"
            )
        self._operation_status = operation_status

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
