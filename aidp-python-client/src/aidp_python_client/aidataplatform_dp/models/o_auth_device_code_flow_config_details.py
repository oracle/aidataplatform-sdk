# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.


from .o_auth_flow_config_details import OAuthFlowConfigDetails
from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel, to_dict, redact_password_field  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OAuthDeviceCodeFlowConfigDetails(OAuthFlowConfigDetails):
    """
    Reserved OAuth device-code configuration. This grant is not yet supported. Create and update requests using it are rejected with NotAllowed before discovery, encryption, or persistence.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new OAuthDeviceCodeFlowConfigDetails object with values from keyword arguments. The default value of the :py:attr:`~oci.aidataplatform_dp.models.OAuthDeviceCodeFlowConfigDetails.grant_type` attribute
        of this class is ``DEVICE_CODE`` and it should not be changed.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param grant_type:
            The value to assign to the grant_type property of this OAuthDeviceCodeFlowConfigDetails.
            Allowed values for this property are: "AUTHORIZATION_CODE", "CLIENT_CREDENTIALS", "DEVICE_CODE"
        :type grant_type: str

        :param issuer:
            The value to assign to the issuer property of this OAuthDeviceCodeFlowConfigDetails.
        :type issuer: str

        :param client_id:
            The value to assign to the client_id property of this OAuthDeviceCodeFlowConfigDetails.
        :type client_id: str

        :param client_secret:
            The value to assign to the client_secret property of this OAuthDeviceCodeFlowConfigDetails.
        :type client_secret: str

        :param token_url:
            The value to assign to the token_url property of this OAuthDeviceCodeFlowConfigDetails.
        :type token_url: str

        :param scopes:
            The value to assign to the scopes property of this OAuthDeviceCodeFlowConfigDetails.
        :type scopes: dict(str, str)

        :param device_authorization_url:
            The value to assign to the device_authorization_url property of this OAuthDeviceCodeFlowConfigDetails.
        :type device_authorization_url: str

        :param refresh_url:
            The value to assign to the refresh_url property of this OAuthDeviceCodeFlowConfigDetails.
        :type refresh_url: str

        """
        self.swagger_types = {
            'grant_type': 'str',
            'issuer': 'str',
            'client_id': 'str',
            'client_secret': 'str',
            'token_url': 'str',
            'scopes': 'dict(str, str)',
            'device_authorization_url': 'str',
            'refresh_url': 'str'
        }
        self.attribute_map = {
            'grant_type': 'grantType',
            'issuer': 'issuer',
            'client_id': 'clientId',
            'client_secret': 'clientSecret',
            'token_url': 'tokenUrl',
            'scopes': 'scopes',
            'device_authorization_url': 'deviceAuthorizationUrl',
            'refresh_url': 'refreshUrl'
        }
        self._redacted_field_paths = [
            ['client_id'],
            ['client_secret'],
        ]
        self._grant_type = None
        self._issuer = None
        self._client_id = None
        self._client_secret = None
        self._token_url = None
        self._scopes = None
        self._device_authorization_url = None
        self._refresh_url = None
        self._grant_type = 'DEVICE_CODE'

    @property
    def device_authorization_url(self):
        """
        Gets the device_authorization_url of this OAuthDeviceCodeFlowConfigDetails.
        Device authorization endpoint. Reserved for future support.


        :return: The device_authorization_url of this OAuthDeviceCodeFlowConfigDetails.
        :rtype: str
        """
        return self._device_authorization_url

    @device_authorization_url.setter
    def device_authorization_url(self, device_authorization_url):
        """
        Sets the device_authorization_url of this OAuthDeviceCodeFlowConfigDetails.
        Device authorization endpoint. Reserved for future support.


        :param device_authorization_url: The device_authorization_url of this OAuthDeviceCodeFlowConfigDetails.
        :type: str
        """
        self._device_authorization_url = device_authorization_url

    @property
    def refresh_url(self):
        """
        Gets the refresh_url of this OAuthDeviceCodeFlowConfigDetails.
        Optional refresh endpoint. Reserved for future support.


        :return: The refresh_url of this OAuthDeviceCodeFlowConfigDetails.
        :rtype: str
        """
        return self._refresh_url

    @refresh_url.setter
    def refresh_url(self, refresh_url):
        """
        Sets the refresh_url of this OAuthDeviceCodeFlowConfigDetails.
        Optional refresh endpoint. Reserved for future support.


        :param refresh_url: The refresh_url of this OAuthDeviceCodeFlowConfigDetails.
        :type: str
        """
        self._refresh_url = refresh_url

    def __repr__(self):
        as_dict = to_dict(self)
        redact_password_field(as_dict, ['client_id'])
        redact_password_field(as_dict, ['client_secret'])
        return formatted_flat_dict(as_dict)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
