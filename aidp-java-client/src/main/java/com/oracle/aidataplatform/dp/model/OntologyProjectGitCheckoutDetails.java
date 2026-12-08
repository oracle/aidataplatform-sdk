// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Clones a new, dedicated Git working copy for a project created with copyFromProjectId.
* OMS reserves {@code .ontologies/<key>} for the caller and clones the repository into
* {@code .ontologies/<key>/repo} through the existing Git folder API; the project folder is
* {@code .ontologies/<key>/repo/<key>}. gitRepositoryKey and gitFolderPath are derived, so omit them.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyProjectGitCheckoutDetails.Builder.class)

public final class OntologyProjectGitCheckoutDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"gitRepositoryUrl", "branchName", "credentialKey", "gitProviderKey"})
    public OntologyProjectGitCheckoutDetails(String gitRepositoryUrl, String branchName, String credentialKey, String gitProviderKey) {
        super();
        this.gitRepositoryUrl = gitRepositoryUrl;
        this.branchName = branchName;
        this.credentialKey = credentialKey;
        this.gitProviderKey = gitProviderKey;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Git repository URL to clone.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("gitRepositoryUrl")
private String gitRepositoryUrl;

        /**
         * Git repository URL to clone.
         * @param gitRepositoryUrl the value to set
         * @return this builder
         **/
        

public Builder gitRepositoryUrl(String gitRepositoryUrl) {
    this.gitRepositoryUrl = gitRepositoryUrl;
    return this;
}
            /**
     * Existing branch to clone; the new gitBranchName is created from its HEAD.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("branchName")
private String branchName;

        /**
         * Existing branch to clone; the new gitBranchName is created from its HEAD.
         * @param branchName the value to set
         * @return this builder
         **/
        

public Builder branchName(String branchName) {
    this.branchName = branchName;
    return this;
}
            /**
     * Key of the caller's stored Git credential used for the clone.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("credentialKey")
private String credentialKey;

        /**
         * Key of the caller's stored Git credential used for the clone.
         * @param credentialKey the value to set
         * @return this builder
         **/
        

public Builder credentialKey(String credentialKey) {
    this.credentialKey = credentialKey;
    return this;
}
            /**
     * Git provider key; defaults to the Git folder API default.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("gitProviderKey")
private String gitProviderKey;

        /**
         * Git provider key; defaults to the Git folder API default.
         * @param gitProviderKey the value to set
         * @return this builder
         **/
        

public Builder gitProviderKey(String gitProviderKey) {
    this.gitProviderKey = gitProviderKey;
    return this;
}


        public OntologyProjectGitCheckoutDetails build() {
            OntologyProjectGitCheckoutDetails model = new OntologyProjectGitCheckoutDetails(this.gitRepositoryUrl
                , this.branchName
                , this.credentialKey
                , this.gitProviderKey);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyProjectGitCheckoutDetails model) {
                this.gitRepositoryUrl(model.getGitRepositoryUrl());
    this.branchName(model.getBranchName());
    this.credentialKey(model.getCredentialKey());
    this.gitProviderKey(model.getGitProviderKey());
return this;
        }
    }

    /**
     * Create a new builder.
     */
    public static Builder builder() {
        return new Builder();
    }


    public Builder toBuilder() {
        return new Builder().copy(this);
    }

    


        /**
     * Git repository URL to clone.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("gitRepositoryUrl")
    private final String gitRepositoryUrl;

        /**
     * Git repository URL to clone.
     * @return the value
     **/
    
    public String getGitRepositoryUrl() {
        return gitRepositoryUrl;
    }


        /**
     * Existing branch to clone; the new gitBranchName is created from its HEAD.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("branchName")
    private final String branchName;

        /**
     * Existing branch to clone; the new gitBranchName is created from its HEAD.
     * @return the value
     **/
    
    public String getBranchName() {
        return branchName;
    }


        /**
     * Key of the caller's stored Git credential used for the clone.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("credentialKey")
    private final String credentialKey;

        /**
     * Key of the caller's stored Git credential used for the clone.
     * @return the value
     **/
    
    public String getCredentialKey() {
        return credentialKey;
    }


        /**
     * Git provider key; defaults to the Git folder API default.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("gitProviderKey")
    private final String gitProviderKey;

        /**
     * Git provider key; defaults to the Git folder API default.
     * @return the value
     **/
    
    public String getGitProviderKey() {
        return gitProviderKey;
    }

    @Override
    public String toString() {
        return this.toString(true);
    }

    /**
     * Return a string representation of the object.
     * @param includeByteArrayContents true to include the full contents of byte arrays
     * @return string representation
     */
    public String toString(boolean includeByteArrayContents) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("OntologyProjectGitCheckoutDetails(");
        sb.append("gitRepositoryUrl=").append(String.valueOf(this.gitRepositoryUrl));
        sb.append(", branchName=").append(String.valueOf(this.branchName));
        sb.append(", credentialKey=").append(String.valueOf(this.credentialKey));
        sb.append(", gitProviderKey=").append(String.valueOf(this.gitProviderKey));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OntologyProjectGitCheckoutDetails)) {
            return false;
        }

        OntologyProjectGitCheckoutDetails other = (OntologyProjectGitCheckoutDetails) o;
        return java.util.Objects.equals(this.gitRepositoryUrl, other.gitRepositoryUrl) &&
            java.util.Objects.equals(this.branchName, other.branchName) &&
            java.util.Objects.equals(this.credentialKey, other.credentialKey) &&
            java.util.Objects.equals(this.gitProviderKey, other.gitProviderKey);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.gitRepositoryUrl == null ? 43 : this.gitRepositoryUrl.hashCode());
        result = (result * PRIME) + (this.branchName == null ? 43 : this.branchName.hashCode());
        result = (result * PRIME) + (this.credentialKey == null ? 43 : this.credentialKey.hashCode());
        result = (result * PRIME) + (this.gitProviderKey == null ? 43 : this.gitProviderKey.hashCode());
        return result;
    }


}
