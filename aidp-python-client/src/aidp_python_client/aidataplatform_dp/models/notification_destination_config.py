# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class NotificationDestinationConfig(object):
    """
    Configuration returned for a destination. EMAIL contains emailAddresses. SLACK contains
    only isWebhookConfigured and never includes the webhook URL. IN_APP returns an empty
    object {}; emailAddresses and isWebhookConfigured are absent.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new NotificationDestinationConfig object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param email_addresses:
            The value to assign to the email_addresses property of this NotificationDestinationConfig.
        :type email_addresses: list[str]

        :param is_webhook_configured:
            The value to assign to the is_webhook_configured property of this NotificationDestinationConfig.
        :type is_webhook_configured: bool

        """
        self.swagger_types = {
            'email_addresses': 'list[str]',
            'is_webhook_configured': 'bool'
        }
        self.attribute_map = {
            'email_addresses': 'emailAddresses',
            'is_webhook_configured': 'isWebhookConfigured'
        }
        self._email_addresses = None
        self._is_webhook_configured = None

    @property
    def email_addresses(self):
        """
        Gets the email_addresses of this NotificationDestinationConfig.
        Email recipient addresses. Supply at least one syntactically valid address.
        Leading and trailing whitespace is removed, along with exact duplicates.
        Supplying this field on update replaces the complete recipient list.


        :return: The email_addresses of this NotificationDestinationConfig.
        :rtype: list[str]
        """
        return self._email_addresses

    @email_addresses.setter
    def email_addresses(self, email_addresses):
        """
        Sets the email_addresses of this NotificationDestinationConfig.
        Email recipient addresses. Supply at least one syntactically valid address.
        Leading and trailing whitespace is removed, along with exact duplicates.
        Supplying this field on update replaces the complete recipient list.


        :param email_addresses: The email_addresses of this NotificationDestinationConfig.
        :type: list[str]
        """
        self._email_addresses = email_addresses

    @property
    def is_webhook_configured(self):
        """
        Gets the is_webhook_configured of this NotificationDestinationConfig.
        Whether a Slack webhook has been configured; not a delivery health check.


        :return: The is_webhook_configured of this NotificationDestinationConfig.
        :rtype: bool
        """
        return self._is_webhook_configured

    @is_webhook_configured.setter
    def is_webhook_configured(self, is_webhook_configured):
        """
        Sets the is_webhook_configured of this NotificationDestinationConfig.
        Whether a Slack webhook has been configured; not a delivery health check.


        :param is_webhook_configured: The is_webhook_configured of this NotificationDestinationConfig.
        :type: bool
        """
        self._is_webhook_configured = is_webhook_configured

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
