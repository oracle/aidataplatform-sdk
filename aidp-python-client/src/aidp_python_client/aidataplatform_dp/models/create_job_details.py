# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class CreateJobDetails(object):
    """
    The data to create a job.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new CreateJobDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param run_as:
            The value to assign to the run_as property of this CreateJobDetails.
        :type run_as: str

        :param name:
            The value to assign to the name property of this CreateJobDetails.
        :type name: str

        :param description:
            The value to assign to the description property of this CreateJobDetails.
        :type description: str

        :param schedule:
            The value to assign to the schedule property of this CreateJobDetails.
        :type schedule: oci.aidataplatform_dp.models.Schedule

        :param continuous:
            The value to assign to the continuous property of this CreateJobDetails.
        :type continuous: oci.aidataplatform_dp.models.Continuous

        :param max_concurrent_runs:
            The value to assign to the max_concurrent_runs property of this CreateJobDetails.
        :type max_concurrent_runs: int

        :param git_config:
            The value to assign to the git_config property of this CreateJobDetails.
        :type git_config: oci.aidataplatform_dp.models.GitConfig

        :param queue:
            The value to assign to the queue property of this CreateJobDetails.
        :type queue: oci.aidataplatform_dp.models.Queue

        :param is_job_run_queuing_enabled:
            The value to assign to the is_job_run_queuing_enabled property of this CreateJobDetails.
        :type is_job_run_queuing_enabled: bool

        :param job_clusters:
            The value to assign to the job_clusters property of this CreateJobDetails.
        :type job_clusters: list[oci.aidataplatform_dp.models.JobCluster]

        :param path:
            The value to assign to the path property of this CreateJobDetails.
        :type path: str

        :param tasks:
            The value to assign to the tasks property of this CreateJobDetails.
        :type tasks: list[oci.aidataplatform_dp.models.Task]

        :param parameters:
            The value to assign to the parameters property of this CreateJobDetails.
        :type parameters: list[oci.aidataplatform_dp.models.Parameter]

        :param timeout_seconds:
            The value to assign to the timeout_seconds property of this CreateJobDetails.
        :type timeout_seconds: int

        """
        self.swagger_types = {
            'run_as': 'str',
            'name': 'str',
            'description': 'str',
            'schedule': 'Schedule',
            'continuous': 'Continuous',
            'max_concurrent_runs': 'int',
            'git_config': 'GitConfig',
            'queue': 'Queue',
            'is_job_run_queuing_enabled': 'bool',
            'job_clusters': 'list[JobCluster]',
            'path': 'str',
            'tasks': 'list[Task]',
            'parameters': 'list[Parameter]',
            'timeout_seconds': 'int'
        }
        self.attribute_map = {
            'run_as': 'runAs',
            'name': 'name',
            'description': 'description',
            'schedule': 'schedule',
            'continuous': 'continuous',
            'max_concurrent_runs': 'maxConcurrentRuns',
            'git_config': 'gitConfig',
            'queue': 'queue',
            'is_job_run_queuing_enabled': 'isJobRunQueuingEnabled',
            'job_clusters': 'jobClusters',
            'path': 'path',
            'tasks': 'tasks',
            'parameters': 'parameters',
            'timeout_seconds': 'timeoutSeconds'
        }
        self._run_as = None
        self._name = None
        self._description = None
        self._schedule = None
        self._continuous = None
        self._max_concurrent_runs = None
        self._git_config = None
        self._queue = None
        self._is_job_run_queuing_enabled = None
        self._job_clusters = None
        self._path = None
        self._tasks = None
        self._parameters = None
        self._timeout_seconds = None

    @property
    def run_as(self):
        """
        Gets the run_as of this CreateJobDetails.
        This points to the user or service account executing the job.


        :return: The run_as of this CreateJobDetails.
        :rtype: str
        """
        return self._run_as

    @run_as.setter
    def run_as(self, run_as):
        """
        Sets the run_as of this CreateJobDetails.
        This points to the user or service account executing the job.


        :param run_as: The run_as of this CreateJobDetails.
        :type: str
        """
        self._run_as = run_as

    @property
    def name(self):
        """
        **[Required]** Gets the name of this CreateJobDetails.
        A user-friendly name. Does not have to be unique, and is changeable.


        :return: The name of this CreateJobDetails.
        :rtype: str
        """
        return self._name

    @name.setter
    def name(self, name):
        """
        Sets the name of this CreateJobDetails.
        A user-friendly name. Does not have to be unique, and is changeable.


        :param name: The name of this CreateJobDetails.
        :type: str
        """
        self._name = name

    @property
    def description(self):
        """
        Gets the description of this CreateJobDetails.
        A description for the job.


        :return: The description of this CreateJobDetails.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this CreateJobDetails.
        A description for the job.


        :param description: The description of this CreateJobDetails.
        :type: str
        """
        self._description = description

    @property
    def schedule(self):
        """
        Gets the schedule of this CreateJobDetails.

        :return: The schedule of this CreateJobDetails.
        :rtype: oci.aidataplatform_dp.models.Schedule
        """
        return self._schedule

    @schedule.setter
    def schedule(self, schedule):
        """
        Sets the schedule of this CreateJobDetails.

        :param schedule: The schedule of this CreateJobDetails.
        :type: oci.aidataplatform_dp.models.Schedule
        """
        self._schedule = schedule

    @property
    def continuous(self):
        """
        Gets the continuous of this CreateJobDetails.

        :return: The continuous of this CreateJobDetails.
        :rtype: oci.aidataplatform_dp.models.Continuous
        """
        return self._continuous

    @continuous.setter
    def continuous(self, continuous):
        """
        Sets the continuous of this CreateJobDetails.

        :param continuous: The continuous of this CreateJobDetails.
        :type: oci.aidataplatform_dp.models.Continuous
        """
        self._continuous = continuous

    @property
    def max_concurrent_runs(self):
        """
        Gets the max_concurrent_runs of this CreateJobDetails.
        Indicates the number of executions for the same job that can be run concurrently. The maximum value cannot exceed 1000.


        :return: The max_concurrent_runs of this CreateJobDetails.
        :rtype: int
        """
        return self._max_concurrent_runs

    @max_concurrent_runs.setter
    def max_concurrent_runs(self, max_concurrent_runs):
        """
        Sets the max_concurrent_runs of this CreateJobDetails.
        Indicates the number of executions for the same job that can be run concurrently. The maximum value cannot exceed 1000.


        :param max_concurrent_runs: The max_concurrent_runs of this CreateJobDetails.
        :type: int
        """
        self._max_concurrent_runs = max_concurrent_runs

    @property
    def git_config(self):
        """
        Gets the git_config of this CreateJobDetails.

        :return: The git_config of this CreateJobDetails.
        :rtype: oci.aidataplatform_dp.models.GitConfig
        """
        return self._git_config

    @git_config.setter
    def git_config(self, git_config):
        """
        Sets the git_config of this CreateJobDetails.

        :param git_config: The git_config of this CreateJobDetails.
        :type: oci.aidataplatform_dp.models.GitConfig
        """
        self._git_config = git_config

    @property
    def queue(self):
        """
        Gets the queue of this CreateJobDetails.

        :return: The queue of this CreateJobDetails.
        :rtype: oci.aidataplatform_dp.models.Queue
        """
        return self._queue

    @queue.setter
    def queue(self, queue):
        """
        Sets the queue of this CreateJobDetails.

        :param queue: The queue of this CreateJobDetails.
        :type: oci.aidataplatform_dp.models.Queue
        """
        self._queue = queue

    @property
    def is_job_run_queuing_enabled(self):
        """
        Gets the is_job_run_queuing_enabled of this CreateJobDetails.
        Whether job runs can wait for an available job concurrency slot. Defaults to true for newly created jobs.
        Existing jobs with a missing or null setting remain disabled until explicitly enabled.
        Independent of task queueing on compute throttling configured by queue.isEnabled.


        :return: The is_job_run_queuing_enabled of this CreateJobDetails.
        :rtype: bool
        """
        return self._is_job_run_queuing_enabled

    @is_job_run_queuing_enabled.setter
    def is_job_run_queuing_enabled(self, is_job_run_queuing_enabled):
        """
        Sets the is_job_run_queuing_enabled of this CreateJobDetails.
        Whether job runs can wait for an available job concurrency slot. Defaults to true for newly created jobs.
        Existing jobs with a missing or null setting remain disabled until explicitly enabled.
        Independent of task queueing on compute throttling configured by queue.isEnabled.


        :param is_job_run_queuing_enabled: The is_job_run_queuing_enabled of this CreateJobDetails.
        :type: bool
        """
        self._is_job_run_queuing_enabled = is_job_run_queuing_enabled

    @property
    def job_clusters(self):
        """
        Gets the job_clusters of this CreateJobDetails.
        List of job cluster configurations.


        :return: The job_clusters of this CreateJobDetails.
        :rtype: list[oci.aidataplatform_dp.models.JobCluster]
        """
        return self._job_clusters

    @job_clusters.setter
    def job_clusters(self, job_clusters):
        """
        Sets the job_clusters of this CreateJobDetails.
        List of job cluster configurations.


        :param job_clusters: The job_clusters of this CreateJobDetails.
        :type: list[oci.aidataplatform_dp.models.JobCluster]
        """
        self._job_clusters = job_clusters

    @property
    def path(self):
        """
        Gets the path of this CreateJobDetails.
        The path to store the job definition in.


        :return: The path of this CreateJobDetails.
        :rtype: str
        """
        return self._path

    @path.setter
    def path(self, path):
        """
        Sets the path of this CreateJobDetails.
        The path to store the job definition in.


        :param path: The path of this CreateJobDetails.
        :type: str
        """
        self._path = path

    @property
    def tasks(self):
        """
        Gets the tasks of this CreateJobDetails.
        List of tasks in a job.


        :return: The tasks of this CreateJobDetails.
        :rtype: list[oci.aidataplatform_dp.models.Task]
        """
        return self._tasks

    @tasks.setter
    def tasks(self, tasks):
        """
        Sets the tasks of this CreateJobDetails.
        List of tasks in a job.


        :param tasks: The tasks of this CreateJobDetails.
        :type: list[oci.aidataplatform_dp.models.Task]
        """
        self._tasks = tasks

    @property
    def parameters(self):
        """
        Gets the parameters of this CreateJobDetails.
        An optional list of parameters.


        :return: The parameters of this CreateJobDetails.
        :rtype: list[oci.aidataplatform_dp.models.Parameter]
        """
        return self._parameters

    @parameters.setter
    def parameters(self, parameters):
        """
        Sets the parameters of this CreateJobDetails.
        An optional list of parameters.


        :param parameters: The parameters of this CreateJobDetails.
        :type: list[oci.aidataplatform_dp.models.Parameter]
        """
        self._parameters = parameters

    @property
    def timeout_seconds(self):
        """
        Gets the timeout_seconds of this CreateJobDetails.
        An optional value to indicate the max run duration of a job after which job will be timed out. The default is Zero indicating no timeout value.


        :return: The timeout_seconds of this CreateJobDetails.
        :rtype: int
        """
        return self._timeout_seconds

    @timeout_seconds.setter
    def timeout_seconds(self, timeout_seconds):
        """
        Sets the timeout_seconds of this CreateJobDetails.
        An optional value to indicate the max run duration of a job after which job will be timed out. The default is Zero indicating no timeout value.


        :param timeout_seconds: The timeout_seconds of this CreateJobDetails.
        :type: int
        """
        self._timeout_seconds = timeout_seconds

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
