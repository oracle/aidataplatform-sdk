# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class PatchOntologyProjectEnrichmentTableDetails(object):
    """
    Partial table enrichment update. All fields are optional. Empty objects are accepted; unknown fields and null values are ignored before forwarding to DFL.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new PatchOntologyProjectEnrichmentTableDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param description:
            The value to assign to the description property of this PatchOntologyProjectEnrichmentTableDetails.
        :type description: str

        :param compact_description:
            The value to assign to the compact_description property of this PatchOntologyProjectEnrichmentTableDetails.
        :type compact_description: str

        :param business_context:
            The value to assign to the business_context property of this PatchOntologyProjectEnrichmentTableDetails.
        :type business_context: str

        :param use_cases:
            The value to assign to the use_cases property of this PatchOntologyProjectEnrichmentTableDetails.
        :type use_cases: list[str]

        :param tags:
            The value to assign to the tags property of this PatchOntologyProjectEnrichmentTableDetails.
        :type tags: list[str]

        :param category:
            The value to assign to the category property of this PatchOntologyProjectEnrichmentTableDetails.
        :type category: str

        :param relationships:
            The value to assign to the relationships property of this PatchOntologyProjectEnrichmentTableDetails.
        :type relationships: list[object]

        """
        self.swagger_types = {
            'description': 'str',
            'compact_description': 'str',
            'business_context': 'str',
            'use_cases': 'list[str]',
            'tags': 'list[str]',
            'category': 'str',
            'relationships': 'list[object]'
        }
        self.attribute_map = {
            'description': 'description',
            'compact_description': 'compact_description',
            'business_context': 'business_context',
            'use_cases': 'use_cases',
            'tags': 'tags',
            'category': 'category',
            'relationships': 'relationships'
        }
        self._description = None
        self._compact_description = None
        self._business_context = None
        self._use_cases = None
        self._tags = None
        self._category = None
        self._relationships = None

    @property
    def description(self):
        """
        Gets the description of this PatchOntologyProjectEnrichmentTableDetails.
        Table description.


        :return: The description of this PatchOntologyProjectEnrichmentTableDetails.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this PatchOntologyProjectEnrichmentTableDetails.
        Table description.


        :param description: The description of this PatchOntologyProjectEnrichmentTableDetails.
        :type: str
        """
        self._description = description

    @property
    def compact_description(self):
        """
        Gets the compact_description of this PatchOntologyProjectEnrichmentTableDetails.
        Short table description.


        :return: The compact_description of this PatchOntologyProjectEnrichmentTableDetails.
        :rtype: str
        """
        return self._compact_description

    @compact_description.setter
    def compact_description(self, compact_description):
        """
        Sets the compact_description of this PatchOntologyProjectEnrichmentTableDetails.
        Short table description.


        :param compact_description: The compact_description of this PatchOntologyProjectEnrichmentTableDetails.
        :type: str
        """
        self._compact_description = compact_description

    @property
    def business_context(self):
        """
        Gets the business_context of this PatchOntologyProjectEnrichmentTableDetails.
        Business context for the table.


        :return: The business_context of this PatchOntologyProjectEnrichmentTableDetails.
        :rtype: str
        """
        return self._business_context

    @business_context.setter
    def business_context(self, business_context):
        """
        Sets the business_context of this PatchOntologyProjectEnrichmentTableDetails.
        Business context for the table.


        :param business_context: The business_context of this PatchOntologyProjectEnrichmentTableDetails.
        :type: str
        """
        self._business_context = business_context

    @property
    def use_cases(self):
        """
        Gets the use_cases of this PatchOntologyProjectEnrichmentTableDetails.
        Table use cases.


        :return: The use_cases of this PatchOntologyProjectEnrichmentTableDetails.
        :rtype: list[str]
        """
        return self._use_cases

    @use_cases.setter
    def use_cases(self, use_cases):
        """
        Sets the use_cases of this PatchOntologyProjectEnrichmentTableDetails.
        Table use cases.


        :param use_cases: The use_cases of this PatchOntologyProjectEnrichmentTableDetails.
        :type: list[str]
        """
        self._use_cases = use_cases

    @property
    def tags(self):
        """
        Gets the tags of this PatchOntologyProjectEnrichmentTableDetails.
        Table tags.


        :return: The tags of this PatchOntologyProjectEnrichmentTableDetails.
        :rtype: list[str]
        """
        return self._tags

    @tags.setter
    def tags(self, tags):
        """
        Sets the tags of this PatchOntologyProjectEnrichmentTableDetails.
        Table tags.


        :param tags: The tags of this PatchOntologyProjectEnrichmentTableDetails.
        :type: list[str]
        """
        self._tags = tags

    @property
    def category(self):
        """
        Gets the category of this PatchOntologyProjectEnrichmentTableDetails.
        Table category.


        :return: The category of this PatchOntologyProjectEnrichmentTableDetails.
        :rtype: str
        """
        return self._category

    @category.setter
    def category(self, category):
        """
        Sets the category of this PatchOntologyProjectEnrichmentTableDetails.
        Table category.


        :param category: The category of this PatchOntologyProjectEnrichmentTableDetails.
        :type: str
        """
        self._category = category

    @property
    def relationships(self):
        """
        Gets the relationships of this PatchOntologyProjectEnrichmentTableDetails.
        Structured table relationships owned by DFL. Each object allows at most 20 top-level keys, nesting depth 8, and 200 total object entries and array elements, counting the root object as depth 1.


        :return: The relationships of this PatchOntologyProjectEnrichmentTableDetails.
        :rtype: list[object]
        """
        return self._relationships

    @relationships.setter
    def relationships(self, relationships):
        """
        Sets the relationships of this PatchOntologyProjectEnrichmentTableDetails.
        Structured table relationships owned by DFL. Each object allows at most 20 top-level keys, nesting depth 8, and 200 total object entries and array elements, counting the root object as depth 1.


        :param relationships: The relationships of this PatchOntologyProjectEnrichmentTableDetails.
        :type: list[object]
        """
        self._relationships = relationships

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
