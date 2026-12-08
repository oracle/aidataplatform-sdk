# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class PatchOntologyProjectEnrichmentColumnDetails(object):
    """
    Partial column enrichment update. All fields are optional. Empty objects are accepted; unknown fields and null values are ignored before forwarding to DFL.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new PatchOntologyProjectEnrichmentColumnDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param description:
            The value to assign to the description property of this PatchOntologyProjectEnrichmentColumnDetails.
        :type description: str

        :param tags:
            The value to assign to the tags property of this PatchOntologyProjectEnrichmentColumnDetails.
        :type tags: list[str]

        :param category:
            The value to assign to the category property of this PatchOntologyProjectEnrichmentColumnDetails.
        :type category: str

        """
        self.swagger_types = {
            'description': 'str',
            'tags': 'list[str]',
            'category': 'str'
        }
        self.attribute_map = {
            'description': 'description',
            'tags': 'tags',
            'category': 'category'
        }
        self._description = None
        self._tags = None
        self._category = None

    @property
    def description(self):
        """
        Gets the description of this PatchOntologyProjectEnrichmentColumnDetails.
        Column description.


        :return: The description of this PatchOntologyProjectEnrichmentColumnDetails.
        :rtype: str
        """
        return self._description

    @description.setter
    def description(self, description):
        """
        Sets the description of this PatchOntologyProjectEnrichmentColumnDetails.
        Column description.


        :param description: The description of this PatchOntologyProjectEnrichmentColumnDetails.
        :type: str
        """
        self._description = description

    @property
    def tags(self):
        """
        Gets the tags of this PatchOntologyProjectEnrichmentColumnDetails.
        Column tags.


        :return: The tags of this PatchOntologyProjectEnrichmentColumnDetails.
        :rtype: list[str]
        """
        return self._tags

    @tags.setter
    def tags(self, tags):
        """
        Sets the tags of this PatchOntologyProjectEnrichmentColumnDetails.
        Column tags.


        :param tags: The tags of this PatchOntologyProjectEnrichmentColumnDetails.
        :type: list[str]
        """
        self._tags = tags

    @property
    def category(self):
        """
        Gets the category of this PatchOntologyProjectEnrichmentColumnDetails.
        Column category.


        :return: The category of this PatchOntologyProjectEnrichmentColumnDetails.
        :rtype: str
        """
        return self._category

    @category.setter
    def category(self, category):
        """
        Sets the category of this PatchOntologyProjectEnrichmentColumnDetails.
        Column category.


        :param category: The category of this PatchOntologyProjectEnrichmentColumnDetails.
        :type: str
        """
        self._category = category

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
