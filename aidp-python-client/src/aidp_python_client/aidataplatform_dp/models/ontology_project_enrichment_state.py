# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OntologyProjectEnrichmentState(object):
    """
    DFL enrichment state for the ontology project's schema.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new OntologyProjectEnrichmentState object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param taken_at_ms:
            The value to assign to the taken_at_ms property of this OntologyProjectEnrichmentState.
        :type taken_at_ms: int

        :param schema_id:
            The value to assign to the schema_id property of this OntologyProjectEnrichmentState.
        :type schema_id: str

        :param tables_count:
            The value to assign to the tables_count property of this OntologyProjectEnrichmentState.
        :type tables_count: int

        :param columns_count:
            The value to assign to the columns_count property of this OntologyProjectEnrichmentState.
        :type columns_count: int

        :param relationships_count:
            The value to assign to the relationships_count property of this OntologyProjectEnrichmentState.
        :type relationships_count: int

        :param terms_count:
            The value to assign to the terms_count property of this OntologyProjectEnrichmentState.
        :type terms_count: int

        :param contexts_count:
            The value to assign to the contexts_count property of this OntologyProjectEnrichmentState.
        :type contexts_count: int

        :param summaries_count:
            The value to assign to the summaries_count property of this OntologyProjectEnrichmentState.
        :type summaries_count: int

        :param examples_count:
            The value to assign to the examples_count property of this OntologyProjectEnrichmentState.
        :type examples_count: int

        :param documents_count:
            The value to assign to the documents_count property of this OntologyProjectEnrichmentState.
        :type documents_count: int

        :param doc_chunks_count:
            The value to assign to the doc_chunks_count property of this OntologyProjectEnrichmentState.
        :type doc_chunks_count: int

        :param watermarks:
            The value to assign to the watermarks property of this OntologyProjectEnrichmentState.
        :type watermarks: dict(str, int)

        :param catalog_watermark:
            The value to assign to the catalog_watermark property of this OntologyProjectEnrichmentState.
        :type catalog_watermark: dict(str, bool)

        :param has_warehouse_summary:
            The value to assign to the has_warehouse_summary property of this OntologyProjectEnrichmentState.
        :type has_warehouse_summary: bool

        :param success:
            The value to assign to the success property of this OntologyProjectEnrichmentState.
        :type success: bool

        :param error:
            The value to assign to the error property of this OntologyProjectEnrichmentState.
        :type error: str

        :param status_code:
            The value to assign to the status_code property of this OntologyProjectEnrichmentState.
        :type status_code: int

        :param content_type:
            The value to assign to the content_type property of this OntologyProjectEnrichmentState.
        :type content_type: str

        """
        self.swagger_types = {
            'taken_at_ms': 'int',
            'schema_id': 'str',
            'tables_count': 'int',
            'columns_count': 'int',
            'relationships_count': 'int',
            'terms_count': 'int',
            'contexts_count': 'int',
            'summaries_count': 'int',
            'examples_count': 'int',
            'documents_count': 'int',
            'doc_chunks_count': 'int',
            'watermarks': 'dict(str, int)',
            'catalog_watermark': 'dict(str, bool)',
            'has_warehouse_summary': 'bool',
            'success': 'bool',
            'error': 'str',
            'status_code': 'int',
            'content_type': 'str'
        }
        self.attribute_map = {
            'taken_at_ms': 'taken_at_ms',
            'schema_id': 'schema_id',
            'tables_count': 'tables_count',
            'columns_count': 'columns_count',
            'relationships_count': 'relationships_count',
            'terms_count': 'terms_count',
            'contexts_count': 'contexts_count',
            'summaries_count': 'summaries_count',
            'examples_count': 'examples_count',
            'documents_count': 'documents_count',
            'doc_chunks_count': 'doc_chunks_count',
            'watermarks': 'watermarks',
            'catalog_watermark': 'catalog_watermark',
            'has_warehouse_summary': 'has_warehouse_summary',
            'success': 'success',
            'error': 'error',
            'status_code': 'status_code',
            'content_type': 'content_type'
        }
        self._taken_at_ms = None
        self._schema_id = None
        self._tables_count = None
        self._columns_count = None
        self._relationships_count = None
        self._terms_count = None
        self._contexts_count = None
        self._summaries_count = None
        self._examples_count = None
        self._documents_count = None
        self._doc_chunks_count = None
        self._watermarks = None
        self._catalog_watermark = None
        self._has_warehouse_summary = None
        self._success = None
        self._error = None
        self._status_code = None
        self._content_type = None

    @property
    def taken_at_ms(self):
        """
        Gets the taken_at_ms of this OntologyProjectEnrichmentState.
        Timestamp when DFL captured this state, in epoch milliseconds.


        :return: The taken_at_ms of this OntologyProjectEnrichmentState.
        :rtype: int
        """
        return self._taken_at_ms

    @taken_at_ms.setter
    def taken_at_ms(self, taken_at_ms):
        """
        Sets the taken_at_ms of this OntologyProjectEnrichmentState.
        Timestamp when DFL captured this state, in epoch milliseconds.


        :param taken_at_ms: The taken_at_ms of this OntologyProjectEnrichmentState.
        :type: int
        """
        self._taken_at_ms = taken_at_ms

    @property
    def schema_id(self):
        """
        Gets the schema_id of this OntologyProjectEnrichmentState.
        DFL schema identifier.


        :return: The schema_id of this OntologyProjectEnrichmentState.
        :rtype: str
        """
        return self._schema_id

    @schema_id.setter
    def schema_id(self, schema_id):
        """
        Sets the schema_id of this OntologyProjectEnrichmentState.
        DFL schema identifier.


        :param schema_id: The schema_id of this OntologyProjectEnrichmentState.
        :type: str
        """
        self._schema_id = schema_id

    @property
    def tables_count(self):
        """
        Gets the tables_count of this OntologyProjectEnrichmentState.
        Number of tables in the enriched schema.


        :return: The tables_count of this OntologyProjectEnrichmentState.
        :rtype: int
        """
        return self._tables_count

    @tables_count.setter
    def tables_count(self, tables_count):
        """
        Sets the tables_count of this OntologyProjectEnrichmentState.
        Number of tables in the enriched schema.


        :param tables_count: The tables_count of this OntologyProjectEnrichmentState.
        :type: int
        """
        self._tables_count = tables_count

    @property
    def columns_count(self):
        """
        Gets the columns_count of this OntologyProjectEnrichmentState.
        Number of columns in the enriched schema.


        :return: The columns_count of this OntologyProjectEnrichmentState.
        :rtype: int
        """
        return self._columns_count

    @columns_count.setter
    def columns_count(self, columns_count):
        """
        Sets the columns_count of this OntologyProjectEnrichmentState.
        Number of columns in the enriched schema.


        :param columns_count: The columns_count of this OntologyProjectEnrichmentState.
        :type: int
        """
        self._columns_count = columns_count

    @property
    def relationships_count(self):
        """
        Gets the relationships_count of this OntologyProjectEnrichmentState.
        Number of relationships in the enriched schema.


        :return: The relationships_count of this OntologyProjectEnrichmentState.
        :rtype: int
        """
        return self._relationships_count

    @relationships_count.setter
    def relationships_count(self, relationships_count):
        """
        Sets the relationships_count of this OntologyProjectEnrichmentState.
        Number of relationships in the enriched schema.


        :param relationships_count: The relationships_count of this OntologyProjectEnrichmentState.
        :type: int
        """
        self._relationships_count = relationships_count

    @property
    def terms_count(self):
        """
        Gets the terms_count of this OntologyProjectEnrichmentState.
        Number of terms in the enriched schema.


        :return: The terms_count of this OntologyProjectEnrichmentState.
        :rtype: int
        """
        return self._terms_count

    @terms_count.setter
    def terms_count(self, terms_count):
        """
        Sets the terms_count of this OntologyProjectEnrichmentState.
        Number of terms in the enriched schema.


        :param terms_count: The terms_count of this OntologyProjectEnrichmentState.
        :type: int
        """
        self._terms_count = terms_count

    @property
    def contexts_count(self):
        """
        Gets the contexts_count of this OntologyProjectEnrichmentState.
        Number of contexts in the enriched schema.


        :return: The contexts_count of this OntologyProjectEnrichmentState.
        :rtype: int
        """
        return self._contexts_count

    @contexts_count.setter
    def contexts_count(self, contexts_count):
        """
        Sets the contexts_count of this OntologyProjectEnrichmentState.
        Number of contexts in the enriched schema.


        :param contexts_count: The contexts_count of this OntologyProjectEnrichmentState.
        :type: int
        """
        self._contexts_count = contexts_count

    @property
    def summaries_count(self):
        """
        Gets the summaries_count of this OntologyProjectEnrichmentState.
        Number of summaries in the enriched schema.


        :return: The summaries_count of this OntologyProjectEnrichmentState.
        :rtype: int
        """
        return self._summaries_count

    @summaries_count.setter
    def summaries_count(self, summaries_count):
        """
        Sets the summaries_count of this OntologyProjectEnrichmentState.
        Number of summaries in the enriched schema.


        :param summaries_count: The summaries_count of this OntologyProjectEnrichmentState.
        :type: int
        """
        self._summaries_count = summaries_count

    @property
    def examples_count(self):
        """
        Gets the examples_count of this OntologyProjectEnrichmentState.
        Number of examples in the enriched schema.


        :return: The examples_count of this OntologyProjectEnrichmentState.
        :rtype: int
        """
        return self._examples_count

    @examples_count.setter
    def examples_count(self, examples_count):
        """
        Sets the examples_count of this OntologyProjectEnrichmentState.
        Number of examples in the enriched schema.


        :param examples_count: The examples_count of this OntologyProjectEnrichmentState.
        :type: int
        """
        self._examples_count = examples_count

    @property
    def documents_count(self):
        """
        Gets the documents_count of this OntologyProjectEnrichmentState.
        Number of documents in the enriched schema.


        :return: The documents_count of this OntologyProjectEnrichmentState.
        :rtype: int
        """
        return self._documents_count

    @documents_count.setter
    def documents_count(self, documents_count):
        """
        Sets the documents_count of this OntologyProjectEnrichmentState.
        Number of documents in the enriched schema.


        :param documents_count: The documents_count of this OntologyProjectEnrichmentState.
        :type: int
        """
        self._documents_count = documents_count

    @property
    def doc_chunks_count(self):
        """
        Gets the doc_chunks_count of this OntologyProjectEnrichmentState.
        Number of document chunks in the enriched schema.


        :return: The doc_chunks_count of this OntologyProjectEnrichmentState.
        :rtype: int
        """
        return self._doc_chunks_count

    @doc_chunks_count.setter
    def doc_chunks_count(self, doc_chunks_count):
        """
        Sets the doc_chunks_count of this OntologyProjectEnrichmentState.
        Number of document chunks in the enriched schema.


        :param doc_chunks_count: The doc_chunks_count of this OntologyProjectEnrichmentState.
        :type: int
        """
        self._doc_chunks_count = doc_chunks_count

    @property
    def watermarks(self):
        """
        Gets the watermarks of this OntologyProjectEnrichmentState.
        DFL pipeline watermark values keyed by pipeline phase.


        :return: The watermarks of this OntologyProjectEnrichmentState.
        :rtype: dict(str, int)
        """
        return self._watermarks

    @watermarks.setter
    def watermarks(self, watermarks):
        """
        Sets the watermarks of this OntologyProjectEnrichmentState.
        DFL pipeline watermark values keyed by pipeline phase.


        :param watermarks: The watermarks of this OntologyProjectEnrichmentState.
        :type: dict(str, int)
        """
        self._watermarks = watermarks

    @property
    def catalog_watermark(self):
        """
        Gets the catalog_watermark of this OntologyProjectEnrichmentState.
        DFL catalog enrichment watermark values keyed by catalog phase.


        :return: The catalog_watermark of this OntologyProjectEnrichmentState.
        :rtype: dict(str, bool)
        """
        return self._catalog_watermark

    @catalog_watermark.setter
    def catalog_watermark(self, catalog_watermark):
        """
        Sets the catalog_watermark of this OntologyProjectEnrichmentState.
        DFL catalog enrichment watermark values keyed by catalog phase.


        :param catalog_watermark: The catalog_watermark of this OntologyProjectEnrichmentState.
        :type: dict(str, bool)
        """
        self._catalog_watermark = catalog_watermark

    @property
    def has_warehouse_summary(self):
        """
        Gets the has_warehouse_summary of this OntologyProjectEnrichmentState.
        Indicates whether a warehouse summary is available.


        :return: The has_warehouse_summary of this OntologyProjectEnrichmentState.
        :rtype: bool
        """
        return self._has_warehouse_summary

    @has_warehouse_summary.setter
    def has_warehouse_summary(self, has_warehouse_summary):
        """
        Sets the has_warehouse_summary of this OntologyProjectEnrichmentState.
        Indicates whether a warehouse summary is available.


        :param has_warehouse_summary: The has_warehouse_summary of this OntologyProjectEnrichmentState.
        :type: bool
        """
        self._has_warehouse_summary = has_warehouse_summary

    @property
    def success(self):
        """
        Gets the success of this OntologyProjectEnrichmentState.
        Indicates whether the downstream DFL call succeeded.


        :return: The success of this OntologyProjectEnrichmentState.
        :rtype: bool
        """
        return self._success

    @success.setter
    def success(self, success):
        """
        Sets the success of this OntologyProjectEnrichmentState.
        Indicates whether the downstream DFL call succeeded.


        :param success: The success of this OntologyProjectEnrichmentState.
        :type: bool
        """
        self._success = success

    @property
    def error(self):
        """
        Gets the error of this OntologyProjectEnrichmentState.
        Downstream error message when the call fails.


        :return: The error of this OntologyProjectEnrichmentState.
        :rtype: str
        """
        return self._error

    @error.setter
    def error(self, error):
        """
        Sets the error of this OntologyProjectEnrichmentState.
        Downstream error message when the call fails.


        :param error: The error of this OntologyProjectEnrichmentState.
        :type: str
        """
        self._error = error

    @property
    def status_code(self):
        """
        Gets the status_code of this OntologyProjectEnrichmentState.
        Downstream HTTP status code.


        :return: The status_code of this OntologyProjectEnrichmentState.
        :rtype: int
        """
        return self._status_code

    @status_code.setter
    def status_code(self, status_code):
        """
        Sets the status_code of this OntologyProjectEnrichmentState.
        Downstream HTTP status code.


        :param status_code: The status_code of this OntologyProjectEnrichmentState.
        :type: int
        """
        self._status_code = status_code

    @property
    def content_type(self):
        """
        Gets the content_type of this OntologyProjectEnrichmentState.
        Content type of the downstream response.


        :return: The content_type of this OntologyProjectEnrichmentState.
        :rtype: str
        """
        return self._content_type

    @content_type.setter
    def content_type(self, content_type):
        """
        Sets the content_type of this OntologyProjectEnrichmentState.
        Content type of the downstream response.


        :param content_type: The content_type of this OntologyProjectEnrichmentState.
        :type: str
        """
        self._content_type = content_type

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
