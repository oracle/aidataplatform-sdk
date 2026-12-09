# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OntologyEntityCollection(object):
    """
    A page of structured glossary terms and its source revision.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new OntologyEntityCollection object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param next_page:
            The value to assign to the next_page property of this OntologyEntityCollection.
        :type next_page: str

        :param context:
            The value to assign to the context property of this OntologyEntityCollection.
        :type context: object

        :param revision:
            The value to assign to the revision property of this OntologyEntityCollection.
        :type revision: str

        :param items:
            The value to assign to the items property of this OntologyEntityCollection.
        :type items: list[oci.aidataplatform_dp.models.OntologyEntity]

        """
        self.swagger_types = {
            'next_page': 'str',
            'context': 'object',
            'revision': 'str',
            'items': 'list[OntologyEntity]'
        }
        self.attribute_map = {
            'next_page': 'nextPage',
            'context': 'context',
            'revision': 'revision',
            'items': 'items'
        }
        self._next_page = None
        self._context = None
        self._revision = None
        self._items = None

    @property
    def next_page(self):
        """
        Gets the next_page of this OntologyEntityCollection.
        Opaque continuation token. Absent on the final page. Never infer completion from item count.


        :return: The next_page of this OntologyEntityCollection.
        :rtype: str
        """
        return self._next_page

    @next_page.setter
    def next_page(self, next_page):
        """
        Sets the next_page of this OntologyEntityCollection.
        Opaque continuation token. Absent on the final page. Never infer completion from item count.


        :param next_page: The next_page of this OntologyEntityCollection.
        :type: str
        """
        self._next_page = next_page

    @property
    def context(self):
        """
        Gets the context of this OntologyEntityCollection.
        Glossary authoring context. Contains prefixes (prefix-to-namespace map) and schemes (array of iri, label, namespaces and languages). Empty or multiple namespace/language candidates require explicit authoring choices; namespace is never derived by stripping the scheme identifier.


        :return: The context of this OntologyEntityCollection.
        :rtype: object
        """
        return self._context

    @context.setter
    def context(self, context):
        """
        Sets the context of this OntologyEntityCollection.
        Glossary authoring context. Contains prefixes (prefix-to-namespace map) and schemes (array of iri, label, namespaces and languages). Empty or multiple namespace/language candidates require explicit authoring choices; namespace is never derived by stripping the scheme identifier.


        :param context: The context of this OntologyEntityCollection.
        :type: object
        """
        self._context = context

    @property
    def revision(self):
        """
        **[Required]** Gets the revision of this OntologyEntityCollection.

        :return: The revision of this OntologyEntityCollection.
        :rtype: str
        """
        return self._revision

    @revision.setter
    def revision(self, revision):
        """
        Sets the revision of this OntologyEntityCollection.

        :param revision: The revision of this OntologyEntityCollection.
        :type: str
        """
        self._revision = revision

    @property
    def items(self):
        """
        **[Required]** Gets the items of this OntologyEntityCollection.

        :return: The items of this OntologyEntityCollection.
        :rtype: list[oci.aidataplatform_dp.models.OntologyEntity]
        """
        return self._items

    @items.setter
    def items(self, items):
        """
        Sets the items of this OntologyEntityCollection.

        :param items: The items of this OntologyEntityCollection.
        :type: list[oci.aidataplatform_dp.models.OntologyEntity]
        """
        self._items = items

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
