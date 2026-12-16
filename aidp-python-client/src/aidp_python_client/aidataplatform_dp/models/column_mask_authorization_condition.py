# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class ColumnMaskAuthorizationCondition(object):
    """
    Roles and identity-provider groups whose members may receive the original value.
    Between 1 and 100 entries are required across both lists combined. Roles must be
    visible to the author. ADMIN permission does not implicitly grant unmask access.
    Membership does not grant table access; the caller must independently have SELECT permission.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new ColumnMaskAuthorizationCondition object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param allowed_roles:
            The value to assign to the allowed_roles property of this ColumnMaskAuthorizationCondition.
        :type allowed_roles: list[str]

        :param allowed_groups:
            The value to assign to the allowed_groups property of this ColumnMaskAuthorizationCondition.
        :type allowed_groups: list[str]

        """
        self.swagger_types = {
            'allowed_roles': 'list[str]',
            'allowed_groups': 'list[str]'
        }
        self.attribute_map = {
            'allowed_roles': 'allowedRoles',
            'allowed_groups': 'allowedGroups'
        }
        self._allowed_roles = None
        self._allowed_groups = None

    @property
    def allowed_roles(self):
        """
        **[Required]** Gets the allowed_roles of this ColumnMaskAuthorizationCondition.
        AIDP role keys whose members may receive the original value. Use the key returned
        by the Role APIs, not the displayName label. Each role must be visible to the author.


        :return: The allowed_roles of this ColumnMaskAuthorizationCondition.
        :rtype: list[str]
        """
        return self._allowed_roles

    @allowed_roles.setter
    def allowed_roles(self, allowed_roles):
        """
        Sets the allowed_roles of this ColumnMaskAuthorizationCondition.
        AIDP role keys whose members may receive the original value. Use the key returned
        by the Role APIs, not the displayName label. Each role must be visible to the author.


        :param allowed_roles: The allowed_roles of this ColumnMaskAuthorizationCondition.
        :type: list[str]
        """
        self._allowed_roles = allowed_roles

    @property
    def allowed_groups(self):
        """
        **[Required]** Gets the allowed_groups of this ColumnMaskAuthorizationCondition.
        Identity-provider group identifiers whose members may receive the original value.


        :return: The allowed_groups of this ColumnMaskAuthorizationCondition.
        :rtype: list[str]
        """
        return self._allowed_groups

    @allowed_groups.setter
    def allowed_groups(self, allowed_groups):
        """
        Sets the allowed_groups of this ColumnMaskAuthorizationCondition.
        Identity-provider group identifiers whose members may receive the original value.


        :param allowed_groups: The allowed_groups of this ColumnMaskAuthorizationCondition.
        :type: list[str]
        """
        self._allowed_groups = allowed_groups

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
