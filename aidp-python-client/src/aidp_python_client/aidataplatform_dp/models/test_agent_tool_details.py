# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.


from .test_tool_details import TestToolDetails
from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class TestAgentToolDetails(TestToolDetails):
    """
    Fetch an external A2A Agent Card using the configured URL and authentication, without invoking the agent.
    """

    #: A constant which can be used with the operation property of a TestAgentToolDetails.
    #: This constant has a value of "GET_AGENT_CARD"
    OPERATION_GET_AGENT_CARD = "GET_AGENT_CARD"

    def __init__(self, **kwargs):
        """
        Initializes a new TestAgentToolDetails object with values from keyword arguments. The default value of the :py:attr:`~oci.aidataplatform_dp.models.TestAgentToolDetails.tool_type` attribute
        of this class is ``AGENT`` and it should not be changed.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param agent_flow_id:
            The value to assign to the agent_flow_id property of this TestAgentToolDetails.
        :type agent_flow_id: str

        :param tool_type:
            The value to assign to the tool_type property of this TestAgentToolDetails.
            Allowed values for this property are: "SQL", "PROMPT", "RAG", "MCP", "HTTP", "CUSTOM", "AGENT"
        :type tool_type: str

        :param operation:
            The value to assign to the operation property of this TestAgentToolDetails.
            Allowed values for this property are: "GET_AGENT_CARD"
        :type operation: str

        :param config:
            The value to assign to the config property of this TestAgentToolDetails.
        :type config: oci.aidataplatform_dp.models.TestAgentToolConfiguration

        """
        self.swagger_types = {
            'agent_flow_id': 'str',
            'tool_type': 'str',
            'operation': 'str',
            'config': 'TestAgentToolConfiguration'
        }
        self.attribute_map = {
            'agent_flow_id': 'agentFlowId',
            'tool_type': 'toolType',
            'operation': 'operation',
            'config': 'config'
        }
        self._agent_flow_id = None
        self._tool_type = None
        self._operation = None
        self._config = None
        self._tool_type = 'AGENT'

    @property
    def operation(self):
        """
        **[Required]** Gets the operation of this TestAgentToolDetails.
        Agent test operation to execute.

        Allowed values for this property are: "GET_AGENT_CARD"


        :return: The operation of this TestAgentToolDetails.
        :rtype: str
        """
        return self._operation

    @operation.setter
    def operation(self, operation):
        """
        Sets the operation of this TestAgentToolDetails.
        Agent test operation to execute.


        :param operation: The operation of this TestAgentToolDetails.
        :type: str
        """
        allowed_values = ["GET_AGENT_CARD"]
        if not value_allowed_none_or_none_sentinel(operation, allowed_values):
            raise ValueError(
                f"Invalid value for `operation`, must be None or one of {allowed_values}"
            )
        self._operation = operation

    @property
    def config(self):
        """
        **[Required]** Gets the config of this TestAgentToolDetails.

        :return: The config of this TestAgentToolDetails.
        :rtype: oci.aidataplatform_dp.models.TestAgentToolConfiguration
        """
        return self._config

    @config.setter
    def config(self, config):
        """
        Sets the config of this TestAgentToolDetails.

        :param config: The config of this TestAgentToolDetails.
        :type: oci.aidataplatform_dp.models.TestAgentToolConfiguration
        """
        self._config = config

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
