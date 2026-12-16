# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class FullColumnMaskConfig(object):
    """
    FULL masks support strings, TINYINT, SMALLINT, INT, INTEGER, BIGINT, FLOAT,
    DOUBLE, DECIMAL(precision,scale), DATE, TIMESTAMP, TIMESTAMP_NTZ, BOOLEAN and BINARY.
    NUMBER columns use the DECIMAL metadata type with its actual precision and scale.
    Decimal precision must be 1 through 38 and scale must be 0 through precision.
    String columns require isLengthPreserved and use maskCharacter; non-string columns
    forbid isLengthPreserved and use replacementValue. Source NULL remains NULL.
    ARRAY, MAP, STRUCT, nested fields, intervals and pattern masks are not supported.
    Matching query-engine support is required before enabling authoring.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new FullColumnMaskConfig object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param mask_character:
            The value to assign to the mask_character property of this FullColumnMaskConfig.
        :type mask_character: str

        :param replacement_value:
            The value to assign to the replacement_value property of this FullColumnMaskConfig.
        :type replacement_value: str

        :param is_length_preserved:
            The value to assign to the is_length_preserved property of this FullColumnMaskConfig.
        :type is_length_preserved: bool

        """
        self.swagger_types = {
            'mask_character': 'str',
            'replacement_value': 'str',
            'is_length_preserved': 'bool'
        }
        self.attribute_map = {
            'mask_character': 'maskCharacter',
            'replacement_value': 'replacementValue',
            'is_length_preserved': 'isLengthPreserved'
        }
        self._mask_character = None
        self._replacement_value = None
        self._is_length_preserved = None

    @property
    def mask_character(self):
        """
        Gets the mask_character of this FullColumnMaskConfig.
        One Unicode character for string masks; omitted defaults to *.
        Semicolons, control/format characters, and unpaired surrogates are rejected.
        The legacy numeric string \"0\" remains accepted when replacementValue is absent
        or \"0\". This field is not accepted for DATE, TIMESTAMP, TIMESTAMP_NTZ, BOOLEAN or BINARY.
        Responses may omit this field for the default character.


        :return: The mask_character of this FullColumnMaskConfig.
        :rtype: str
        """
        return self._mask_character

    @mask_character.setter
    def mask_character(self, mask_character):
        """
        Sets the mask_character of this FullColumnMaskConfig.
        One Unicode character for string masks; omitted defaults to *.
        Semicolons, control/format characters, and unpaired surrogates are rejected.
        The legacy numeric string \"0\" remains accepted when replacementValue is absent
        or \"0\". This field is not accepted for DATE, TIMESTAMP, TIMESTAMP_NTZ, BOOLEAN or BINARY.
        Responses may omit this field for the default character.


        :param mask_character: The mask_character of this FullColumnMaskConfig.
        :type: str
        """
        self._mask_character = mask_character

    @property
    def replacement_value(self):
        """
        Gets the replacement_value of this FullColumnMaskConfig.
        Complete literal for non-string FULL masks, supplied as a JSON string.
        Required for BINARY; optional for the other supported types.
        Validated against the authoritative column type before saving; never SQL.
        Omission uses numeric 0 (cast to the target type and decimal scale), DATE
        1900-01-01, TIMESTAMP 1900-01-01T00:00:00.000000Z, TIMESTAMP_NTZ
        1900-01-01T00:00:00.000000, or BOOLEAN false.
        Integers must fit their target range. DECIMAL must fit precision and scale
        without rounding. FLOAT and DOUBLE must be finite and must not underflow to zero.
        DATE uses YYYY-MM-DD. TIMESTAMP uses YYYY-MM-DDTHH:mm:ss with an explicit Z
        or numeric offset; TIMESTAMP_NTZ uses the same format without an offset.
        Timestamps allow at most six fractional digits. BOOLEAN accepts true or false.
        BINARY encodes the supplied text as UTF-8 bytes, including empty text; hex and
        base64 are not decoded.
        Empty literals for non-binary types, malformed or out-of-range typed literals,
        and JSON null replacements for BINARY are rejected.
        String masks must use maskCharacter instead. Responses may omit numeric zero.


        :return: The replacement_value of this FullColumnMaskConfig.
        :rtype: str
        """
        return self._replacement_value

    @replacement_value.setter
    def replacement_value(self, replacement_value):
        """
        Sets the replacement_value of this FullColumnMaskConfig.
        Complete literal for non-string FULL masks, supplied as a JSON string.
        Required for BINARY; optional for the other supported types.
        Validated against the authoritative column type before saving; never SQL.
        Omission uses numeric 0 (cast to the target type and decimal scale), DATE
        1900-01-01, TIMESTAMP 1900-01-01T00:00:00.000000Z, TIMESTAMP_NTZ
        1900-01-01T00:00:00.000000, or BOOLEAN false.
        Integers must fit their target range. DECIMAL must fit precision and scale
        without rounding. FLOAT and DOUBLE must be finite and must not underflow to zero.
        DATE uses YYYY-MM-DD. TIMESTAMP uses YYYY-MM-DDTHH:mm:ss with an explicit Z
        or numeric offset; TIMESTAMP_NTZ uses the same format without an offset.
        Timestamps allow at most six fractional digits. BOOLEAN accepts true or false.
        BINARY encodes the supplied text as UTF-8 bytes, including empty text; hex and
        base64 are not decoded.
        Empty literals for non-binary types, malformed or out-of-range typed literals,
        and JSON null replacements for BINARY are rejected.
        String masks must use maskCharacter instead. Responses may omit numeric zero.


        :param replacement_value: The replacement_value of this FullColumnMaskConfig.
        :type: str
        """
        self._replacement_value = replacement_value

    @property
    def is_length_preserved(self):
        """
        Gets the is_length_preserved of this FullColumnMaskConfig.
        Whether the masked string preserves the source string length.


        :return: The is_length_preserved of this FullColumnMaskConfig.
        :rtype: bool
        """
        return self._is_length_preserved

    @is_length_preserved.setter
    def is_length_preserved(self, is_length_preserved):
        """
        Sets the is_length_preserved of this FullColumnMaskConfig.
        Whether the masked string preserves the source string length.


        :param is_length_preserved: The is_length_preserved of this FullColumnMaskConfig.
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
