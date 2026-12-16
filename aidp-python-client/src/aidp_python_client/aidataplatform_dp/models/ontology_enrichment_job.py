# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OntologyEnrichmentJob(object):
    """
    OMS enrichment job and DFL ticket progress.
    """

    #: A constant which can be used with the lifecycle_state property of a OntologyEnrichmentJob.
    #: This constant has a value of "QUEUED"
    LIFECYCLE_STATE_QUEUED = "QUEUED"

    #: A constant which can be used with the lifecycle_state property of a OntologyEnrichmentJob.
    #: This constant has a value of "RUNNING"
    LIFECYCLE_STATE_RUNNING = "RUNNING"

    #: A constant which can be used with the lifecycle_state property of a OntologyEnrichmentJob.
    #: This constant has a value of "SUCCEEDED"
    LIFECYCLE_STATE_SUCCEEDED = "SUCCEEDED"

    #: A constant which can be used with the lifecycle_state property of a OntologyEnrichmentJob.
    #: This constant has a value of "FAILED"
    LIFECYCLE_STATE_FAILED = "FAILED"

    #: A constant which can be used with the lifecycle_state property of a OntologyEnrichmentJob.
    #: This constant has a value of "CANCELLED"
    LIFECYCLE_STATE_CANCELLED = "CANCELLED"

    def __init__(self, **kwargs):
        """
        Initializes a new OntologyEnrichmentJob object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param enrichment_id:
            The value to assign to the enrichment_id property of this OntologyEnrichmentJob.
        :type enrichment_id: str

        :param dfl_ticket_id:
            The value to assign to the dfl_ticket_id property of this OntologyEnrichmentJob.
        :type dfl_ticket_id: str

        :param lifecycle_state:
            The value to assign to the lifecycle_state property of this OntologyEnrichmentJob.
            Allowed values for this property are: "QUEUED", "RUNNING", "SUCCEEDED", "FAILED", "CANCELLED"
        :type lifecycle_state: str

        :param progress_completed:
            The value to assign to the progress_completed property of this OntologyEnrichmentJob.
        :type progress_completed: int

        :param progress_total:
            The value to assign to the progress_total property of this OntologyEnrichmentJob.
        :type progress_total: int

        :param current_stage:
            The value to assign to the current_stage property of this OntologyEnrichmentJob.
        :type current_stage: str

        :param error_code:
            The value to assign to the error_code property of this OntologyEnrichmentJob.
        :type error_code: str

        :param error_message:
            The value to assign to the error_message property of this OntologyEnrichmentJob.
        :type error_message: str

        """
        self.swagger_types = {
            'enrichment_id': 'str',
            'dfl_ticket_id': 'str',
            'lifecycle_state': 'str',
            'progress_completed': 'int',
            'progress_total': 'int',
            'current_stage': 'str',
            'error_code': 'str',
            'error_message': 'str'
        }
        self.attribute_map = {
            'enrichment_id': 'enrichmentId',
            'dfl_ticket_id': 'dflTicketId',
            'lifecycle_state': 'lifecycleState',
            'progress_completed': 'progressCompleted',
            'progress_total': 'progressTotal',
            'current_stage': 'currentStage',
            'error_code': 'errorCode',
            'error_message': 'errorMessage'
        }
        self._enrichment_id = None
        self._dfl_ticket_id = None
        self._lifecycle_state = None
        self._progress_completed = None
        self._progress_total = None
        self._current_stage = None
        self._error_code = None
        self._error_message = None

    @property
    def enrichment_id(self):
        """
        Gets the enrichment_id of this OntologyEnrichmentJob.

        :return: The enrichment_id of this OntologyEnrichmentJob.
        :rtype: str
        """
        return self._enrichment_id

    @enrichment_id.setter
    def enrichment_id(self, enrichment_id):
        """
        Sets the enrichment_id of this OntologyEnrichmentJob.

        :param enrichment_id: The enrichment_id of this OntologyEnrichmentJob.
        :type: str
        """
        self._enrichment_id = enrichment_id

    @property
    def dfl_ticket_id(self):
        """
        Gets the dfl_ticket_id of this OntologyEnrichmentJob.

        :return: The dfl_ticket_id of this OntologyEnrichmentJob.
        :rtype: str
        """
        return self._dfl_ticket_id

    @dfl_ticket_id.setter
    def dfl_ticket_id(self, dfl_ticket_id):
        """
        Sets the dfl_ticket_id of this OntologyEnrichmentJob.

        :param dfl_ticket_id: The dfl_ticket_id of this OntologyEnrichmentJob.
        :type: str
        """
        self._dfl_ticket_id = dfl_ticket_id

    @property
    def lifecycle_state(self):
        """
        Gets the lifecycle_state of this OntologyEnrichmentJob.
        Allowed values for this property are: "QUEUED", "RUNNING", "SUCCEEDED", "FAILED", "CANCELLED"


        :return: The lifecycle_state of this OntologyEnrichmentJob.
        :rtype: str
        """
        return self._lifecycle_state

    @lifecycle_state.setter
    def lifecycle_state(self, lifecycle_state):
        """
        Sets the lifecycle_state of this OntologyEnrichmentJob.

        :param lifecycle_state: The lifecycle_state of this OntologyEnrichmentJob.
        :type: str
        """
        allowed_values = ["QUEUED", "RUNNING", "SUCCEEDED", "FAILED", "CANCELLED"]
        if not value_allowed_none_or_none_sentinel(lifecycle_state, allowed_values):
            raise ValueError(
                f"Invalid value for `lifecycle_state`, must be None or one of {allowed_values}"
            )
        self._lifecycle_state = lifecycle_state

    @property
    def progress_completed(self):
        """
        Gets the progress_completed of this OntologyEnrichmentJob.

        :return: The progress_completed of this OntologyEnrichmentJob.
        :rtype: int
        """
        return self._progress_completed

    @progress_completed.setter
    def progress_completed(self, progress_completed):
        """
        Sets the progress_completed of this OntologyEnrichmentJob.

        :param progress_completed: The progress_completed of this OntologyEnrichmentJob.
        :type: int
        """
        self._progress_completed = progress_completed

    @property
    def progress_total(self):
        """
        Gets the progress_total of this OntologyEnrichmentJob.

        :return: The progress_total of this OntologyEnrichmentJob.
        :rtype: int
        """
        return self._progress_total

    @progress_total.setter
    def progress_total(self, progress_total):
        """
        Sets the progress_total of this OntologyEnrichmentJob.

        :param progress_total: The progress_total of this OntologyEnrichmentJob.
        :type: int
        """
        self._progress_total = progress_total

    @property
    def current_stage(self):
        """
        Gets the current_stage of this OntologyEnrichmentJob.

        :return: The current_stage of this OntologyEnrichmentJob.
        :rtype: str
        """
        return self._current_stage

    @current_stage.setter
    def current_stage(self, current_stage):
        """
        Sets the current_stage of this OntologyEnrichmentJob.

        :param current_stage: The current_stage of this OntologyEnrichmentJob.
        :type: str
        """
        self._current_stage = current_stage

    @property
    def error_code(self):
        """
        Gets the error_code of this OntologyEnrichmentJob.

        :return: The error_code of this OntologyEnrichmentJob.
        :rtype: str
        """
        return self._error_code

    @error_code.setter
    def error_code(self, error_code):
        """
        Sets the error_code of this OntologyEnrichmentJob.

        :param error_code: The error_code of this OntologyEnrichmentJob.
        :type: str
        """
        self._error_code = error_code

    @property
    def error_message(self):
        """
        Gets the error_message of this OntologyEnrichmentJob.

        :return: The error_message of this OntologyEnrichmentJob.
        :rtype: str
        """
        return self._error_message

    @error_message.setter
    def error_message(self, error_message):
        """
        Sets the error_message of this OntologyEnrichmentJob.

        :param error_message: The error_message of this OntologyEnrichmentJob.
        :type: str
        """
        self._error_message = error_message

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
