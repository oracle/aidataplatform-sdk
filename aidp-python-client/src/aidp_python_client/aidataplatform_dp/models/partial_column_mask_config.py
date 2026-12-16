# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class PartialColumnMaskConfig(object):
    """
    Partial masking is supported only for strings and defaults to the * character.
    Source NULL remains NULL. An input with length less than or equal to the retained
    count is fully masked. Preserve length applies to the entire masked result.
    """

    #: A constant which can be used with the retain_position property of a PartialColumnMaskConfig.
    #: This constant has a value of "BEGINNING"
    RETAIN_POSITION_BEGINNING = "BEGINNING"

    #: A constant which can be used with the retain_position property of a PartialColumnMaskConfig.
    #: This constant has a value of "END"
    RETAIN_POSITION_END = "END"

    def __init__(self, **kwargs):
        """
        Initializes a new PartialColumnMaskConfig object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param mask_character:
            The value to assign to the mask_character property of this PartialColumnMaskConfig.
        :type mask_character: str

        :param retained_character_count:
            The value to assign to the retained_character_count property of this PartialColumnMaskConfig.
        :type retained_character_count: int

        :param retain_position:
            The value to assign to the retain_position property of this PartialColumnMaskConfig.
            Allowed values for this property are: "BEGINNING", "END", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type retain_position: str

        :param is_length_preserved:
            The value to assign to the is_length_preserved property of this PartialColumnMaskConfig.
        :type is_length_preserved: bool

        """
        self.swagger_types = {
            'mask_character': 'str',
            'retained_character_count': 'int',
            'retain_position': 'str',
            'is_length_preserved': 'bool'
        }
        self.attribute_map = {
            'mask_character': 'maskCharacter',
            'retained_character_count': 'retainedCharacterCount',
            'retain_position': 'retainPosition',
            'is_length_preserved': 'isLengthPreserved'
        }
        self._mask_character = None
        self._retained_character_count = None
        self._retain_position = None
        self._is_length_preserved = None

    @property
    def mask_character(self):
        """
        Gets the mask_character of this PartialColumnMaskConfig.
        One Unicode character for the hidden string positions; omitted defaults to *.
        Semicolons, control/format characters, and unpaired surrogates are rejected.
        Custom characters are retained by management APIs and require matching
        query-engine support. Responses may omit this field for the default character.


        :return: The mask_character of this PartialColumnMaskConfig.
        :rtype: str
        """
        return self._mask_character

    @mask_character.setter
    def mask_character(self, mask_character):
        """
        Sets the mask_character of this PartialColumnMaskConfig.
        One Unicode character for the hidden string positions; omitted defaults to *.
        Semicolons, control/format characters, and unpaired surrogates are rejected.
        Custom characters are retained by management APIs and require matching
        query-engine support. Responses may omit this field for the default character.


        :param mask_character: The mask_character of this PartialColumnMaskConfig.
        :type: str
        """
        self._mask_character = mask_character

    @property
    def retained_character_count(self):
        """
        **[Required]** Gets the retained_character_count of this PartialColumnMaskConfig.
        The number of characters that remain visible.


        :return: The retained_character_count of this PartialColumnMaskConfig.
        :rtype: int
        """
        return self._retained_character_count

    @retained_character_count.setter
    def retained_character_count(self, retained_character_count):
        """
        Sets the retained_character_count of this PartialColumnMaskConfig.
        The number of characters that remain visible.


        :param retained_character_count: The retained_character_count of this PartialColumnMaskConfig.
        :type: int
        """
        self._retained_character_count = retained_character_count

    @property
    def retain_position(self):
        """
        **[Required]** Gets the retain_position of this PartialColumnMaskConfig.
        The side of the value whose characters remain visible.

        Allowed values for this property are: "BEGINNING", "END", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The retain_position of this PartialColumnMaskConfig.
        :rtype: str
        """
        return self._retain_position

    @retain_position.setter
    def retain_position(self, retain_position):
        """
        Sets the retain_position of this PartialColumnMaskConfig.
        The side of the value whose characters remain visible.


        :param retain_position: The retain_position of this PartialColumnMaskConfig.
        :type: str
        """
        allowed_values = ["BEGINNING", "END"]
        if not value_allowed_none_or_none_sentinel(retain_position, allowed_values):
            retain_position = 'UNKNOWN_ENUM_VALUE'
        self._retain_position = retain_position

    @property
    def is_length_preserved(self):
        """
        **[Required]** Gets the is_length_preserved of this PartialColumnMaskConfig.
        Whether the partially masked string preserves the source string length.


        :return: The is_length_preserved of this PartialColumnMaskConfig.
        :rtype: bool
        """
        return self._is_length_preserved

    @is_length_preserved.setter
    def is_length_preserved(self, is_length_preserved):
        """
        Sets the is_length_preserved of this PartialColumnMaskConfig.
        Whether the partially masked string preserves the source string length.


        :param is_length_preserved: The is_length_preserved of this PartialColumnMaskConfig.
        :type: bool
        """
        self._is_length_preserved = is_length_preserved

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
