// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Details of the notification content and metadata.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=NotificationDetails.Builder.class)

public final class NotificationDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"message", "metadata"})
    public NotificationDetails(String message, MetadataDetails metadata) {
        super();
        this.message = message;
        this.metadata = metadata;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * The notification content.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("message")
private String message;

        /**
         * The notification content.
         * @param message the value to set
         * @return this builder
         **/
        

public Builder message(String message) {
    this.message = message;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("metadata")
private MetadataDetails metadata;



public Builder metadata(MetadataDetails metadata) {
    this.metadata = metadata;
    return this;
}


        public NotificationDetails build() {
            NotificationDetails model = new NotificationDetails(this.message
                , this.metadata);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NotificationDetails model) {
                this.message(model.getMessage());
    this.metadata(model.getMetadata());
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
     * The notification content.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("message")
    private final String message;

        /**
     * The notification content.
     * @return the value
     **/
    
    public String getMessage() {
        return message;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("metadata")
    private final MetadataDetails metadata;

    
    public MetadataDetails getMetadata() {
        return metadata;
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
        sb.append("NotificationDetails(");
        sb.append("message=").append(String.valueOf(this.message));
        sb.append(", metadata=").append(String.valueOf(this.metadata));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationDetails)) {
            return false;
        }

        NotificationDetails other = (NotificationDetails) o;
        return java.util.Objects.equals(this.message, other.message) &&
            java.util.Objects.equals(this.metadata, other.metadata);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.message == null ? 43 : this.message.hashCode());
        result = (result * PRIME) + (this.metadata == null ? 43 : this.metadata.hashCode());
        return result;
    }


}
