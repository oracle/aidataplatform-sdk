# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.


from .o_auth_flow_config_details import OAuthFlowConfigDetails
from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel, to_dict, redact_password_field  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OAuthAuthorizationCodeFlowConfigDetails(OAuthFlowConfigDetails):
    """
    OAuth authorization-code provider configuration. With issuer, authorization and token endpoints are discovered; otherwise both are required on create. Redirect URLs and client ID are required on create. Omitted or null configuration fields preserve stored values on update.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new OAuthAuthorizationCodeFlowConfigDetails object with values from keyword arguments. The default value of the :py:attr:`~oci.aidataplatform_dp.models.OAuthAuthorizationCodeFlowConfigDetails.grant_type` attribute
        of this class is ``AUTHORIZATION_CODE`` and it should not be changed.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param grant_type:
            The value to assign to the grant_type property of this OAuthAuthorizationCodeFlowConfigDetails.
            Allowed values for this property are: "AUTHORIZATION_CODE", "CLIENT_CREDENTIALS", "DEVICE_CODE"
        :type grant_type: str

        :param issuer:
            The value to assign to the issuer property of this OAuthAuthorizationCodeFlowConfigDetails.
        :type issuer: str

        :param client_id:
            The value to assign to the client_id property of this OAuthAuthorizationCodeFlowConfigDetails.
        :type client_id: str

        :param client_secret:
            The value to assign to the client_secret property of this OAuthAuthorizationCodeFlowConfigDetails.
        :type client_secret: str

        :param token_url:
            The value to assign to the token_url property of this OAuthAuthorizationCodeFlowConfigDetails.
        :type token_url: str

        :param scopes:
            The value to assign to the scopes property of this OAuthAuthorizationCodeFlowConfigDetails.
        :type scopes: dict(str, str)

        :param authorization_url:
            The value to assign to the authorization_url property of this OAuthAuthorizationCodeFlowConfigDetails.
        :type authorization_url: str

        :param refresh_url:
            The value to assign to the refresh_url property of this OAuthAuthorizationCodeFlowConfigDetails.
        :type refresh_url: str

        :param redirect_urls:
            The value to assign to the redirect_urls property of this OAuthAuthorizationCodeFlowConfigDetails.
        :type redirect_urls: list[str]

        :param is_pkce_required:
            The value to assign to the is_pkce_required property of this OAuthAuthorizationCodeFlowConfigDetails.
        :type is_pkce_required: bool

        """
        self.swagger_types = {
            'grant_type': 'str',
            'issuer': 'str',
            'client_id': 'str',
            'client_secret': 'str',
            'token_url': 'str',
            'scopes': 'dict(str, str)',
            'authorization_url': 'str',
            'refresh_url': 'str',
            'redirect_urls': 'list[str]',
            'is_pkce_required': 'bool'
        }
        self.attribute_map = {
            'grant_type': 'grantType',
            'issuer': 'issuer',
            'client_id': 'clientId',
            'client_secret': 'clientSecret',
            'token_url': 'tokenUrl',
            'scopes': 'scopes',
            'authorization_url': 'authorizationUrl',
            'refresh_url': 'refreshUrl',
            'redirect_urls': 'redirectUrls',
            'is_pkce_required': 'isPkceRequired'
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
        self._authorization_url = None
        self._refresh_url = None
        self._redirect_urls = None
        self._is_pkce_required = None
        self._grant_type = 'AUTHORIZATION_CODE'

    @property
    def authorization_url(self):
        """
        Gets the authorization_url of this OAuthAuthorizationCodeFlowConfigDetails.
        Absolute HTTPS authorization endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes. Required on create only when issuer is omitted; if supplied with issuer, it must match discovery metadata.


        :return: The authorization_url of this OAuthAuthorizationCodeFlowConfigDetails.
        :rtype: str
        """
        return self._authorization_url

    @authorization_url.setter
    def authorization_url(self, authorization_url):
        """
        Sets the authorization_url of this OAuthAuthorizationCodeFlowConfigDetails.
        Absolute HTTPS authorization endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes. Required on create only when issuer is omitted; if supplied with issuer, it must match discovery metadata.


        :param authorization_url: The authorization_url of this OAuthAuthorizationCodeFlowConfigDetails.
        :type: str
        """
        self._authorization_url = authorization_url

    @property
    def refresh_url(self):
        """
        Gets the refresh_url of this OAuthAuthorizationCodeFlowConfigDetails.
        Optional absolute HTTPS refresh endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes.


        :return: The refresh_url of this OAuthAuthorizationCodeFlowConfigDetails.
        :rtype: str
        """
        return self._refresh_url

    @refresh_url.setter
    def refresh_url(self, refresh_url):
        """
        Sets the refresh_url of this OAuthAuthorizationCodeFlowConfigDetails.
        Optional absolute HTTPS refresh endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes.


        :param refresh_url: The refresh_url of this OAuthAuthorizationCodeFlowConfigDetails.
        :type: str
        """
        self._refresh_url = refresh_url

    @property
    def redirect_urls(self):
        """
        Gets the redirect_urls of this OAuthAuthorizationCodeFlowConfigDetails.
        Absolute redirect URLs for the authorization-code flow. HTTPS is required except HTTP is allowed for localhost, 127.0.0.1, or IPv6 loopback callbacks. Userinfo and fragments are not allowed. At least one is required on create; omission on update preserves the stored list.


        :return: The redirect_urls of this OAuthAuthorizationCodeFlowConfigDetails.
        :rtype: list[str]
        """
        return self._redirect_urls

    @redirect_urls.setter
    def redirect_urls(self, redirect_urls):
        """
        Sets the redirect_urls of this OAuthAuthorizationCodeFlowConfigDetails.
        Absolute redirect URLs for the authorization-code flow. HTTPS is required except HTTP is allowed for localhost, 127.0.0.1, or IPv6 loopback callbacks. Userinfo and fragments are not allowed. At least one is required on create; omission on update preserves the stored list.


        :param redirect_urls: The redirect_urls of this OAuthAuthorizationCodeFlowConfigDetails.
        :type: list[str]
        """
        self._redirect_urls = redirect_urls

    @property
    def is_pkce_required(self):
        """
        Gets the is_pkce_required of this OAuthAuthorizationCodeFlowConfigDetails.
        Whether authorization-code requests require S256 PKCE. Must be true when clientSecret is absent or blank in the effective configuration. Defaults to false when omitted on create with a nonblank clientSecret; omission on update preserves the stored value.


        :return: The is_pkce_required of this OAuthAuthorizationCodeFlowConfigDetails.
        :rtype: bool
        """
        return self._is_pkce_required

    @is_pkce_required.setter
    def is_pkce_required(self, is_pkce_required):
        """
        Sets the is_pkce_required of this OAuthAuthorizationCodeFlowConfigDetails.
        Whether authorization-code requests require S256 PKCE. Must be true when clientSecret is absent or blank in the effective configuration. Defaults to false when omitted on create with a nonblank clientSecret; omission on update preserves the stored value.


        :param is_pkce_required: The is_pkce_required of this OAuthAuthorizationCodeFlowConfigDetails.
        :type: bool
        """
        self._is_pkce_required = is_pkce_required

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
