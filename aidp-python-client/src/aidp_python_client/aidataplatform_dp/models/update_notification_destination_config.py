# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class UpdateNotificationDestinationConfig(object):
    """
    Channel-specific configuration changes. For EMAIL, supply emailAddresses to replace all
    recipients. For SLACK, supply webhookCredentialKey to replace the credential reference; omission preserves it.
    Null fields are unchanged. Empty values and fields belonging to the other channel are invalid.
    For IN_APP, supply an empty object {} or omit destinationConfig; emailAddresses and
    webhookCredentialKey must be absent. The recipient cannot be changed.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new UpdateNotificationDestinationConfig object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param email_addresses:
            The value to assign to the email_addresses property of this UpdateNotificationDestinationConfig.
        :type email_addresses: list[str]

        :param webhook_credential_key:
            The value to assign to the webhook_credential_key property of this UpdateNotificationDestinationConfig.
        :type webhook_credential_key: str

        """
        self.swagger_types = {
            'email_addresses': 'list[str]',
            'webhook_credential_key': 'str'
        }
        self.attribute_map = {
            'email_addresses': 'emailAddresses',
            'webhook_credential_key': 'webhookCredentialKey'
        }
        self._email_addresses = None
        self._webhook_credential_key = None

    @property
    def email_addresses(self):
        """
        Gets the email_addresses of this UpdateNotificationDestinationConfig.
        Email recipient addresses. Supply at least one syntactically valid address.
        Leading and trailing whitespace is removed, along with exact duplicates.
        Supplying this field on update replaces the complete recipient list.


        :return: The email_addresses of this UpdateNotificationDestinationConfig.
        :rtype: list[str]
        """
        return self._email_addresses

    @email_addresses.setter
    def email_addresses(self, email_addresses):
        """
        Sets the email_addresses of this UpdateNotificationDestinationConfig.
        Email recipient addresses. Supply at least one syntactically valid address.
        Leading and trailing whitespace is removed, along with exact duplicates.
        Supplying this field on update replaces the complete recipient list.


        :param email_addresses: The email_addresses of this UpdateNotificationDestinationConfig.
        :type: list[str]
        """
        self._email_addresses = email_addresses

    @property
    def webhook_credential_key(self):
        """
        Gets the webhook_credential_key of this UpdateNotificationDestinationConfig.
        Key of an existing DEFAULT SecretToken credential containing a webhookUrl secret.
        Supply a credential key, not the webhook URL. Creating a Slack destination requires
        USE permission on the supplied credential, including when the destination is disabled.
        Replacing the reference requires USE on the replacement credential. Re-enabling a
        disabled Slack destination requires USE on the effective credential, including the
        stored credential when this key is omitted. Renaming or disabling a destination
        without replacing its credential does not require credential USE.
        The credential contents are resolved at delivery time. Destination operations do not create,
        modify, or delete the credential. This key is not returned in destination responses.


        :return: The webhook_credential_key of this UpdateNotificationDestinationConfig.
        :rtype: str
        """
        return self._webhook_credential_key

    @webhook_credential_key.setter
    def webhook_credential_key(self, webhook_credential_key):
        """
        Sets the webhook_credential_key of this UpdateNotificationDestinationConfig.
        Key of an existing DEFAULT SecretToken credential containing a webhookUrl secret.
        Supply a credential key, not the webhook URL. Creating a Slack destination requires
        USE permission on the supplied credential, including when the destination is disabled.
        Replacing the reference requires USE on the replacement credential. Re-enabling a
        disabled Slack destination requires USE on the effective credential, including the
        stored credential when this key is omitted. Renaming or disabling a destination
        without replacing its credential does not require credential USE.
        The credential contents are resolved at delivery time. Destination operations do not create,
        modify, or delete the credential. This key is not returned in destination responses.


        :param webhook_credential_key: The webhook_credential_key of this UpdateNotificationDestinationConfig.
        :type: str
        """
        self._webhook_credential_key = webhook_credential_key

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
