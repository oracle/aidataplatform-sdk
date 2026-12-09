# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class EnrichOntologyProjectDetails(object):
    """
    Optional controls for project enrichment.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new EnrichOntologyProjectDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param force_re_enrich:
            The value to assign to the force_re_enrich property of this EnrichOntologyProjectDetails.
        :type force_re_enrich: bool

        """
        self.swagger_types = {
            'force_re_enrich': 'bool'
        }
        self.attribute_map = {
            'force_re_enrich': 'forceReEnrich'
        }
        self._force_re_enrich = None

    @property
    def force_re_enrich(self):
        """
        Gets the force_re_enrich of this EnrichOntologyProjectDetails.
        Re-enrich already enriched tables when true.


        :return: The force_re_enrich of this EnrichOntologyProjectDetails.
        :rtype: bool
        """
        return self._force_re_enrich

    @force_re_enrich.setter
    def force_re_enrich(self, force_re_enrich):
        """
        Sets the force_re_enrich of this EnrichOntologyProjectDetails.
        Re-enrich already enriched tables when true.


        :param force_re_enrich: The force_re_enrich of this EnrichOntologyProjectDetails.
        :type: bool
        """
        self._force_re_enrich = force_re_enrich

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
