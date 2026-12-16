# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class ColumnMaskSummary(object):
    """
    Response-only discovery metadata for a protected table column.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new ColumnMaskSummary object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param column_name:
            The value to assign to the column_name property of this ColumnMaskSummary.
        :type column_name: str

        :param mask_key:
            The value to assign to the mask_key property of this ColumnMaskSummary.
        :type mask_key: str

        """
        self.swagger_types = {
            'column_name': 'str',
            'mask_key': 'str'
        }
        self.attribute_map = {
            'column_name': 'columnName',
            'mask_key': 'maskKey'
        }
        self._column_name = None
        self._mask_key = None

    @property
    def column_name(self):
        """
        **[Required]** Gets the column_name of this ColumnMaskSummary.
        The canonical name of the protected column.


        :return: The column_name of this ColumnMaskSummary.
        :rtype: str
        """
        return self._column_name

    @column_name.setter
    def column_name(self, column_name):
        """
        Sets the column_name of this ColumnMaskSummary.
        The canonical name of the protected column.


        :param column_name: The column_name of this ColumnMaskSummary.
        :type: str
        """
        self._column_name = column_name

    @property
    def mask_key(self):
        """
        **[Required]** Gets the mask_key of this ColumnMaskSummary.
        The opaque, stable mask key used to correlate the lifecycle resource.


        :return: The mask_key of this ColumnMaskSummary.
        :rtype: str
        """
        return self._mask_key

    @mask_key.setter
    def mask_key(self, mask_key):
        """
        Sets the mask_key of this ColumnMaskSummary.
        The opaque, stable mask key used to correlate the lifecycle resource.


        :param mask_key: The mask_key of this ColumnMaskSummary.
        :type: str
        """
        self._mask_key = mask_key

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
