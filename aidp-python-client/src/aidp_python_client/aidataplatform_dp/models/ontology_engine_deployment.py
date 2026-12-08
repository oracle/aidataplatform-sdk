# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OntologyEngineDeployment(object):
    """
    Stored engine deployment for a publication, independent of the current engine publishing flag. Omitted from PublishedOntology when no successfully deployed runtime alias is available.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new OntologyEngineDeployment object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param alias_engine_id:
            The value to assign to the alias_engine_id property of this OntologyEngineDeployment.
        :type alias_engine_id: str

        """
        self.swagger_types = {
            'alias_engine_id': 'str'
        }
        self.attribute_map = {
            'alias_engine_id': 'aliasEngineId'
        }
        self._alias_engine_id = None

    @property
    def alias_engine_id(self):
        """
        **[Required]** Gets the alias_engine_id of this OntologyEngineDeployment.
        Runtime alias engine ID returned by the successful engine deployment.


        :return: The alias_engine_id of this OntologyEngineDeployment.
        :rtype: str
        """
        return self._alias_engine_id

    @alias_engine_id.setter
    def alias_engine_id(self, alias_engine_id):
        """
        Sets the alias_engine_id of this OntologyEngineDeployment.
        Runtime alias engine ID returned by the successful engine deployment.


        :param alias_engine_id: The alias_engine_id of this OntologyEngineDeployment.
        :type: str
        """
        self._alias_engine_id = alias_engine_id

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
