# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class RemoveOntologyProjectSourceFileDetails(object):
    """
    File source to remove from an ontology project.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new RemoveOntologyProjectSourceFileDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param file_name:
            The value to assign to the file_name property of this RemoveOntologyProjectSourceFileDetails.
        :type file_name: str

        """
        self.swagger_types = {
            'file_name': 'str'
        }
        self.attribute_map = {
            'file_name': 'fileName'
        }
        self._file_name = None

    @property
    def file_name(self):
        """
        **[Required]** Gets the file_name of this RemoveOntologyProjectSourceFileDetails.
        Uploaded file name matching the registered FILE source config.key.


        :return: The file_name of this RemoveOntologyProjectSourceFileDetails.
        :rtype: str
        """
        return self._file_name

    @file_name.setter
    def file_name(self, file_name):
        """
        Sets the file_name of this RemoveOntologyProjectSourceFileDetails.
        Uploaded file name matching the registered FILE source config.key.


        :param file_name: The file_name of this RemoveOntologyProjectSourceFileDetails.
        :type: str
        """
        self._file_name = file_name

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
