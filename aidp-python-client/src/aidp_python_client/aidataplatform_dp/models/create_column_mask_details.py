# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class CreateColumnMaskDetails(object):
    """
    Details used to create a Phase One column mask on a managed or external Standard Catalog table.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new CreateColumnMaskDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param display_name:
            The value to assign to the display_name property of this CreateColumnMaskDetails.
        :type display_name: str

        :param description:
            The value to assign to the description property of this CreateColumnMaskDetails.
        :type description: str

        :param column_name:
            The value to assign to the column_name property of this CreateColumnMaskDetails.
        :type column_name: str

        :param definition:
            The value to assign to the definition property of this CreateColumnMaskDetails.
        :type definition: oci.aidataplatform_dp.models.MaskDefinition

        :param authorization_condition:
            The value to assign to the authorization_condition property of this CreateColumnMaskDetails.
        :type authorization_condition: oci.aidataplatform_dp.models.ColumnMaskAuthorizationCondition

        """
        self.swagger_types = {
            'display_name': 'str',
            'description': 'str',
            'column_name': 'str',
            'definition': 'MaskDefinition',
            'authorization_condition': 'ColumnMaskAuthorizationCondition'
        }
        self.attribute_map = {
            'display_name': 'displayName',
            'description': 'description',
            'column_name': 'columnName',
            'definition': 'definition',
            'authorization_condition': 'authorizationCondition'
        }
        self._display_name = None
        self._description = None
        self._column_name = None
        self._definition = None
        self._authorization_condition = None

    @property
    def display_name(self):
        """
        **[Required]** Gets the display_name of this CreateColumnMaskDetails.
        A user-friendly name for the column mask.


        :return: The display_name of this CreateColumnMaskDetails.
        :rtype: str
        """
        return self._display_name

    @display_name.setter
    def display_name(self, display_name):
        """
        Sets the display_name of this CreateColumnMaskDetails.
        A user-friendly name for the column mask.


        :param display_name: The display_name of this CreateColumnMaskDetails.
        :type: str
        """
        self._display_name = display_name

    @property
    def description(self):
        """
        **[Required]** Gets the description of this CreateColumnMaskDetails.
        The purpose of the column mask.


        :return: The description of this CreateColumnMaskDetails.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this CreateColumnMaskDetails.
        The purpose of the column mask.


        :param description: The description of this CreateColumnMaskDetails.
        :type: str
        """
        self._description = description

    @property
    def column_name(self):
        """
        **[Required]** Gets the column_name of this CreateColumnMaskDetails.
        The canonical name of the protected column.


        :return: The column_name of this CreateColumnMaskDetails.
        :rtype: str
        """
        return self._column_name

    @column_name.setter
    def column_name(self, column_name):
        """
        Sets the column_name of this CreateColumnMaskDetails.
        The canonical name of the protected column.


        :param column_name: The column_name of this CreateColumnMaskDetails.
        :type: str
        """
        self._column_name = column_name

    @property
    def definition(self):
        """
        **[Required]** Gets the definition of this CreateColumnMaskDetails.

        :return: The definition of this CreateColumnMaskDetails.
        :rtype: oci.aidataplatform_dp.models.MaskDefinition
        """
        return self._definition

    @definition.setter
    def definition(self, definition):
        """
        Sets the definition of this CreateColumnMaskDetails.

        :param definition: The definition of this CreateColumnMaskDetails.
        :type: oci.aidataplatform_dp.models.MaskDefinition
        """
        self._definition = definition

    @property
    def authorization_condition(self):
        """
        **[Required]** Gets the authorization_condition of this CreateColumnMaskDetails.

        :return: The authorization_condition of this CreateColumnMaskDetails.
        :rtype: oci.aidataplatform_dp.models.ColumnMaskAuthorizationCondition
        """
        return self._authorization_condition

    @authorization_condition.setter
    def authorization_condition(self, authorization_condition):
        """
        Sets the authorization_condition of this CreateColumnMaskDetails.

        :param authorization_condition: The authorization_condition of this CreateColumnMaskDetails.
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
