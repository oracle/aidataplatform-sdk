// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.responses;

import com.oracle.aidataplatform.dp.model.*;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
public class DownloadFileWithParByPathResponse extends com.oracle.bmc.responses.BmcResponse {
    /**
     * URL for the uploaded volume file.
     */
    private String location;

    /**
     * URL for the uploaded volume file.
     * @return the value
     */
    public String getLocation() {
        return location;
    }
    
    /**
     * Same as location.
     */
    private String contentLocation;

    /**
     * Same as location.
     * @return the value
     */
    public String getContentLocation() {
        return contentLocation;
    }
    
    /**
     * For optimistic concurrency control. See {@code if-match}.
* 
     */
    private String etag;

    /**
     * For optimistic concurrency control. See {@code if-match}.
* 
     * @return the value
     */
    public String getEtag() {
        return etag;
    }
    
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
     * The returned {@code DownloadFileWithParResult} instance.
     */
    private com.oracle.aidataplatform.dp.model.DownloadFileWithParResult downloadFileWithParResult;

    /**
     * The returned {@code DownloadFileWithParResult} instance.
     * @return the value
     */
    public com.oracle.aidataplatform.dp.model.DownloadFileWithParResult getDownloadFileWithParResult() {
        return downloadFileWithParResult;
    }


    @java.beans.ConstructorProperties({"__httpStatusCode__", "headers", "location", "contentLocation", "etag", "opcRequestId", "downloadFileWithParResult"})
    private DownloadFileWithParByPathResponse(int __httpStatusCode__,  java.util.Map<String, java.util.List<String>> headers, String location, String contentLocation, String etag, String opcRequestId, com.oracle.aidataplatform.dp.model.DownloadFileWithParResult downloadFileWithParResult) {
        super(__httpStatusCode__, headers);
        this.location = location;
        this.contentLocation = contentLocation;
        this.etag = etag;
        this.opcRequestId = opcRequestId;
        this.downloadFileWithParResult = downloadFileWithParResult;

    }

    public static class Builder implements com.oracle.bmc.responses.BmcResponse.Builder<DownloadFileWithParByPathResponse> {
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
         * URL for the uploaded volume file.
         */
        private String location;

        /**
         * URL for the uploaded volume file.
         * @param location the value to set
         * @return this builder
         */
        public Builder location(String location) {
            this.location = location;
            return this;
        }

        /**
         * Same as location.
         */
        private String contentLocation;

        /**
         * Same as location.
         * @param contentLocation the value to set
         * @return this builder
         */
        public Builder contentLocation(String contentLocation) {
            this.contentLocation = contentLocation;
            return this;
        }

        /**
         * For optimistic concurrency control. See {@code if-match}.
* 
         */
        private String etag;

        /**
         * For optimistic concurrency control. See {@code if-match}.
* 
         * @param etag the value to set
         * @return this builder
         */
        public Builder etag(String etag) {
            this.etag = etag;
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
         * The returned {@code DownloadFileWithParResult} instance.
         */
        private com.oracle.aidataplatform.dp.model.DownloadFileWithParResult downloadFileWithParResult;

        /**
         * The returned {@code DownloadFileWithParResult} instance.
         * @param downloadFileWithParResult the value to set
         * @return this builder
         */
        public Builder downloadFileWithParResult(com.oracle.aidataplatform.dp.model.DownloadFileWithParResult downloadFileWithParResult) {
            this.downloadFileWithParResult = downloadFileWithParResult;
            return this;
        }

        /**
         * Copy method to populate the builder with values from the given instance.
         * @return this builder instance
         */
        @Override
        public Builder copy(DownloadFileWithParByPathResponse o) {
            __httpStatusCode__(o.get__httpStatusCode__());
            headers(o.getHeaders());
            location(o.getLocation());contentLocation(o.getContentLocation());etag(o.getEtag());opcRequestId(o.getOpcRequestId());
            downloadFileWithParResult(o.getDownloadFileWithParResult());
            
            return this;
        }

        /**
         * Build the response object.
         * @return the response object
         */
        @Override
        public DownloadFileWithParByPathResponse build() {
            return new DownloadFileWithParByPathResponse(__httpStatusCode__, headers, location, contentLocation, etag, opcRequestId, downloadFileWithParResult);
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
        sb.append(",location=").append(String.valueOf(location));
        sb.append(",contentLocation=").append(String.valueOf(contentLocation));
        sb.append(",etag=").append(String.valueOf(etag));
        sb.append(",opcRequestId=").append(String.valueOf(opcRequestId));
        sb.append(",downloadFileWithParResult=").append(String.valueOf(downloadFileWithParResult));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DownloadFileWithParByPathResponse)) {
            return false;
        }

        DownloadFileWithParByPathResponse other = (DownloadFileWithParByPathResponse) o;
        return super.equals(o)
            && java.util.Objects.equals(this.location, other.location)
            && java.util.Objects.equals(this.contentLocation, other.contentLocation)
            && java.util.Objects.equals(this.etag, other.etag)
            && java.util.Objects.equals(this.opcRequestId, other.opcRequestId)
            && java.util.Objects.equals(this.downloadFileWithParResult, other.downloadFileWithParResult);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.location == null ? 43 : this.location.hashCode());
        result = (result * PRIME) + (this.contentLocation == null ? 43 : this.contentLocation.hashCode());
        result = (result * PRIME) + (this.etag == null ? 43 : this.etag.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        result = (result * PRIME) + (this.downloadFileWithParResult == null ? 43 : this.downloadFileWithParResult.hashCode());
        return result;
    }
}