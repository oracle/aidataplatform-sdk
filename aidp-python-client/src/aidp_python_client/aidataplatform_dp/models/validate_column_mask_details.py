# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class ValidateColumnMaskDetails(object):
    """
    A prospective Phase One guided mask to validate without reading target-table data.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new ValidateColumnMaskDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param column_name:
            The value to assign to the column_name property of this ValidateColumnMaskDetails.
        :type column_name: str

        :param definition:
            The value to assign to the definition property of this ValidateColumnMaskDetails.
        :type definition: oci.aidataplatform_dp.models.MaskDefinition

        :param authorization_condition:
            The value to assign to the authorization_condition property of this ValidateColumnMaskDetails.
        :type authorization_condition: oci.aidataplatform_dp.models.ColumnMaskAuthorizationCondition

        """
        self.swagger_types = {
            'column_name': 'str',
            'definition': 'MaskDefinition',
            'authorization_condition': 'ColumnMaskAuthorizationCondition'
        }
        self.attribute_map = {
            'column_name': 'columnName',
            'definition': 'definition',
            'authorization_condition': 'authorizationCondition'
        }
        self._column_name = None
        self._definition = None
        self._authorization_condition = None

    @property
    def column_name(self):
        """
        **[Required]** Gets the column_name of this ValidateColumnMaskDetails.
        The canonical name of the protected column.


        :return: The column_name of this ValidateColumnMaskDetails.
        :rtype: str
        """
        return self._column_name

    @column_name.setter
    def column_name(self, column_name):
        """
        Sets the column_name of this ValidateColumnMaskDetails.
        The canonical name of the protected column.


        :param column_name: The column_name of this ValidateColumnMaskDetails.
        :type: str
        """
        self._column_name = column_name

    @property
    def definition(self):
        """
        **[Required]** Gets the definition of this ValidateColumnMaskDetails.

        :return: The definition of this ValidateColumnMaskDetails.
        :rtype: oci.aidataplatform_dp.models.MaskDefinition
        """
        return self._definition

    @definition.setter
    def definition(self, definition):
        """
        Sets the definition of this ValidateColumnMaskDetails.

        :param definition: The definition of this ValidateColumnMaskDetails.
        :type: oci.aidataplatform_dp.models.MaskDefinition
        """
        self._definition = definition

    @property
    def authorization_condition(self):
        """
        **[Required]** Gets the authorization_condition of this ValidateColumnMaskDetails.

        :return: The authorization_condition of this ValidateColumnMaskDetails.
        :rtype: oci.aidataplatform_dp.models.ColumnMaskAuthorizationCondition
        """
        return self._authorization_condition

    @authorization_condition.setter
    def authorization_condition(self, authorization_condition):
        """
        Sets the authorization_condition of this ValidateColumnMaskDetails.

        :param authorization_condition: The authorization_condition of this ValidateColumnMaskDetails.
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
