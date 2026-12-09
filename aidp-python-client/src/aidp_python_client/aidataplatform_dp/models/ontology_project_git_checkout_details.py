# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class OntologyProjectGitCheckoutDetails(object):
    """
    Clones a new, dedicated Git working copy for a project created with copyFromProjectId.
    OMS reserves `.ontologies/<key>` for the caller and clones the repository into
    `.ontologies/<key>/repo` through the existing Git folder API; the project folder is
    `.ontologies/<key>/repo/<key>`. gitRepositoryKey and gitFolderPath are derived, so omit them.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new OntologyProjectGitCheckoutDetails object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param git_repository_url:
            The value to assign to the git_repository_url property of this OntologyProjectGitCheckoutDetails.
        :type git_repository_url: str

        :param branch_name:
            The value to assign to the branch_name property of this OntologyProjectGitCheckoutDetails.
        :type branch_name: str

        :param credential_key:
            The value to assign to the credential_key property of this OntologyProjectGitCheckoutDetails.
        :type credential_key: str

        :param git_provider_key:
            The value to assign to the git_provider_key property of this OntologyProjectGitCheckoutDetails.
        :type git_provider_key: str

        """
        self.swagger_types = {
            'git_repository_url': 'str',
            'branch_name': 'str',
            'credential_key': 'str',
            'git_provider_key': 'str'
        }
        self.attribute_map = {
            'git_repository_url': 'gitRepositoryUrl',
            'branch_name': 'branchName',
            'credential_key': 'credentialKey',
            'git_provider_key': 'gitProviderKey'
        }
        self._git_repository_url = None
        self._branch_name = None
        self._credential_key = None
        self._git_provider_key = None

    @property
    def git_repository_url(self):
        """
        **[Required]** Gets the git_repository_url of this OntologyProjectGitCheckoutDetails.
        Git repository URL to clone.


        :return: The git_repository_url of this OntologyProjectGitCheckoutDetails.
        :rtype: str
        """
        return self._git_repository_url

    @git_repository_url.setter
    def git_repository_url(self, git_repository_url):
        """
        Sets the git_repository_url of this OntologyProjectGitCheckoutDetails.
        Git repository URL to clone.


        :param git_repository_url: The git_repository_url of this OntologyProjectGitCheckoutDetails.
        :type: str
        """
        self._git_repository_url = git_repository_url

    @property
    def branch_name(self):
        """
        **[Required]** Gets the branch_name of this OntologyProjectGitCheckoutDetails.
        Existing branch to clone; the new gitBranchName is created from its HEAD.


        :return: The branch_name of this OntologyProjectGitCheckoutDetails.
        :rtype: str
        """
        return self._branch_name

    @branch_name.setter
    def branch_name(self, branch_name):
        """
        Sets the branch_name of this OntologyProjectGitCheckoutDetails.
        Existing branch to clone; the new gitBranchName is created from its HEAD.


        :param branch_name: The branch_name of this OntologyProjectGitCheckoutDetails.
        :type: str
        """
        self._branch_name = branch_name

    @property
    def credential_key(self):
        """
        **[Required]** Gets the credential_key of this OntologyProjectGitCheckoutDetails.
        Key of the caller's stored Git credential used for the clone.


        :return: The credential_key of this OntologyProjectGitCheckoutDetails.
        :rtype: str
        """
        return self._credential_key

    @credential_key.setter
    def credential_key(self, credential_key):
        """
        Sets the credential_key of this OntologyProjectGitCheckoutDetails.
        Key of the caller's stored Git credential used for the clone.


        :param credential_key: The credential_key of this OntologyProjectGitCheckoutDetails.
        :type: str
        """
        self._credential_key = credential_key

    @property
    def git_provider_key(self):
        """
        Gets the git_provider_key of this OntologyProjectGitCheckoutDetails.
        Git provider key; defaults to the Git folder API default.


        :return: The git_provider_key of this OntologyProjectGitCheckoutDetails.
        :rtype: str
        """
        return self._git_provider_key

    @git_provider_key.setter
    def git_provider_key(self, git_provider_key):
        """
        Sets the git_provider_key of this OntologyProjectGitCheckoutDetails.
        Git provider key; defaults to the Git folder API default.


        :param git_provider_key: The git_provider_key of this OntologyProjectGitCheckoutDetails.
        :type: str
        """
        self._git_provider_key = git_provider_key

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
