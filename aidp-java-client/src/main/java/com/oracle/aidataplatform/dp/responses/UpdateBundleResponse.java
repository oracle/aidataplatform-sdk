// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.responses;

import com.oracle.aidataplatform.dp.model.*;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public class UpdateBundleResponse extends com.oracle.bmc.responses.BmcResponse {
    /**
     * Unique Oracle-assigned ID for the request. If you need to contact Oracle about a particular request, please provide the request ID.
     */
    private String opcRequestId;

    /**
     * Unique Oracle-assigned ID for the request. If you need to contact Oracle about a particular request, please provide the request ID.
     * @return the value
     */
    public String getOpcRequestId() {
        return opcRequestId;
    }
    
    /**
     * Opaque response tag. Bundle APIs do not accept If-Match, and this tag does not version edits to package files.
     */
    private String etag;

    /**
     * Opaque response tag. Bundle APIs do not accept If-Match, and this tag does not version edits to package files.
     * @return the value
     */
    public String getEtag() {
        return etag;
    }
    
    /**
     * The returned {@code Bundle} instance.
     */
    private com.oracle.aidataplatform.dp.model.Bundle bundle;

    /**
     * The returned {@code Bundle} instance.
     * @return the value
     */
    public com.oracle.aidataplatform.dp.model.Bundle getBundle() {
        return bundle;
    }


    @java.beans.ConstructorProperties({"__httpStatusCode__", "headers", "opcRequestId", "etag", "bundle"})
    private UpdateBundleResponse(int __httpStatusCode__,  java.util.Map<String, java.util.List<String>> headers, String opcRequestId, String etag, com.oracle.aidataplatform.dp.model.Bundle bundle) {
        super(__httpStatusCode__, headers);
        this.opcRequestId = opcRequestId;
        this.etag = etag;
        this.bundle = bundle;

    }

    public static class Builder implements com.oracle.bmc.responses.BmcResponse.Builder<UpdateBundleResponse> {
        private int __httpStatusCode__;

        @Override
        public Builder __httpStatusCode__(int __httpStatusCode__) {
            this.__httpStatusCode__ = __httpStatusCode__;
            return this;
        }

        private java.util.Map<String, java.util.List<String>> headers;

        @Override
        public Builder headers(java.util.Map<String, java.util.List<String>> headers) {
            this.headers = headers;
            return this;
        }

        /**
         * Unique Oracle-assigned ID for the request. If you need to contact Oracle about a particular request, please provide the request ID.
         */
        private String opcRequestId;

        /**
         * Unique Oracle-assigned ID for the request. If you need to contact Oracle about a particular request, please provide the request ID.
         * @param opcRequestId the value to set
         * @return this builder
         */
        public Builder opcRequestId(String opcRequestId) {
            this.opcRequestId = opcRequestId;
            return this;
        }

        /**
         * Opaque response tag. Bundle APIs do not accept If-Match, and this tag does not version edits to package files.
         */
        private String etag;

        /**
         * Opaque response tag. Bundle APIs do not accept If-Match, and this tag does not version edits to package files.
         * @param etag the value to set
         * @return this builder
         */
        public Builder etag(String etag) {
            this.etag = etag;
            return this;
        }

        /**
         * The returned {@code Bundle} instance.
         */
        private com.oracle.aidataplatform.dp.model.Bundle bundle;

        /**
         * The returned {@code Bundle} instance.
         * @param bundle the value to set
         * @return this builder
         */
        public Builder bundle(com.oracle.aidataplatform.dp.model.Bundle bundle) {
            this.bundle = bundle;
            return this;
        }

        /**
         * Copy method to populate the builder with values from the given instance.
         * @return this builder instance
         */
        @Override
        public Builder copy(UpdateBundleResponse o) {
            __httpStatusCode__(o.get__httpStatusCode__());
            headers(o.getHeaders());
            opcRequestId(o.getOpcRequestId());etag(o.getEtag());
            bundle(o.getBundle());
            
            return this;
        }

        /**
         * Build the response object.
         * @return the response object
         */
        @Override
        public UpdateBundleResponse build() {
            return new UpdateBundleResponse(__httpStatusCode__, headers, opcRequestId, etag, bundle);
        }
    }

    /**
     * Return a new builder for this response object.
     * @return builder for the response object
     */
    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("(");
        sb.append("super=").append(super.toString());
        sb.append(",opcRequestId=").append(String.valueOf(opcRequestId));
        sb.append(",etag=").append(String.valueOf(etag));
        sb.append(",bundle=").append(String.valueOf(bundle));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateBundleResponse)) {
            return false;
        }

        UpdateBundleResponse other = (UpdateBundleResponse) o;
        return super.equals(o)
            && java.util.Objects.equals(this.opcRequestId, other.opcRequestId)
            && java.util.Objects.equals(this.etag, other.etag)
            && java.util.Objects.equals(this.bundle, other.bundle);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        result = (result * PRIME) + (this.etag == null ? 43 : this.etag.hashCode());
        result = (result * PRIME) + (this.bundle == null ? 43 : this.bundle.hashCode());
        return result;
    }
}