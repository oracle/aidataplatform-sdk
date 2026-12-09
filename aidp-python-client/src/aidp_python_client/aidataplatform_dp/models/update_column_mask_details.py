# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class UpdateColumnMaskDetails(object):
    """
    Complete mutable details used to replace an existing column-mask definition.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new UpdateColumnMaskDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param display_name:
            The value to assign to the display_name property of this UpdateColumnMaskDetails.
        :type display_name: str

        :param description:
            The value to assign to the description property of this UpdateColumnMaskDetails.
        :type description: str

        :param definition:
            The value to assign to the definition property of this UpdateColumnMaskDetails.
        :type definition: oci.aidataplatform_dp.models.MaskDefinition

        :param authorization_condition:
            The value to assign to the authorization_condition property of this UpdateColumnMaskDetails.
        :type authorization_condition: oci.aidataplatform_dp.models.ColumnMaskAuthorizationCondition

        """
        self.swagger_types = {
            'display_name': 'str',
            'description': 'str',
            'definition': 'MaskDefinition',
            'authorization_condition': 'ColumnMaskAuthorizationCondition'
        }
        self.attribute_map = {
            'display_name': 'displayName',
            'description': 'description',
            'definition': 'definition',
            'authorization_condition': 'authorizationCondition'
        }
        self._display_name = None
        self._description = None
        self._definition = None
        self._authorization_condition = None

    @property
    def display_name(self):
        """
        **[Required]** Gets the display_name of this UpdateColumnMaskDetails.
        A user-friendly name for the column mask.


        :return: The display_name of this UpdateColumnMaskDetails.
        :rtype: str
        """
        return self._display_name

    @display_name.setter
    def display_name(self, display_name):
        """
        Sets the display_name of this UpdateColumnMaskDetails.
        A user-friendly name for the column mask.


        :param display_name: The display_name of this UpdateColumnMaskDetails.
        :type: str
        """
        self._display_name = display_name

    @property
    def description(self):
        """
        **[Required]** Gets the description of this UpdateColumnMaskDetails.
        The purpose of the column mask.


        :return: The description of this UpdateColumnMaskDetails.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this UpdateColumnMaskDetails.
        The purpose of the column mask.


        :param description: The description of this UpdateColumnMaskDetails.
        :type: str
        """
        self._description = description

    @property
    def definition(self):
        """
        **[Required]** Gets the definition of this UpdateColumnMaskDetails.

        :return: The definition of this UpdateColumnMaskDetails.
        :rtype: oci.aidataplatform_dp.models.MaskDefinition
        """
        return self._definition

    @definition.setter
    def definition(self, definition):
        """
        Sets the definition of this UpdateColumnMaskDetails.

        :param definition: The definition of this UpdateColumnMaskDetails.
        :type: oci.aidataplatform_dp.models.MaskDefinition
        """
        self._definition = definition

    @property
    def authorization_condition(self):
        """
        **[Required]** Gets the authorization_condition of this UpdateColumnMaskDetails.

        :return: The authorization_condition of this UpdateColumnMaskDetails.
        :rtype: oci.aidataplatform_dp.models.ColumnMaskAuthorizationCondition
        """
        return self._authorization_condition

    @authorization_condition.setter
    def authorization_condition(self, authorization_condition):
        """
        Sets the authorization_condition of this UpdateColumnMaskDetails.

        :param authorization_condition: The authorization_condition of this UpdateColumnMaskDetails.
        :type: oci.aidataplatform_dp.models.ColumnMaskAuthorizationCondition
        """
        self._authorization_condition = authorization_condition

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
