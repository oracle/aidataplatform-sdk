# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel, to_dict, redact_password_field  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OAuthFlowConfigDetails(object):
    """
    OAuth provider and client configuration for one grant. Only AUTHORIZATION_CODE is currently supported. Client values are encrypted at rest and masked when sensitive reads are not authorized. User tokens and authorization-attempt material are not part of this model.
    """

    #: A constant which can be used with the grant_type property of a OAuthFlowConfigDetails.
    #: This constant has a value of "AUTHORIZATION_CODE"
    GRANT_TYPE_AUTHORIZATION_CODE = "AUTHORIZATION_CODE"

    #: A constant which can be used with the grant_type property of a OAuthFlowConfigDetails.
    #: This constant has a value of "CLIENT_CREDENTIALS"
    GRANT_TYPE_CLIENT_CREDENTIALS = "CLIENT_CREDENTIALS"

    #: A constant which can be used with the grant_type property of a OAuthFlowConfigDetails.
    #: This constant has a value of "DEVICE_CODE"
    GRANT_TYPE_DEVICE_CODE = "DEVICE_CODE"

    def __init__(self, **kwargs):
        """
        Initializes a new OAuthFlowConfigDetails object with values from keyword arguments. This class has the following subclasses and if you are using this class as input
        to a service operations then you should favor using a subclass over the base class:

        * :class:`~oci.aidataplatform_dp.models.OAuthClientCredentialsFlowConfigDetails`
        * :class:`~oci.aidataplatform_dp.models.OAuthAuthorizationCodeFlowConfigDetails`
        * :class:`~oci.aidataplatform_dp.models.OAuthDeviceCodeFlowConfigDetails`

        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param grant_type:
            The value to assign to the grant_type property of this OAuthFlowConfigDetails.
            Allowed values for this property are: "AUTHORIZATION_CODE", "CLIENT_CREDENTIALS", "DEVICE_CODE", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type grant_type: str

        :param issuer:
            The value to assign to the issuer property of this OAuthFlowConfigDetails.
        :type issuer: str

        :param client_id:
            The value to assign to the client_id property of this OAuthFlowConfigDetails.
        :type client_id: str

        :param client_secret:
            The value to assign to the client_secret property of this OAuthFlowConfigDetails.
        :type client_secret: str

        :param token_url:
            The value to assign to the token_url property of this OAuthFlowConfigDetails.
        :type token_url: str

        :param scopes:
            The value to assign to the scopes property of this OAuthFlowConfigDetails.
        :type scopes: dict(str, str)

        """
        self.swagger_types = {
            'grant_type': 'str',
            'issuer': 'str',
            'client_id': 'str',
            'client_secret': 'str',
            'token_url': 'str',
            'scopes': 'dict(str, str)'
        }
        self.attribute_map = {
            'grant_type': 'grantType',
            'issuer': 'issuer',
            'client_id': 'clientId',
            'client_secret': 'clientSecret',
            'token_url': 'tokenUrl',
            'scopes': 'scopes'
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

    @staticmethod
    def get_subtype(object_dictionary):
        """
        Given the hash representation of a subtype of this class,
        use the info in the hash to return the class of the subtype.
        """
        type = object_dictionary['grantType']

        if type == 'CLIENT_CREDENTIALS':
            return 'OAuthClientCredentialsFlowConfigDetails'

        if type == 'AUTHORIZATION_CODE':
            return 'OAuthAuthorizationCodeFlowConfigDetails'

        if type == 'DEVICE_CODE':
            return 'OAuthDeviceCodeFlowConfigDetails'
        else:
            return 'OAuthFlowConfigDetails'

    @property
    def grant_type(self):
        """
        **[Required]** Gets the grant_type of this OAuthFlowConfigDetails.
        The grant represented by this configuration. CLIENT_CREDENTIALS and DEVICE_CODE are not yet supported.

        Allowed values for this property are: "AUTHORIZATION_CODE", "CLIENT_CREDENTIALS", "DEVICE_CODE", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The grant_type of this OAuthFlowConfigDetails.
        :rtype: str
        """
        return self._grant_type

    @grant_type.setter
    def grant_type(self, grant_type):
        """
        Sets the grant_type of this OAuthFlowConfigDetails.
        The grant represented by this configuration. CLIENT_CREDENTIALS and DEVICE_CODE are not yet supported.


        :param grant_type: The grant_type of this OAuthFlowConfigDetails.
        :type: str
        """
        allowed_values = ["AUTHORIZATION_CODE", "CLIENT_CREDENTIALS", "DEVICE_CODE"]
        if not value_allowed_none_or_none_sentinel(grant_type, allowed_values):
            grant_type = 'UNKNOWN_ENUM_VALUE'
        self._grant_type = grant_type

    @property
    def issuer(self):
        """
        Gets the issuer of this OAuthFlowConfigDetails.
        Absolute HTTPS authorization server issuer without userinfo, query, or fragment and with the default HTTPS port or 443, limited to 4000 UTF-8 bytes. For the currently supported authorization-code grant, the service fetches RFC 8414 metadata, verifies its issuer and authorization-code support, and stores the discovered authorization and token endpoints. Without issuer, the selected grant endpoints must be supplied on create.


        :return: The issuer of this OAuthFlowConfigDetails.
        :rtype: str
        """
        return self._issuer

    @issuer.setter
    def issuer(self, issuer):
        """
        Sets the issuer of this OAuthFlowConfigDetails.
        Absolute HTTPS authorization server issuer without userinfo, query, or fragment and with the default HTTPS port or 443, limited to 4000 UTF-8 bytes. For the currently supported authorization-code grant, the service fetches RFC 8414 metadata, verifies its issuer and authorization-code support, and stores the discovered authorization and token endpoints. Without issuer, the selected grant endpoints must be supplied on create.


        :param issuer: The issuer of this OAuthFlowConfigDetails.
        :type: str
        """
        self._issuer = issuer

    @property
    def client_id(self):
        """
        Gets the client_id of this OAuthFlowConfigDetails.
        OAuth client identifier, required on create and encrypted at rest. Its value is null in list responses. Get returns the decrypted client identifier for a DEFAULT credential when the resolved IAM user has credential USE. The sensitive-read allowlist controls clientSecret only. Omitted or null values preserve the stored identifier on update.


        :return: The client_id of this OAuthFlowConfigDetails.
        :rtype: str
        """
        return self._client_id

    @client_id.setter
    def client_id(self, client_id):
        """
        Sets the client_id of this OAuthFlowConfigDetails.
        OAuth client identifier, required on create and encrypted at rest. Its value is null in list responses. Get returns the decrypted client identifier for a DEFAULT credential when the resolved IAM user has credential USE. The sensitive-read allowlist controls clientSecret only. Omitted or null values preserve the stored identifier on update.


        :param client_id: The client_id of this OAuthFlowConfigDetails.
        :type: str
        """
        self._client_id = client_id

    @property
    def client_secret(self):
        """
        Gets the client_secret of this OAuthFlowConfigDetails.
        OAuth client secret, encrypted at rest. Its value is null in list responses. Get returns the decrypted value only for a DEFAULT credential when the authenticated workload namespace is allowlisted for sensitive reads and the resolved user has credential USE. Get masks this field for other callers, including every caller when the allowlist is empty. Omitted or null values preserve the stored secret on update.


        :return: The client_secret of this OAuthFlowConfigDetails.
        :rtype: str
        """
        return self._client_secret

    @client_secret.setter
    def client_secret(self, client_secret):
        """
        Sets the client_secret of this OAuthFlowConfigDetails.
        OAuth client secret, encrypted at rest. Its value is null in list responses. Get returns the decrypted value only for a DEFAULT credential when the authenticated workload namespace is allowlisted for sensitive reads and the resolved user has credential USE. Get masks this field for other callers, including every caller when the allowlist is empty. Omitted or null values preserve the stored secret on update.


        :param client_secret: The client_secret of this OAuthFlowConfigDetails.
        :type: str
        """
        self._client_secret = client_secret

    @property
    def token_url(self):
        """
        Gets the token_url of this OAuthFlowConfigDetails.
        Absolute HTTPS token endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes. Required on create only when issuer is omitted; if supplied with issuer, it must match discovery metadata.


        :return: The token_url of this OAuthFlowConfigDetails.
        :rtype: str
        """
        return self._token_url

    @token_url.setter
    def token_url(self, token_url):
        """
        Sets the token_url of this OAuthFlowConfigDetails.
        Absolute HTTPS token endpoint without userinfo or fragment, limited to 4000 UTF-8 bytes. Required on create only when issuer is omitted; if supplied with issuer, it must match discovery metadata.


        :param token_url: The token_url of this OAuthFlowConfigDetails.
        :type: str
        """
        self._token_url = token_url

    @property
    def scopes(self):
        """
        Gets the scopes of this OAuthFlowConfigDetails.
        Scope names mapped to descriptions. Scope names must not be blank.


        :return: The scopes of this OAuthFlowConfigDetails.
        :rtype: dict(str, str)
        """
        return self._scopes

    @scopes.setter
    def scopes(self, scopes):
        """
        Sets the scopes of this OAuthFlowConfigDetails.
        Scope names mapped to descriptions. Scope names must not be blank.


        :param scopes: The scopes of this OAuthFlowConfigDetails.
        :type: dict(str, str)
        """
        self._scopes = scopes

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
