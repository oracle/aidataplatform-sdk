# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OntologyProjectBusinessGlossaryEntry(object):
    """
    One configured business glossary entry.
    """

    #: A constant which can be used with the kind property of a OntologyProjectBusinessGlossaryEntry.
    #: This constant has a value of "KNOWLEDGE_BASE"
    KIND_KNOWLEDGE_BASE = "KNOWLEDGE_BASE"

    #: A constant which can be used with the kind property of a OntologyProjectBusinessGlossaryEntry.
    #: This constant has a value of "FILE"
    KIND_FILE = "FILE"

    def __init__(self, **kwargs):
        """
        Initializes a new OntologyProjectBusinessGlossaryEntry object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param kind:
            The value to assign to the kind property of this OntologyProjectBusinessGlossaryEntry.
            Allowed values for this property are: "KNOWLEDGE_BASE", "FILE"
        :type kind: str

        :param config:
            The value to assign to the config property of this OntologyProjectBusinessGlossaryEntry.
        :type config: object

        """
        self.swagger_types = {
            'kind': 'str',
            'config': 'object'
        }
        self.attribute_map = {
            'kind': 'kind',
            'config': 'config'
        }
        self._kind = None
        self._config = None

    @property
    def kind(self):
        """
        **[Required]** Gets the kind of this OntologyProjectBusinessGlossaryEntry.
        Type of business glossary entry.

        Allowed values for this property are: "KNOWLEDGE_BASE", "FILE"


        :return: The kind of this OntologyProjectBusinessGlossaryEntry.
        :rtype: str
        """
        return self._kind

    @kind.setter
    def kind(self, kind):
        """
        Sets the kind of this OntologyProjectBusinessGlossaryEntry.
        Type of business glossary entry.


        :param kind: The kind of this OntologyProjectBusinessGlossaryEntry.
        :type: str
        """
        allowed_values = ["KNOWLEDGE_BASE", "FILE"]
        if not value_allowed_none_or_none_sentinel(kind, allowed_values):
            raise ValueError(
                f"Invalid value for `kind`, must be None or one of {allowed_values}"
            )
        self._kind = kind

    @property
    def config(self):
        """
        **[Required]** Gets the config of this OntologyProjectBusinessGlossaryEntry.
        Kind-specific configuration. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// entries. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.


        :return: The config of this OntologyProjectBusinessGlossaryEntry.
        :rtype: object
        """
        return self._config

    @config.setter
    def config(self, config):
        """
        Sets the config of this OntologyProjectBusinessGlossaryEntry.
        Kind-specific configuration. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// entries. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.


        :param config: The config of this OntologyProjectBusinessGlossaryEntry.
        :type: object
        """
        self._config = config

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
