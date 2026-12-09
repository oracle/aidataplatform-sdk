# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class ColumnMaskTarget(object):
    """
    The table and named column protected by a column mask.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new ColumnMaskTarget object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param table_key:
            The value to assign to the table_key property of this ColumnMaskTarget.
        :type table_key: str

        :param column_name:
            The value to assign to the column_name property of this ColumnMaskTarget.
        :type column_name: str

        :param column_type:
            The value to assign to the column_type property of this ColumnMaskTarget.
        :type column_type: str

        """
        self.swagger_types = {
            'table_key': 'str',
            'column_name': 'str',
            'column_type': 'str'
        }
        self.attribute_map = {
            'table_key': 'tableKey',
            'column_name': 'columnName',
            'column_type': 'columnType'
        }
        self._table_key = None
        self._column_name = None
        self._column_type = None

    @property
    def table_key(self):
        """
        **[Required]** Gets the table_key of this ColumnMaskTarget.
        The fully qualified table name in the format catalog.schema.table.


        :return: The table_key of this ColumnMaskTarget.
        :rtype: str
        """
        return self._table_key

    @table_key.setter
    def table_key(self, table_key):
        """
        Sets the table_key of this ColumnMaskTarget.
        The fully qualified table name in the format catalog.schema.table.


        :param table_key: The table_key of this ColumnMaskTarget.
        :type: str
        """
        self._table_key = table_key

    @property
    def column_name(self):
        """
        **[Required]** Gets the column_name of this ColumnMaskTarget.
        The canonical name of the protected column.


        :return: The column_name of this ColumnMaskTarget.
        :rtype: str
        """
        return self._column_name

    @column_name.setter
    def column_name(self, column_name):
        """
        Sets the column_name of this ColumnMaskTarget.
        The canonical name of the protected column.


        :param column_name: The column_name of this ColumnMaskTarget.
        :type: str
        """
        self._column_name = column_name

    @property
    def column_type(self):
        """
        **[Required]** Gets the column_type of this ColumnMaskTarget.
        The canonical logical type of the protected column.


        :return: The column_type of this ColumnMaskTarget.
        :rtype: str
        """
        return self._column_type

    @column_type.setter
    def column_type(self, column_type):
        """
        Sets the column_type of this ColumnMaskTarget.
        The canonical logical type of the protected column.


        :param column_type: The column_type of this ColumnMaskTarget.
        :type: str
        """
        self._column_type = column_type

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
