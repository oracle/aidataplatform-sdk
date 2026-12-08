# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class NotificationRuleResourceSelector(object):
    """
    Selects a resource by stable identifier. Selectors are combined with OR.
    Supported parent resource types are WORKSPACE, CATALOG and PRIVATE_NETWORK_PROFILE. LINEAGE_IMPORT selects all
    lineage import/deletion notifications addressed to the rule owner within this AIDP.
    LINEAGE_IMPORT requires a USER RESOURCE rule, must be the only selector, and forbids
    workspaceKey, resourceKey, subresource fields and duration thresholds. Its triggers
    are IMPORT_LINEAGE and DELETE_LINEAGE_IMPORT. For WORKSPACE and CATALOG, resourceKey is required,
    except that a WORKSPACE selector may omit it when the rule has workspaceKey; it then
    selects that workspace. A USER RESOURCE rule for CREATE_WORKSPACE or CREATE_CATALOG may omit
    the parent key to select the owner's creation events, including future resources. This
    requires workspace CREATE or catalog CREATECATALOG permission respectively, and no workspace,
    child selectors or duration threshold. PRIVATE_NETWORK_PROFILE requires instance-admin access
    and a RESOURCE rule without workspace, child selectors or duration threshold. Its key may be
    omitted only for USER rules whose triggers are all CREATE_PRIVATE_NETWORK_PROFILE;
    DELETE_PRIVATE_NETWORK_PROFILE requires an explicit profile key.
    AGENT_FLOW, JOB (or WORKFLOW_JOB), CLUSTER and FOLDER are selected as subresource types
    under WORKSPACE. SCHEMA, TABLE and VOLUME are selected under CATALOG. FOLDER also selects
    folders inside catalog volumes. Workspace FOLDER keys use relative paths such as
    Shared/example1. Catalog FOLDER keys use schema.volume.relative/path, with resourceKey
    identifying the catalog. Only the first two dots separate schema and volume; remaining
    dots belong to the folder path. Folder selections include descendants at slash boundaries and
    reject absolute paths and traversal segments. A CATALOG VOLUME selection may use
    schema.volume to distinguish volumes in different schemas and includes folder operations
    within that volume. These children cannot be selected as parent resource types.
    Names are not identifiers.
    Subresource fields restrict the match to children of the selected resource.
    subResourceKeys requires subResourceType and resourceKey; subResourceType alone
    selects all children of that type under resourceKey.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new NotificationRuleResourceSelector object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param resource_type:
            The value to assign to the resource_type property of this NotificationRuleResourceSelector.
        :type resource_type: str

        :param resource_key:
            The value to assign to the resource_key property of this NotificationRuleResourceSelector.
        :type resource_key: str

        :param resource_name:
            The value to assign to the resource_name property of this NotificationRuleResourceSelector.
        :type resource_name: str

        :param sub_resource_type:
            The value to assign to the sub_resource_type property of this NotificationRuleResourceSelector.
        :type sub_resource_type: str

        :param sub_resource_keys:
            The value to assign to the sub_resource_keys property of this NotificationRuleResourceSelector.
        :type sub_resource_keys: list[str]

        """
        self.swagger_types = {
            'resource_type': 'str',
            'resource_key': 'str',
            'resource_name': 'str',
            'sub_resource_type': 'str',
            'sub_resource_keys': 'list[str]'
        }
        self.attribute_map = {
            'resource_type': 'resourceType',
            'resource_key': 'resourceKey',
            'resource_name': 'resourceName',
            'sub_resource_type': 'subResourceType',
            'sub_resource_keys': 'subResourceKeys'
        }
        self._resource_type = None
        self._resource_key = None
        self._resource_name = None
        self._sub_resource_type = None
        self._sub_resource_keys = None

    @property
    def resource_type(self):
        """
        **[Required]** Gets the resource_type of this NotificationRuleResourceSelector.
        Parent resource category: WORKSPACE, CATALOG or PRIVATE_NETWORK_PROFILE. WORKSPACE and CATALOG support child filters. LINEAGE_IMPORT retains its owner-scoped instance selection described above.


        :return: The resource_type of this NotificationRuleResourceSelector.
        :rtype: str
        """
        return self._resource_type

    @resource_type.setter
    def resource_type(self, resource_type):
        """
        Sets the resource_type of this NotificationRuleResourceSelector.
        Parent resource category: WORKSPACE, CATALOG or PRIVATE_NETWORK_PROFILE. WORKSPACE and CATALOG support child filters. LINEAGE_IMPORT retains its owner-scoped instance selection described above.


        :param resource_type: The resource_type of this NotificationRuleResourceSelector.
        :type: str
        """
        self._resource_type = resource_type

    @property
    def resource_key(self):
        """
        Gets the resource_key of this NotificationRuleResourceSelector.
        Stable parent resource identifier in the authorized data lake. A WORKSPACE selector may omit this key to use the rule workspaceKey; an explicit key must match it. Keyless USER RESOURCE creation rules follow this selector's permission and scope requirements. Must be absent for LINEAGE_IMPORT.


        :return: The resource_key of this NotificationRuleResourceSelector.
        :rtype: str
        """
        return self._resource_key

    @resource_key.setter
    def resource_key(self, resource_key):
        """
        Sets the resource_key of this NotificationRuleResourceSelector.
        Stable parent resource identifier in the authorized data lake. A WORKSPACE selector may omit this key to use the rule workspaceKey; an explicit key must match it. Keyless USER RESOURCE creation rules follow this selector's permission and scope requirements. Must be absent for LINEAGE_IMPORT.


        :param resource_key: The resource_key of this NotificationRuleResourceSelector.
        :type: str
        """
        self._resource_key = resource_key

    @property
    def resource_name(self):
        """
        Gets the resource_name of this NotificationRuleResourceSelector.
        Current name of the selected workspace or catalog resolved by the server for responses. Null or omitted when deleted, inaccessible, or unavailable. Not required on create or update, never persisted, and not used for matching. Names of resources selected through subresource filters are not returned.


        :return: The resource_name of this NotificationRuleResourceSelector.
        :rtype: str
        """
        return self._resource_name

    @resource_name.setter
    def resource_name(self, resource_name):
        """
        Sets the resource_name of this NotificationRuleResourceSelector.
        Current name of the selected workspace or catalog resolved by the server for responses. Null or omitted when deleted, inaccessible, or unavailable. Not required on create or update, never persisted, and not used for matching. Names of resources selected through subresource filters are not returned.


        :param resource_name: The resource_name of this NotificationRuleResourceSelector.
        :type: str
        """
        self._resource_name = resource_name

    @property
    def sub_resource_type(self):
        """
        Gets the sub_resource_type of this NotificationRuleResourceSelector.
        Child resource category, such as AGENT_FLOW, JOB, CLUSTER or FOLDER under WORKSPACE, or SCHEMA, TABLE, VOLUME or FOLDER under CATALOG. Requires resourceKey. Catalog folders are scoped through the schema and volume in subResourceKeys.


        :return: The sub_resource_type of this NotificationRuleResourceSelector.
        :rtype: str
        """
        return self._sub_resource_type

    @sub_resource_type.setter
    def sub_resource_type(self, sub_resource_type):
        """
        Sets the sub_resource_type of this NotificationRuleResourceSelector.
        Child resource category, such as AGENT_FLOW, JOB, CLUSTER or FOLDER under WORKSPACE, or SCHEMA, TABLE, VOLUME or FOLDER under CATALOG. Requires resourceKey. Catalog folders are scoped through the schema and volume in subResourceKeys.


        :param sub_resource_type: The sub_resource_type of this NotificationRuleResourceSelector.
        :type: str
        """
        self._sub_resource_type = sub_resource_type

    @property
    def sub_resource_keys(self):
        """
        Gets the sub_resource_keys of this NotificationRuleResourceSelector.
        Stable identifiers of selected sub-resources, such as job keys, cluster keys, or table keys;
        names are not identifiers. Workspace folders use relative/path. Catalog folders use
        schema.volume.relative/path; catalog volumes may use schema.volume. Compute SYSTEM rules require explicitly selected CLUSTER keys
        under WORKSPACE. Enabled Compute SYSTEM rules support at most 10 distinct clusters across all selectors. Other rules may omit this list to match all children of subResourceType,
        including children created later.


        :return: The sub_resource_keys of this NotificationRuleResourceSelector.
        :rtype: list[str]
        """
        return self._sub_resource_keys

    @sub_resource_keys.setter
    def sub_resource_keys(self, sub_resource_keys):
        """
        Sets the sub_resource_keys of this NotificationRuleResourceSelector.
        Stable identifiers of selected sub-resources, such as job keys, cluster keys, or table keys;
        names are not identifiers. Workspace folders use relative/path. Catalog folders use
        schema.volume.relative/path; catalog volumes may use schema.volume. Compute SYSTEM rules require explicitly selected CLUSTER keys
        under WORKSPACE. Enabled Compute SYSTEM rules support at most 10 distinct clusters across all selectors. Other rules may omit this list to match all children of subResourceType,
        including children created later.


        :param sub_resource_keys: The sub_resource_keys of this NotificationRuleResourceSelector.
        :type: list[str]
        """
        self._sub_resource_keys = sub_resource_keys

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
