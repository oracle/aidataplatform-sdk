# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OntologyProjectIndexStatusDetails(object):
    """
    Search-index build progress for the published ontology of a publish status row. DFL schedules an index import when a publish registers a natural-language binding, and its background crawler rebuilds the index when the deployed ontology changes; this reflects the most recent known state of that work.
    """

    #: A constant which can be used with the lifecycle_state property of a OntologyProjectIndexStatusDetails.
    #: This constant has a value of "NOT_SCHEDULED"
    LIFECYCLE_STATE_NOT_SCHEDULED = "NOT_SCHEDULED"

    #: A constant which can be used with the lifecycle_state property of a OntologyProjectIndexStatusDetails.
    #: This constant has a value of "QUEUED"
    LIFECYCLE_STATE_QUEUED = "QUEUED"

    #: A constant which can be used with the lifecycle_state property of a OntologyProjectIndexStatusDetails.
    #: This constant has a value of "RUNNING"
    LIFECYCLE_STATE_RUNNING = "RUNNING"

    #: A constant which can be used with the lifecycle_state property of a OntologyProjectIndexStatusDetails.
    #: This constant has a value of "SUCCEEDED"
    LIFECYCLE_STATE_SUCCEEDED = "SUCCEEDED"

    #: A constant which can be used with the lifecycle_state property of a OntologyProjectIndexStatusDetails.
    #: This constant has a value of "FAILED"
    LIFECYCLE_STATE_FAILED = "FAILED"

    def __init__(self, **kwargs):
        """
        Initializes a new OntologyProjectIndexStatusDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param lifecycle_state:
            The value to assign to the lifecycle_state property of this OntologyProjectIndexStatusDetails.
            Allowed values for this property are: "NOT_SCHEDULED", "QUEUED", "RUNNING", "SUCCEEDED", "FAILED"
        :type lifecycle_state: str

        :param phase:
            The value to assign to the phase property of this OntologyProjectIndexStatusDetails.
        :type phase: str

        :param progress_percent:
            The value to assign to the progress_percent property of this OntologyProjectIndexStatusDetails.
        :type progress_percent: int

        :param time_updated:
            The value to assign to the time_updated property of this OntologyProjectIndexStatusDetails.
        :type time_updated: datetime

        """
        self.swagger_types = {
            'lifecycle_state': 'str',
            'phase': 'str',
            'progress_percent': 'int',
            'time_updated': 'datetime'
        }
        self.attribute_map = {
            'lifecycle_state': 'lifecycleState',
            'phase': 'phase',
            'progress_percent': 'progressPercent',
            'time_updated': 'timeUpdated'
        }
        self._lifecycle_state = None
        self._phase = None
        self._progress_percent = None
        self._time_updated = None

    @property
    def lifecycle_state(self):
        """
        Gets the lifecycle_state of this OntologyProjectIndexStatusDetails.
        Lifecycle of the most recent index build. NOT_SCHEDULED means the publish completed but no index build could be queued; DFL's background crawler schedules one later.

        Allowed values for this property are: "NOT_SCHEDULED", "QUEUED", "RUNNING", "SUCCEEDED", "FAILED"


        :return: The lifecycle_state of this OntologyProjectIndexStatusDetails.
        :rtype: str
        """
        return self._lifecycle_state

    @lifecycle_state.setter
    def lifecycle_state(self, lifecycle_state):
        """
        Sets the lifecycle_state of this OntologyProjectIndexStatusDetails.
        Lifecycle of the most recent index build. NOT_SCHEDULED means the publish completed but no index build could be queued; DFL's background crawler schedules one later.


        :param lifecycle_state: The lifecycle_state of this OntologyProjectIndexStatusDetails.
        :type: str
        """
        allowed_values = ["NOT_SCHEDULED", "QUEUED", "RUNNING", "SUCCEEDED", "FAILED"]
        if not value_allowed_none_or_none_sentinel(lifecycle_state, allowed_values):
            raise ValueError(
                f"Invalid value for `lifecycle_state`, must be None or one of {allowed_values}"
            )
        self._lifecycle_state = lifecycle_state

    @property
    def phase(self):
        """
        Gets the phase of this OntologyProjectIndexStatusDetails.
        DFL-reported build phase, for example queued, cards, embedding, or publish.


        :return: The phase of this OntologyProjectIndexStatusDetails.
        :rtype: str
        """
        return self._phase

    @phase.setter
    def phase(self, phase):
        """
        Sets the phase of this OntologyProjectIndexStatusDetails.
        DFL-reported build phase, for example queued, cards, embedding, or publish.


        :param phase: The phase of this OntologyProjectIndexStatusDetails.
        :type: str
        """
        self._phase = phase

    @property
    def progress_percent(self):
        """
        Gets the progress_percent of this OntologyProjectIndexStatusDetails.
        Progress of the most recent index build as a whole percentage, 0 to 100. A completed build reports 100; absent while the build has not reported a measurable total yet.


        :return: The progress_percent of this OntologyProjectIndexStatusDetails.
        :rtype: int
        """
        return self._progress_percent

    @progress_percent.setter
    def progress_percent(self, progress_percent):
        """
        Sets the progress_percent of this OntologyProjectIndexStatusDetails.
        Progress of the most recent index build as a whole percentage, 0 to 100. A completed build reports 100; absent while the build has not reported a measurable total yet.


        :param progress_percent: The progress_percent of this OntologyProjectIndexStatusDetails.
        :type: int
        """
        self._progress_percent = progress_percent

    @property
    def time_updated(self):
        """
        Gets the time_updated of this OntologyProjectIndexStatusDetails.
        When OMS last refreshed this state from DFL.


        :return: The time_updated of this OntologyProjectIndexStatusDetails.
        :rtype: datetime
        """
        return self._time_updated

    @time_updated.setter
    def time_updated(self, time_updated):
        """
        Sets the time_updated of this OntologyProjectIndexStatusDetails.
        When OMS last refreshed this state from DFL.


        :param time_updated: The time_updated of this OntologyProjectIndexStatusDetails.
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
