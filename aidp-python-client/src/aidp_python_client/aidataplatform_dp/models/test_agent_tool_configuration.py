# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class TestAgentToolConfiguration(object):
    """
    Configuration for testing retrieval of an external A2A Agent Card.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new TestAgentToolConfiguration object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param agent_card_url:
            The value to assign to the agent_card_url property of this TestAgentToolConfiguration.
        :type agent_card_url: str

        :param auth:
            The value to assign to the auth property of this TestAgentToolConfiguration.
        :type auth: oci.aidataplatform_dp.models.Auth

        """
        self.swagger_types = {
            'agent_card_url': 'str',
            'auth': 'Auth'
        }
        self.attribute_map = {
            'agent_card_url': 'agentCardUrl',
            'auth': 'auth'
        }
        self._agent_card_url = None
        self._auth = None

    @property
    def agent_card_url(self):
        """
        **[Required]** Gets the agent_card_url of this TestAgentToolConfiguration.
        URL of the target agent's A2A Agent Card.


        :return: The agent_card_url of this TestAgentToolConfiguration.
        :rtype: str
        """
        return self._agent_card_url

    @agent_card_url.setter
    def agent_card_url(self, agent_card_url):
        """
        Sets the agent_card_url of this TestAgentToolConfiguration.
        URL of the target agent's A2A Agent Card.


        :param agent_card_url: The agent_card_url of this TestAgentToolConfiguration.
        :type: str
        """
        self._agent_card_url = agent_card_url

    @property
    def auth(self):
        """
        Gets the auth of this TestAgentToolConfiguration.

        :return: The auth of this TestAgentToolConfiguration.
        :rtype: oci.aidataplatform_dp.models.Auth
        """
        return self._auth

    @auth.setter
    def auth(self, auth):
        """
        Sets the auth of this TestAgentToolConfiguration.

        :param auth: The auth of this TestAgentToolConfiguration.
        :type: oci.aidataplatform_dp.models.Auth
        """
        self._auth = auth

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
