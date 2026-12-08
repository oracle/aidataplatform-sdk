# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class Bundle(object):
    """
    A Bundle is a portable package containing AIDP resource definitions.
    """

    #: A constant which can be used with the lifecycle_state property of a Bundle.
    #: This constant has a value of "CREATING"
    LIFECYCLE_STATE_CREATING = "CREATING"

    #: A constant which can be used with the lifecycle_state property of a Bundle.
    #: This constant has a value of "ACTIVE"
    LIFECYCLE_STATE_ACTIVE = "ACTIVE"

    #: A constant which can be used with the lifecycle_state property of a Bundle.
    #: This constant has a value of "UPDATING"
    LIFECYCLE_STATE_UPDATING = "UPDATING"

    #: A constant which can be used with the lifecycle_state property of a Bundle.
    #: This constant has a value of "DELETING"
    LIFECYCLE_STATE_DELETING = "DELETING"

    #: A constant which can be used with the lifecycle_state property of a Bundle.
    #: This constant has a value of "DELETED"
    LIFECYCLE_STATE_DELETED = "DELETED"

    #: A constant which can be used with the operational_status property of a Bundle.
    #: This constant has a value of "READY"
    OPERATIONAL_STATUS_READY = "READY"

    #: A constant which can be used with the operational_status property of a Bundle.
    #: This constant has a value of "CREATING"
    OPERATIONAL_STATUS_CREATING = "CREATING"

    #: A constant which can be used with the operational_status property of a Bundle.
    #: This constant has a value of "UPDATING"
    OPERATIONAL_STATUS_UPDATING = "UPDATING"

    #: A constant which can be used with the operational_status property of a Bundle.
    #: This constant has a value of "PUBLISHING"
    OPERATIONAL_STATUS_PUBLISHING = "PUBLISHING"

    #: A constant which can be used with the operational_status property of a Bundle.
    #: This constant has a value of "PURGING"
    OPERATIONAL_STATUS_PURGING = "PURGING"

    #: A constant which can be used with the operational_status property of a Bundle.
    #: This constant has a value of "SYNCING"
    OPERATIONAL_STATUS_SYNCING = "SYNCING"

    #: A constant which can be used with the operational_status property of a Bundle.
    #: This constant has a value of "DELETING"
    OPERATIONAL_STATUS_DELETING = "DELETING"

    def __init__(self, **kwargs):
        """
        Initializes a new Bundle object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param key:
            The value to assign to the key property of this Bundle.
        :type key: str

        :param path:
            The value to assign to the path property of this Bundle.
        :type path: str

        :param name:
            The value to assign to the name property of this Bundle.
        :type name: str

        :param description:
            The value to assign to the description property of this Bundle.
        :type description: str

        :param lifecycle_state:
            The value to assign to the lifecycle_state property of this Bundle.
            Allowed values for this property are: "CREATING", "ACTIVE", "UPDATING", "DELETING", "DELETED", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type lifecycle_state: str

        :param operational_status:
            The value to assign to the operational_status property of this Bundle.
            Allowed values for this property are: "READY", "CREATING", "UPDATING", "PUBLISHING", "PURGING", "SYNCING", "DELETING", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type operational_status: str

        :param time_created:
            The value to assign to the time_created property of this Bundle.
        :type time_created: datetime

        """
        self.swagger_types = {
            'key': 'str',
            'path': 'str',
            'name': 'str',
            'description': 'str',
            'lifecycle_state': 'str',
            'operational_status': 'str',
            'time_created': 'datetime'
        }
        self.attribute_map = {
            'key': 'key',
            'path': 'path',
            'name': 'name',
            'description': 'description',
            'lifecycle_state': 'lifecycleState',
            'operational_status': 'operationalStatus',
            'time_created': 'timeCreated'
        }
        self._key = None
        self._path = None
        self._name = None
        self._description = None
        self._lifecycle_state = None
        self._operational_status = None
        self._time_created = None

    @property
    def key(self):
        """
        **[Required]** Gets the key of this Bundle.
        Stable bundle key returned by create or list. A move within the workspace preserves the key; a copy has its own key.


        :return: The key of this Bundle.
        :rtype: str
        """
        return self._key

    @key.setter
    def key(self, key):
        """
        Sets the key of this Bundle.
        Stable bundle key returned by create or list. A move within the workspace preserves the key; a copy has its own key.


        :param key: The key of this Bundle.
        :type: str
        """
        self._key = key

    @property
    def path(self):
        """
        Gets the path of this Bundle.
        Current complete bundle root path, such as /Workspace/team/demo.


        :return: The path of this Bundle.
        :rtype: str
        """
        return self._path

    @path.setter
    def path(self, path):
        """
        Sets the path of this Bundle.
        Current complete bundle root path, such as /Workspace/team/demo.


        :param path: The path of this Bundle.
        :type: str
        """
        self._path = path

    @property
    def name(self):
        """
        Gets the name of this Bundle.
        Name from the bundle manifest.


        :return: The name of this Bundle.
        :rtype: str
        """
        return self._name

    @name.setter
    def name(self, name):
        """
        Sets the name of this Bundle.
        Name from the bundle manifest.


        :param name: The name of this Bundle.
        :type: str
        """
        self._name = name

    @property
    def description(self):
        """
        Gets the description of this Bundle.
        Description from the bundle manifest.


        :return: The description of this Bundle.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this Bundle.
        Description from the bundle manifest.


        :param description: The description of this Bundle.
        :type: str
        """
        self._description = description

    @property
    def lifecycle_state(self):
        """
        Gets the lifecycle_state of this Bundle.
        Package lifecycle state. ACTIVE means ready for use, not necessarily published. Publish, purge, sync, and metadata updates are UPDATING; failures are reported through the async operation.

        Allowed values for this property are: "CREATING", "ACTIVE", "UPDATING", "DELETING", "DELETED", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The lifecycle_state of this Bundle.
        :rtype: str
        """
        return self._lifecycle_state

    @lifecycle_state.setter
    def lifecycle_state(self, lifecycle_state):
        """
        Sets the lifecycle_state of this Bundle.
        Package lifecycle state. ACTIVE means ready for use, not necessarily published. Publish, purge, sync, and metadata updates are UPDATING; failures are reported through the async operation.


        :param lifecycle_state: The lifecycle_state of this Bundle.
        :type: str
        """
        allowed_values = ["CREATING", "ACTIVE", "UPDATING", "DELETING", "DELETED"]
        if not value_allowed_none_or_none_sentinel(lifecycle_state, allowed_values):
            lifecycle_state = 'UNKNOWN_ENUM_VALUE'
        self._lifecycle_state = lifecycle_state

    @property
    def operational_status(self):
        """
        Gets the operational_status of this Bundle.
        Detailed package state. READY means no package operation is in progress and does not imply publication.

        Allowed values for this property are: "READY", "CREATING", "UPDATING", "PUBLISHING", "PURGING", "SYNCING", "DELETING", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The operational_status of this Bundle.
        :rtype: str
        """
        return self._operational_status

    @operational_status.setter
    def operational_status(self, operational_status):
        """
        Sets the operational_status of this Bundle.
        Detailed package state. READY means no package operation is in progress and does not imply publication.


        :param operational_status: The operational_status of this Bundle.
        :type: str
        """
        allowed_values = ["READY", "CREATING", "UPDATING", "PUBLISHING", "PURGING", "SYNCING", "DELETING"]
        if not value_allowed_none_or_none_sentinel(operational_status, allowed_values):
            operational_status = 'UNKNOWN_ENUM_VALUE'
        self._operational_status = operational_status

    @property
    def time_created(self):
        """
        Gets the time_created of this Bundle.
        Time the bundle was created.


        :return: The time_created of this Bundle.
        :rtype: datetime
        """
        return self._time_created

    @time_created.setter
    def time_created(self, time_created):
        """
        Sets the time_created of this Bundle.
        Time the bundle was created.


        :param time_created: The time_created of this Bundle.
        :type: datetime
        """
        self._time_created = time_created

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
