# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OntologyProjectSource(object):
    """
    One configured ontology project source.
    """

    #: A constant which can be used with the kind property of a OntologyProjectSource.
    #: This constant has a value of "CATALOG_TABLE"
    KIND_CATALOG_TABLE = "CATALOG_TABLE"

    #: A constant which can be used with the kind property of a OntologyProjectSource.
    #: This constant has a value of "CATALOG_VOLUME"
    KIND_CATALOG_VOLUME = "CATALOG_VOLUME"

    #: A constant which can be used with the kind property of a OntologyProjectSource.
    #: This constant has a value of "KNOWLEDGE_BASE"
    KIND_KNOWLEDGE_BASE = "KNOWLEDGE_BASE"

    #: A constant which can be used with the kind property of a OntologyProjectSource.
    #: This constant has a value of "OAC_CATALOG"
    KIND_OAC_CATALOG = "OAC_CATALOG"

    #: A constant which can be used with the kind property of a OntologyProjectSource.
    #: This constant has a value of "FILE"
    KIND_FILE = "FILE"

    #: A constant which can be used with the kind property of a OntologyProjectSource.
    #: This constant has a value of "KB_AI_ENRICHMENT"
    KIND_KB_AI_ENRICHMENT = "KB_AI_ENRICHMENT"

    #: A constant which can be used with the kind property of a OntologyProjectSource.
    #: This constant has a value of "SPARK_COMPUTE"
    KIND_SPARK_COMPUTE = "SPARK_COMPUTE"

    def __init__(self, **kwargs):
        """
        Initializes a new OntologyProjectSource object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param kind:
            The value to assign to the kind property of this OntologyProjectSource.
            Allowed values for this property are: "CATALOG_TABLE", "CATALOG_VOLUME", "KNOWLEDGE_BASE", "OAC_CATALOG", "FILE", "KB_AI_ENRICHMENT", "SPARK_COMPUTE"
        :type kind: str

        :param config:
            The value to assign to the config property of this OntologyProjectSource.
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
        **[Required]** Gets the kind of this OntologyProjectSource.
        Type of project source.

        Allowed values for this property are: "CATALOG_TABLE", "CATALOG_VOLUME", "KNOWLEDGE_BASE", "OAC_CATALOG", "FILE", "KB_AI_ENRICHMENT", "SPARK_COMPUTE"


        :return: The kind of this OntologyProjectSource.
        :rtype: str
        """
        return self._kind

    @kind.setter
    def kind(self, kind):
        """
        Sets the kind of this OntologyProjectSource.
        Type of project source.


        :param kind: The kind of this OntologyProjectSource.
        :type: str
        """
        allowed_values = ["CATALOG_TABLE", "CATALOG_VOLUME", "KNOWLEDGE_BASE", "OAC_CATALOG", "FILE", "KB_AI_ENRICHMENT", "SPARK_COMPUTE"]
        if not value_allowed_none_or_none_sentinel(kind, allowed_values):
            raise ValueError(
                f"Invalid value for `kind`, must be None or one of {allowed_values}"
            )
        self._kind = kind

    @property
    def config(self):
        """
        **[Required]** Gets the config of this OntologyProjectSource.
        Kind-specific configuration. KB_AI_ENRICHMENT configures project-wide KB AI processing; it is not a data source. When KNOWLEDGE_BASE sources are present, initial and repeat enrichment apply its credential before KB registration and submission. Compartment and staging settings are applied together only when both are supplied, using vision, document, media and speech services. Failed settings calls stop enrichment. Saving the source document does not call DFL. At most one entry is allowed per project. config.key is a required nonblank AI credential reference (plain or credstore:-qualified, with a nonempty key); compartmentOcid and stagingBucketUri are optional nonblank strings. Other config fields are rejected. It does not count as a usable enrichment or discovery source. SPARK_COMPUTE sets the Spark cluster used for enrichment; config.key is the cluster id. It is not a data source. CATALOG_TABLE requires key (the DFL catalog) and a nonempty selection.include array with schema.table or schema.* entries; each entry becomes one DFL enrichment table, with * passed as the table wildcard. For enrichment, selection.exclude, selection.limit, profiling, and catalogType are ignored. CATALOG_VOLUME requires key (a volume key); optional mode is BUILD_FROM_SCRATCH (default), ENRICH, or DISCOVER, and optional selection.include and selection.exclude contain volume-relative paths or globs. Saving this source does not start discovery or enrichment. OAC_CATALOG requires key and a nonempty selection.include array with subjectArea.table or subjectArea.* entries. OMS uses the agent id as the DFL enrichment catalog and ignores key, selection.exclude, and selection.limit for enrichment. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// sources. OMS registers the source with DFL using a 300 second polling interval and passes its source id to enrichment. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.


        :return: The config of this OntologyProjectSource.
        :rtype: object
        """
        return self._config

    @config.setter
    def config(self, config):
        """
        Sets the config of this OntologyProjectSource.
        Kind-specific configuration. KB_AI_ENRICHMENT configures project-wide KB AI processing; it is not a data source. When KNOWLEDGE_BASE sources are present, initial and repeat enrichment apply its credential before KB registration and submission. Compartment and staging settings are applied together only when both are supplied, using vision, document, media and speech services. Failed settings calls stop enrichment. Saving the source document does not call DFL. At most one entry is allowed per project. config.key is a required nonblank AI credential reference (plain or credstore:-qualified, with a nonempty key); compartmentOcid and stagingBucketUri are optional nonblank strings. Other config fields are rejected. It does not count as a usable enrichment or discovery source. SPARK_COMPUTE sets the Spark cluster used for enrichment; config.key is the cluster id. It is not a data source. CATALOG_TABLE requires key (the DFL catalog) and a nonempty selection.include array with schema.table or schema.* entries; each entry becomes one DFL enrichment table, with * passed as the table wildcard. For enrichment, selection.exclude, selection.limit, profiling, and catalogType are ignored. CATALOG_VOLUME requires key (a volume key); optional mode is BUILD_FROM_SCRATCH (default), ENRICH, or DISCOVER, and optional selection.include and selection.exclude contain volume-relative paths or globs. Saving this source does not start discovery or enrichment. OAC_CATALOG requires key and a nonempty selection.include array with subjectArea.table or subjectArea.* entries. OMS uses the agent id as the DFL enrichment catalog and ignores key, selection.exclude, and selection.limit for enrichment. KNOWLEDGE_BASE requires key as an oci:// or gs:// bucket URI, optional selection.include and selection.exclude object globs, and credentials for gs:// sources. OMS registers the source with DFL using a 300 second polling interval and passes its source id to enrichment. FILE entries are managed by the file actions and expose key (the uploaded file name), contentType, and sizeInBytes. Submitted FILE entries in metadata PUT are ignored and registered FILE entries are retained.


        :param config: The config of this OntologyProjectSource.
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
