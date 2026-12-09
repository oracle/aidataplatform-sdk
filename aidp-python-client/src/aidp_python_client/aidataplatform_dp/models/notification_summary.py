# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class NotificationSummary(object):
    """
    Details of the notification to be sent to a user.
    """

    #: A constant which can be used with the notification_destinations property of a NotificationSummary.
    #: This constant has a value of "IN_APP"
    NOTIFICATION_DESTINATIONS_IN_APP = "IN_APP"

    #: A constant which can be used with the notification_destinations property of a NotificationSummary.
    #: This constant has a value of "EMAIL"
    NOTIFICATION_DESTINATIONS_EMAIL = "EMAIL"

    #: A constant which can be used with the notification_destinations property of a NotificationSummary.
    #: This constant has a value of "SLACK"
    NOTIFICATION_DESTINATIONS_SLACK = "SLACK"

    #: A constant which can be used with the lifecycle_state property of a NotificationSummary.
    #: This constant has a value of "ACTIVE"
    LIFECYCLE_STATE_ACTIVE = "ACTIVE"

    def __init__(self, **kwargs):
        """
        Initializes a new NotificationSummary object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param notification_destinations:
            The value to assign to the notification_destinations property of this NotificationSummary.
            Allowed values for items in this list are: "IN_APP", "EMAIL", "SLACK"
        :type notification_destinations: list[str]

        :param id:
            The value to assign to the id property of this NotificationSummary.
        :type id: str

        :param resource_details:
            The value to assign to the resource_details property of this NotificationSummary.
        :type resource_details: oci.aidataplatform_dp.models.ResourceDetails

        :param notification:
            The value to assign to the notification property of this NotificationSummary.
        :type notification: oci.aidataplatform_dp.models.NotificationDetails

        :param lifecycle_state:
            The value to assign to the lifecycle_state property of this NotificationSummary.
            Allowed values for this property are: "ACTIVE"
        :type lifecycle_state: str

        :param time_created:
            The value to assign to the time_created property of this NotificationSummary.
        :type time_created: datetime

        :param time_read:
            The value to assign to the time_read property of this NotificationSummary.
        :type time_read: datetime

        """
        self.swagger_types = {
            'notification_destinations': 'list[str]',
            'id': 'str',
            'resource_details': 'ResourceDetails',
            'notification': 'NotificationDetails',
            'lifecycle_state': 'str',
            'time_created': 'datetime',
            'time_read': 'datetime'
        }
        self.attribute_map = {
            'notification_destinations': 'notificationDestinations',
            'id': 'id',
            'resource_details': 'resourceDetails',
            'notification': 'notification',
            'lifecycle_state': 'lifecycleState',
            'time_created': 'timeCreated',
            'time_read': 'timeRead'
        }
        self._notification_destinations = None
        self._id = None
        self._resource_details = None
        self._notification = None
        self._lifecycle_state = None
        self._time_created = None
        self._time_read = None

    @property
    def notification_destinations(self):
        """
        Gets the notification_destinations of this NotificationSummary.
        Deduplicated routing channels for this event, not delivery-success status. An empty
        list records a suppressed event. Channels reflect the saved rule evaluation decision.

        Allowed values for items in this list are: "IN_APP", "EMAIL", "SLACK"


        :return: The notification_destinations of this NotificationSummary.
        :rtype: list[str]
        """
        return self._notification_destinations

    @notification_destinations.setter
    def notification_destinations(self, notification_destinations):
        """
        Sets the notification_destinations of this NotificationSummary.
        Deduplicated routing channels for this event, not delivery-success status. An empty
        list records a suppressed event. Channels reflect the saved rule evaluation decision.


        :param notification_destinations: The notification_destinations of this NotificationSummary.
        :type: list[str]
        """
        allowed_values = ["IN_APP", "EMAIL", "SLACK"]
        
        if notification_destinations and notification_destinations is not NONE_SENTINEL:
            for value in notification_destinations:
                if not value_allowed_none_or_none_sentinel(value, allowed_values):
                    raise ValueError(
                        f"Invalid value for `notification_destinations`, must be None or one of {allowed_values}"
                    )
        self._notification_destinations = notification_destinations

    @property
    def id(self):
        """
        Gets the id of this NotificationSummary.
        The id of the notification.


        :return: The id of this NotificationSummary.
        :rtype: str
        """
        return self._id

    @id.setter
    def id(self, id):
        """
        Sets the id of this NotificationSummary.
        The id of the notification.


        :param id: The id of this NotificationSummary.
        :type: str
        """
        self._id = id

    @property
    def resource_details(self):
        """
        Gets the resource_details of this NotificationSummary.

        :return: The resource_details of this NotificationSummary.
        :rtype: oci.aidataplatform_dp.models.ResourceDetails
        """
        return self._resource_details

    @resource_details.setter
    def resource_details(self, resource_details):
        """
        Sets the resource_details of this NotificationSummary.

        :param resource_details: The resource_details of this NotificationSummary.
        :type: oci.aidataplatform_dp.models.ResourceDetails
        """
        self._resource_details = resource_details

    @property
    def notification(self):
        """
        Gets the notification of this NotificationSummary.

        :return: The notification of this NotificationSummary.
        :rtype: oci.aidataplatform_dp.models.NotificationDetails
        """
        return self._notification

    @notification.setter
    def notification(self, notification):
        """
        Sets the notification of this NotificationSummary.

        :param notification: The notification of this NotificationSummary.
        :type: oci.aidataplatform_dp.models.NotificationDetails
        """
        self._notification = notification

    @property
    def lifecycle_state(self):
        """
        Gets the lifecycle_state of this NotificationSummary.
        The current state of the Data Lake Workspace.

        Allowed values for this property are: "ACTIVE"


        :return: The lifecycle_state of this NotificationSummary.
        :rtype: str
        """
        return self._lifecycle_state

    @lifecycle_state.setter
    def lifecycle_state(self, lifecycle_state):
        """
        Sets the lifecycle_state of this NotificationSummary.
        The current state of the Data Lake Workspace.


        :param lifecycle_state: The lifecycle_state of this NotificationSummary.
        :type: str
        """
        allowed_values = ["ACTIVE"]
        if not value_allowed_none_or_none_sentinel(lifecycle_state, allowed_values):
            raise ValueError(
                f"Invalid value for `lifecycle_state`, must be None or one of {allowed_values}"
            )
        self._lifecycle_state = lifecycle_state

    @property
    def time_created(self):
        """
        Gets the time_created of this NotificationSummary.
        Timestamp when the notification was created.


        :return: The time_created of this NotificationSummary.
        :rtype: datetime
        """
        return self._time_created

    @time_created.setter
    def time_created(self, time_created):
        """
        Sets the time_created of this NotificationSummary.
        Timestamp when the notification was created.


        :param time_created: The time_created of this NotificationSummary.
        :type: datetime
        """
        self._time_created = time_created

    @property
    def time_read(self):
        """
        Gets the time_read of this NotificationSummary.
        Timestamp when the notification was read, it is only set after the Global Notifications tab is opened or mark-all-notifications-read is set as true.


        :return: The time_read of this NotificationSummary.
        :rtype: datetime
        """
        return self._time_read

    @time_read.setter
    def time_read(self, time_read):
        """
        Sets the time_read of this NotificationSummary.
        Timestamp when the notification was read, it is only set after the Global Notifications tab is opened or mark-all-notifications-read is set as true.


        :param time_read: The time_read of this NotificationSummary.
        :type: datetime
        """
        self._time_read = time_read

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
