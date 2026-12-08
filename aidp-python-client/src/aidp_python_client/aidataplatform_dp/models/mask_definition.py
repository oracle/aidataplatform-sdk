# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class MaskDefinition(object):
    """
    A closed, versioned Phase One guided-mask definition. `FULL` requires exactly
    `fullMaskConfig`; `PARTIAL` requires exactly `partialMaskConfig`. Pattern, regex,
    null, expression, and customer-authored SQL masks are not accepted in Phase One.
    """

    #: A constant which can be used with the type property of a MaskDefinition.
    #: This constant has a value of "FULL"
    TYPE_FULL = "FULL"

    #: A constant which can be used with the type property of a MaskDefinition.
    #: This constant has a value of "PARTIAL"
    TYPE_PARTIAL = "PARTIAL"

    def __init__(self, **kwargs):
        """
        Initializes a new MaskDefinition object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param schema_version:
            The value to assign to the schema_version property of this MaskDefinition.
        :type schema_version: str

        :param type:
            The value to assign to the type property of this MaskDefinition.
            Allowed values for this property are: "FULL", "PARTIAL", 'UNKNOWN_ENUM_VALUE'.
            Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.
        :type type: str

        :param full_mask_config:
            The value to assign to the full_mask_config property of this MaskDefinition.
        :type full_mask_config: oci.aidataplatform_dp.models.FullColumnMaskConfig

        :param partial_mask_config:
            The value to assign to the partial_mask_config property of this MaskDefinition.
        :type partial_mask_config: oci.aidataplatform_dp.models.PartialColumnMaskConfig

        """
        self.swagger_types = {
            'schema_version': 'str',
            'type': 'str',
            'full_mask_config': 'FullColumnMaskConfig',
            'partial_mask_config': 'PartialColumnMaskConfig'
        }
        self.attribute_map = {
            'schema_version': 'schemaVersion',
            'type': 'type',
            'full_mask_config': 'fullMaskConfig',
            'partial_mask_config': 'partialMaskConfig'
        }
        self._schema_version = None
        self._type = None
        self._full_mask_config = None
        self._partial_mask_config = None

    @property
    def schema_version(self):
        """
        **[Required]** Gets the schema_version of this MaskDefinition.
        The column-mask definition schema version.


        :return: The schema_version of this MaskDefinition.
        :rtype: str
        """
        return self._schema_version

    @schema_version.setter
    def schema_version(self, schema_version):
        """
        Sets the schema_version of this MaskDefinition.
        The column-mask definition schema version.


        :param schema_version: The schema_version of this MaskDefinition.
        :type: str
        """
        self._schema_version = schema_version

    @property
    def type(self):
        """
        **[Required]** Gets the type of this MaskDefinition.
        The guided mask type.

        Allowed values for this property are: "FULL", "PARTIAL", 'UNKNOWN_ENUM_VALUE'.
        Any unrecognized values returned by a service will be mapped to 'UNKNOWN_ENUM_VALUE'.


        :return: The type of this MaskDefinition.
        :rtype: str
        """
        return self._type

    @type.setter
    def type(self, type):
        """
        Sets the type of this MaskDefinition.
        The guided mask type.


        :param type: The type of this MaskDefinition.
        :type: str
        """
        allowed_values = ["FULL", "PARTIAL"]
        if not value_allowed_none_or_none_sentinel(type, allowed_values):
            type = 'UNKNOWN_ENUM_VALUE'
        self._type = type

    @property
    def full_mask_config(self):
        """
        Gets the full_mask_config of this MaskDefinition.

        :return: The full_mask_config of this MaskDefinition.
        :rtype: oci.aidataplatform_dp.models.FullColumnMaskConfig
        """
        return self._full_mask_config

    @full_mask_config.setter
    def full_mask_config(self, full_mask_config):
        """
        Sets the full_mask_config of this MaskDefinition.

        :param full_mask_config: The full_mask_config of this MaskDefinition.
        :type: oci.aidataplatform_dp.models.FullColumnMaskConfig
        """
        self._full_mask_config = full_mask_config

    @property
    def partial_mask_config(self):
        """
        Gets the partial_mask_config of this MaskDefinition.

        :return: The partial_mask_config of this MaskDefinition.
        :rtype: oci.aidataplatform_dp.models.PartialColumnMaskConfig
        """
        return self._partial_mask_config

    @partial_mask_config.setter
    def partial_mask_config(self, partial_mask_config):
        """
        Sets the partial_mask_config of this MaskDefinition.

        :param partial_mask_config: The partial_mask_config of this MaskDefinition.
        :type: oci.aidataplatform_dp.models.PartialColumnMaskConfig
        """
        self._partial_mask_config = partial_mask_config

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
