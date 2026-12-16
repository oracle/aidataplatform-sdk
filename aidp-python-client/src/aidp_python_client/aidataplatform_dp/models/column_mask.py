# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class ColumnMask(object):
    """
    The column-mask definition stored in Ranger. Actor information is recorded in
    API audit events. This response does not report query-engine refresh status.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new ColumnMask object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param key:
            The value to assign to the key property of this ColumnMask.
        :type key: str

        :param display_name:
            The value to assign to the display_name property of this ColumnMask.
        :type display_name: str

        :param description:
            The value to assign to the description property of this ColumnMask.
        :type description: str

        :param target:
            The value to assign to the target property of this ColumnMask.
        :type target: oci.aidataplatform_dp.models.ColumnMaskTarget

        :param definition:
            The value to assign to the definition property of this ColumnMask.
        :type definition: oci.aidataplatform_dp.models.MaskDefinition

        :param authorization_condition:
            The value to assign to the authorization_condition property of this ColumnMask.
        :type authorization_condition: oci.aidataplatform_dp.models.ColumnMaskAuthorizationCondition

        :param version:
            The value to assign to the version property of this ColumnMask.
        :type version: int

        """
        self.swagger_types = {
            'key': 'str',
            'display_name': 'str',
            'description': 'str',
            'target': 'ColumnMaskTarget',
            'definition': 'MaskDefinition',
            'authorization_condition': 'ColumnMaskAuthorizationCondition',
            'version': 'int'
        }
        self.attribute_map = {
            'key': 'key',
            'display_name': 'displayName',
            'description': 'description',
            'target': 'target',
            'definition': 'definition',
            'authorization_condition': 'authorizationCondition',
            'version': 'version'
        }
        self._key = None
        self._display_name = None
        self._description = None
        self._target = None
        self._definition = None
        self._authorization_condition = None
        self._version = None

    @property
    def key(self):
        """
        **[Required]** Gets the key of this ColumnMask.
        The opaque, stable mask identity returned by the authoritative policy writer.


        :return: The key of this ColumnMask.
        :rtype: str
        """
        return self._key

    @key.setter
    def key(self, key):
        """
        Sets the key of this ColumnMask.
        The opaque, stable mask identity returned by the authoritative policy writer.


        :param key: The key of this ColumnMask.
        :type: str
        """
        self._key = key

    @property
    def display_name(self):
        """
        **[Required]** Gets the display_name of this ColumnMask.
        A user-friendly name for the column mask.


        :return: The display_name of this ColumnMask.
        :rtype: str
        """
        return self._display_name

    @display_name.setter
    def display_name(self, display_name):
        """
        Sets the display_name of this ColumnMask.
        A user-friendly name for the column mask.


        :param display_name: The display_name of this ColumnMask.
        :type: str
        """
        self._display_name = display_name

    @property
    def description(self):
        """
        **[Required]** Gets the description of this ColumnMask.
        The purpose of the column mask.


        :return: The description of this ColumnMask.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this ColumnMask.
        The purpose of the column mask.


        :param description: The description of this ColumnMask.
        :type: str
        """
        self._description = description

    @property
    def target(self):
        """
        **[Required]** Gets the target of this ColumnMask.

        :return: The target of this ColumnMask.
        :rtype: oci.aidataplatform_dp.models.ColumnMaskTarget
        """
        return self._target

    @target.setter
    def target(self, target):
        """
        Sets the target of this ColumnMask.

        :param target: The target of this ColumnMask.
        :type: oci.aidataplatform_dp.models.ColumnMaskTarget
        """
        self._target = target

    @property
    def definition(self):
        """
        **[Required]** Gets the definition of this ColumnMask.

        :return: The definition of this ColumnMask.
        :rtype: oci.aidataplatform_dp.models.MaskDefinition
        """
        return self._definition

    @definition.setter
    def definition(self, definition):
        """
        Sets the definition of this ColumnMask.

        :param definition: The definition of this ColumnMask.
        :type: oci.aidataplatform_dp.models.MaskDefinition
        """
        self._definition = definition

    @property
    def authorization_condition(self):
        """
        **[Required]** Gets the authorization_condition of this ColumnMask.

        :return: The authorization_condition of this ColumnMask.
        :rtype: oci.aidataplatform_dp.models.ColumnMaskAuthorizationCondition
        """
        return self._authorization_condition

    @authorization_condition.setter
    def authorization_condition(self, authorization_condition):
        """
        Sets the authorization_condition of this ColumnMask.

        :param authorization_condition: The authorization_condition of this ColumnMask.
        :type: oci.aidataplatform_dp.models.ColumnMaskAuthorizationCondition
        """
        self._authorization_condition = authorization_condition

    @property
    def version(self):
        """
        **[Required]** Gets the version of this ColumnMask.
        The authoritative policy version used for optimistic concurrency.


        :return: The version of this ColumnMask.
        :rtype: int
        """
        return self._version

    @version.setter
    def version(self, version):
        """
        Sets the version of this ColumnMask.
        The authoritative policy version used for optimistic concurrency.


        :param version: The version of this ColumnMask.
        :type: int
        """
        self._version = version

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
