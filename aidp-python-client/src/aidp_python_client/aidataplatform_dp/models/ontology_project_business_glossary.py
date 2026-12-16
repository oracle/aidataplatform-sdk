# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OntologyProjectBusinessGlossary(object):
    """
    Business glossary entries configured for an ontology project.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new OntologyProjectBusinessGlossary object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param business_glossary:
            The value to assign to the business_glossary property of this OntologyProjectBusinessGlossary.
        :type business_glossary: list[oci.aidataplatform_dp.models.OntologyProjectBusinessGlossaryEntry]

        """
        self.swagger_types = {
            'business_glossary': 'list[OntologyProjectBusinessGlossaryEntry]'
        }
        self.attribute_map = {
            'business_glossary': 'businessGlossary'
        }
        self._business_glossary = None

    @property
    def business_glossary(self):
        """
        **[Required]** Gets the business_glossary of this OntologyProjectBusinessGlossary.
        Configured business glossary entries.


        :return: The business_glossary of this OntologyProjectBusinessGlossary.
        :rtype: list[oci.aidataplatform_dp.models.OntologyProjectBusinessGlossaryEntry]
        """
        return self._business_glossary

    @business_glossary.setter
    def business_glossary(self, business_glossary):
        """
        Sets the business_glossary of this OntologyProjectBusinessGlossary.
        Configured business glossary entries.


        :param business_glossary: The business_glossary of this OntologyProjectBusinessGlossary.
        :type: list[oci.aidataplatform_dp.models.OntologyProjectBusinessGlossaryEntry]
        """
        self._business_glossary = business_glossary

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
