# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OntologyAssistantToolCallDetails(object):
    """
    A bounded ontology read or scratch preview using the authenticated editor caller.
    """

    #: A constant which can be used with the name property of a OntologyAssistantToolCallDetails.
    #: This constant has a value of "get_ontology_context"
    NAME_GET_ONTOLOGY_CONTEXT = "get_ontology_context"

    #: A constant which can be used with the name property of a OntologyAssistantToolCallDetails.
    #: This constant has a value of "search_entities"
    NAME_SEARCH_ENTITIES = "search_entities"

    #: A constant which can be used with the name property of a OntologyAssistantToolCallDetails.
    #: This constant has a value of "inspect_entity"
    NAME_INSPECT_ENTITY = "inspect_entity"

    #: A constant which can be used with the name property of a OntologyAssistantToolCallDetails.
    #: This constant has a value of "query_ontology"
    NAME_QUERY_ONTOLOGY = "query_ontology"

    #: A constant which can be used with the name property of a OntologyAssistantToolCallDetails.
    #: This constant has a value of "analyze_ontology"
    NAME_ANALYZE_ONTOLOGY = "analyze_ontology"

    #: A constant which can be used with the name property of a OntologyAssistantToolCallDetails.
    #: This constant has a value of "prepare_changes"
    NAME_PREPARE_CHANGES = "prepare_changes"

    def __init__(self, **kwargs):
        """
        Initializes a new OntologyAssistantToolCallDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param name:
            The value to assign to the name property of this OntologyAssistantToolCallDetails.
            Allowed values for this property are: "get_ontology_context", "search_entities", "inspect_entity", "query_ontology", "analyze_ontology", "prepare_changes"
        :type name: str

        :param arguments:
            The value to assign to the arguments property of this OntologyAssistantToolCallDetails.
        :type arguments: object

        :param expected_revision:
            The value to assign to the expected_revision property of this OntologyAssistantToolCallDetails.
        :type expected_revision: str

        """
        self.swagger_types = {
            'name': 'str',
            'arguments': 'object',
            'expected_revision': 'str'
        }
        self.attribute_map = {
            'name': 'name',
            'arguments': 'arguments',
            'expected_revision': 'expectedRevision'
        }
        self._name = None
        self._arguments = None
        self._expected_revision = None

    @property
    def name(self):
        """
        **[Required]** Gets the name of this OntologyAssistantToolCallDetails.
        Exact tool name from the OMS catalog.

        Allowed values for this property are: "get_ontology_context", "search_entities", "inspect_entity", "query_ontology", "analyze_ontology", "prepare_changes"


        :return: The name of this OntologyAssistantToolCallDetails.
        :rtype: str
        """
        return self._name

    @name.setter
    def name(self, name):
        """
        Sets the name of this OntologyAssistantToolCallDetails.
        Exact tool name from the OMS catalog.


        :param name: The name of this OntologyAssistantToolCallDetails.
        :type: str
        """
        allowed_values = ["get_ontology_context", "search_entities", "inspect_entity", "query_ontology", "analyze_ontology", "prepare_changes"]
        if not value_allowed_none_or_none_sentinel(name, allowed_values):
            raise ValueError(
                f"Invalid value for `name`, must be None or one of {allowed_values}"
            )
        self._name = name

    @property
    def arguments(self):
        """
        Gets the arguments of this OntologyAssistantToolCallDetails.
        Tool arguments conforming to the catalog inputSchema. No identity or project overrides.


        :return: The arguments of this OntologyAssistantToolCallDetails.
        :rtype: object
        """
        return self._arguments

    @arguments.setter
    def arguments(self, arguments):
        """
        Sets the arguments of this OntologyAssistantToolCallDetails.
        Tool arguments conforming to the catalog inputSchema. No identity or project overrides.


        :param arguments: The arguments of this OntologyAssistantToolCallDetails.
        :type: object
        """
        self._arguments = arguments

    @property
    def expected_revision(self):
        """
        Gets the expected_revision of this OntologyAssistantToolCallDetails.
        Required except when starting context. Pinned by the editor outside model arguments.


        :return: The expected_revision of this OntologyAssistantToolCallDetails.
        :rtype: str
        """
        return self._expected_revision

    @expected_revision.setter
    def expected_revision(self, expected_revision):
        """
        Sets the expected_revision of this OntologyAssistantToolCallDetails.
        Required except when starting context. Pinned by the editor outside model arguments.


        :param expected_revision: The expected_revision of this OntologyAssistantToolCallDetails.
        :type: str
        """
        self._expected_revision = expected_revision

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
