# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OntologyManagerPermissionCollection(object):
    """
    Direct permission grants on an Ontology Manager scope.
    """

    #: A constant which can be used with the effective_permission property of a OntologyManagerPermissionCollection.
    #: This constant has a value of "READ"
    EFFECTIVE_PERMISSION_READ = "READ"

    #: A constant which can be used with the effective_permission property of a OntologyManagerPermissionCollection.
    #: This constant has a value of "USE"
    EFFECTIVE_PERMISSION_USE = "USE"

    #: A constant which can be used with the effective_permission property of a OntologyManagerPermissionCollection.
    #: This constant has a value of "MANAGE"
    EFFECTIVE_PERMISSION_MANAGE = "MANAGE"

    #: A constant which can be used with the effective_permission property of a OntologyManagerPermissionCollection.
    #: This constant has a value of "ADMIN"
    EFFECTIVE_PERMISSION_ADMIN = "ADMIN"

    def __init__(self, **kwargs):
        """
        Initializes a new OntologyManagerPermissionCollection object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param effective_permission:
            The value to assign to the effective_permission property of this OntologyManagerPermissionCollection.
            Allowed values for this property are: "READ", "USE", "MANAGE", "ADMIN"
        :type effective_permission: str

        :param permissions:
            The value to assign to the permissions property of this OntologyManagerPermissionCollection.
        :type permissions: oci.aidataplatform_dp.models.OntologyManagerReadPermissions

        :param d:
            The value to assign to the d property of this OntologyManagerPermissionCollection.
        :type d: dict(str, str)

        """
        self.swagger_types = {
            'effective_permission': 'str',
            'permissions': 'OntologyManagerReadPermissions',
            'd': 'dict(str, str)'
        }
        self.attribute_map = {
            'effective_permission': 'effectivePermission',
            'permissions': 'permissions',
            'd': 'd'
        }
        self._effective_permission = None
        self._permissions = None
        self._d = None

    @property
    def effective_permission(self):
        """
        Gets the effective_permission of this OntologyManagerPermissionCollection.
        Strongest effective permission for the authenticated caller on this scope, including group, role, inherited, and instance platform administrator access. Workspace administration alone does not grant ontology access. Returned by permission GET operations; omitted by older services. Clients must disable mutations when this value is absent.

        Allowed values for this property are: "READ", "USE", "MANAGE", "ADMIN"


        :return: The effective_permission of this OntologyManagerPermissionCollection.
        :rtype: str
        """
        return self._effective_permission

    @effective_permission.setter
    def effective_permission(self, effective_permission):
        """
        Sets the effective_permission of this OntologyManagerPermissionCollection.
        Strongest effective permission for the authenticated caller on this scope, including group, role, inherited, and instance platform administrator access. Workspace administration alone does not grant ontology access. Returned by permission GET operations; omitted by older services. Clients must disable mutations when this value is absent.


        :param effective_permission: The effective_permission of this OntologyManagerPermissionCollection.
        :type: str
        """
        allowed_values = ["READ", "USE", "MANAGE", "ADMIN"]
        if not value_allowed_none_or_none_sentinel(effective_permission, allowed_values):
            raise ValueError(
                f"Invalid value for `effective_permission`, must be None or one of {allowed_values}"
            )
        self._effective_permission = effective_permission

    @property
    def permissions(self):
        """
        **[Required]** Gets the permissions of this OntologyManagerPermissionCollection.

        :return: The permissions of this OntologyManagerPermissionCollection.
        :rtype: oci.aidataplatform_dp.models.OntologyManagerReadPermissions
        """
        return self._permissions

    @permissions.setter
    def permissions(self, permissions):
        """
        Sets the permissions of this OntologyManagerPermissionCollection.

        :param permissions: The permissions of this OntologyManagerPermissionCollection.
        :type: oci.aidataplatform_dp.models.OntologyManagerReadPermissions
        """
        self._permissions = permissions

    @property
    def d(self):
        """
        **[Required]** Gets the d of this OntologyManagerPermissionCollection.
        One-based display-name map referenced by each grant's d field. Indices are deterministic only within this response.


        :return: The d of this OntologyManagerPermissionCollection.
        :rtype: dict(str, str)
        """
        return self._d

    @d.setter
    def d(self, d):
        """
        Sets the d of this OntologyManagerPermissionCollection.
        One-based display-name map referenced by each grant's d field. Indices are deterministic only within this response.


        :param d: The d of this OntologyManagerPermissionCollection.
        :type: dict(str, str)
        """
        self._d = d

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
