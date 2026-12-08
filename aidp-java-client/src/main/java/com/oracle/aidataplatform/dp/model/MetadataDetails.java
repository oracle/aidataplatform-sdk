// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Metadata related to the notification.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=MetadataDetails.Builder.class)

public final class MetadataDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"audienceType", "stickinessType", "operationType", "operationStatus"})
    public MetadataDetails(AudienceType audienceType, StickinessType stickinessType, String operationType, OperationStatus operationStatus) {
        super();
        this.audienceType = audienceType;
        this.stickinessType = stickinessType;
        this.operationType = operationType;
        this.operationStatus = operationStatus;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Type of audience for the notification.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("audienceType")
private AudienceType audienceType;

        /**
         * Type of audience for the notification.
         * @param audienceType the value to set
         * @return this builder
         **/
        

public Builder audienceType(AudienceType audienceType) {
    this.audienceType = audienceType;
    return this;
}
            /**
     * Depicts if the local toast should close (transient) on its own in some time.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("stickinessType")
private StickinessType stickinessType;

        /**
         * Depicts if the local toast should close (transient) on its own in some time.
         * @param stickinessType the value to set
         * @return this builder
         **/
        

public Builder stickinessType(StickinessType stickinessType) {
    this.stickinessType = stickinessType;
    return this;
}
            /**
     * Type of operation that triggered the notification.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("operationType")
private String operationType;

        /**
         * Type of operation that triggered the notification.
         * @param operationType the value to set
         * @return this builder
         **/
        

public Builder operationType(String operationType) {
    this.operationType = operationType;
    return this;
}
            /**
     * Type of audience for the notification.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("operationStatus")
private OperationStatus operationStatus;

        /**
         * Type of audience for the notification.
         * @param operationStatus the value to set
         * @return this builder
         **/
        

public Builder operationStatus(OperationStatus operationStatus) {
    this.operationStatus = operationStatus;
    return this;
}


        public MetadataDetails build() {
            MetadataDetails model = new MetadataDetails(this.audienceType
                , this.stickinessType
                , this.operationType
                , this.operationStatus);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(MetadataDetails model) {
                this.audienceType(model.getAudienceType());
    this.stickinessType(model.getStickinessType());
    this.operationType(model.getOperationType());
    this.operationStatus(model.getOperationStatus());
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
     * Type of audience for the notification.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("audienceType")
    private final AudienceType audienceType;

        /**
     * Type of audience for the notification.
     * @return the value
     **/
    
    public AudienceType getAudienceType() {
        return audienceType;
    }

    
        /**
     * Depicts if the local toast should close (transient) on its own in some time.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("stickinessType")
    private final StickinessType stickinessType;

        /**
     * Depicts if the local toast should close (transient) on its own in some time.
     * @return the value
     **/
    
    public StickinessType getStickinessType() {
        return stickinessType;
    }


        /**
     * Type of operation that triggered the notification.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("operationType")
    private final String operationType;

        /**
     * Type of operation that triggered the notification.
     * @return the value
     **/
    
    public String getOperationType() {
        return operationType;
    }

    
        /**
     * Type of audience for the notification.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("operationStatus")
    private final OperationStatus operationStatus;

        /**
     * Type of audience for the notification.
     * @return the value
     **/
    
    public OperationStatus getOperationStatus() {
        return operationStatus;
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
        sb.append("MetadataDetails(");
        sb.append("audienceType=").append(String.valueOf(this.audienceType));
        sb.append(", stickinessType=").append(String.valueOf(this.stickinessType));
        sb.append(", operationType=").append(String.valueOf(this.operationType));
        sb.append(", operationStatus=").append(String.valueOf(this.operationStatus));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MetadataDetails)) {
            return false;
        }

        MetadataDetails other = (MetadataDetails) o;
        return java.util.Objects.equals(this.audienceType, other.audienceType) &&
            java.util.Objects.equals(this.stickinessType, other.stickinessType) &&
            java.util.Objects.equals(this.operationType, other.operationType) &&
            java.util.Objects.equals(this.operationStatus, other.operationStatus);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.audienceType == null ? 43 : this.audienceType.hashCode());
        result = (result * PRIME) + (this.stickinessType == null ? 43 : this.stickinessType.hashCode());
        result = (result * PRIME) + (this.operationType == null ? 43 : this.operationType.hashCode());
        result = (result * PRIME) + (this.operationStatus == null ? 43 : this.operationStatus.hashCode());
        return result;
    }


}
