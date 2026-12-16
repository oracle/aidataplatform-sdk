# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.


from .credential_details import CredentialDetails
from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel, to_dict, redact_password_field  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OAuthCredentialDetails(CredentialDetails):
    """
    OAuth credential configuration. Only the AUTHORIZATION_CODE grant is currently supported. Creation is restricted to the DEFAULT namespace; an omitted namespace defaults to DEFAULT. Omitted provider fields preserve their stored values on update.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new OAuthCredentialDetails object with values from keyword arguments. The default value of the :py:attr:`~oci.aidataplatform_dp.models.OAuthCredentialDetails.credential_type` attribute
        of this class is ``OAUTH`` and it should not be changed.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param credential_type:
            The value to assign to the credential_type property of this OAuthCredentialDetails.
            Allowed values for this property are: "SECRET_TOKEN", "VAULT_REFERENCE", "SERVICE_ACCOUNT", "OAUTH"
        :type credential_type: str

        :param flow_config_details:
            The value to assign to the flow_config_details property of this OAuthCredentialDetails.
        :type flow_config_details: oci.aidataplatform_dp.models.OAuthFlowConfigDetails

        """
        self.swagger_types = {
            'credential_type': 'str',
            'flow_config_details': 'OAuthFlowConfigDetails'
        }
        self.attribute_map = {
            'credential_type': 'credentialType',
            'flow_config_details': 'flowConfigDetails'
        }
        self._redacted_field_paths = [
            ['flow_config_details', 'client_id'],
            ['flow_config_details', 'client_secret'],
        ]
        self._credential_type = None
        self._flow_config_details = None
        self._credential_type = 'OAUTH'

    @property
    def flow_config_details(self):
        """
        **[Required]** Gets the flow_config_details of this OAuthCredentialDetails.

        :return: The flow_config_details of this OAuthCredentialDetails.
        :rtype: oci.aidataplatform_dp.models.OAuthFlowConfigDetails
        """
        return self._flow_config_details

    @flow_config_details.setter
    def flow_config_details(self, flow_config_details):
        """
        Sets the flow_config_details of this OAuthCredentialDetails.

        :param flow_config_details: The flow_config_details of this OAuthCredentialDetails.
        :type: oci.aidataplatform_dp.models.OAuthFlowConfigDetails
        """
        self._flow_config_details = flow_config_details

    def __repr__(self):
        as_dict = to_dict(self)
        redact_password_field(as_dict, ['flow_config_details', 'client_id'])
        redact_password_field(as_dict, ['flow_config_details', 'client_secret'])
        return formatted_flat_dict(as_dict)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
