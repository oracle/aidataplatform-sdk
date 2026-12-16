// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * The request payload to perform an action on notifications.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=BulkDeleteNotificationDetails.Builder.class)

public final class BulkDeleteNotificationDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"keys"})
    public BulkDeleteNotificationDetails(java.util.List<String> keys) {
        super();
        this.keys = keys;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * The list of notification IDs to perform the action on.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("keys")
private java.util.List<String> keys;

        /**
         * The list of notification IDs to perform the action on.
         * @param keys the value to set
         * @return this builder
         **/
        

public Builder keys(java.util.List<String> keys) {
    this.keys = keys;
    return this;
}


        public BulkDeleteNotificationDetails build() {
            BulkDeleteNotificationDetails model = new BulkDeleteNotificationDetails(this.keys);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(BulkDeleteNotificationDetails model) {
                this.keys(model.getKeys());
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
     * The list of notification IDs to perform the action on.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("keys")
    private final java.util.List<String> keys;

        /**
     * The list of notification IDs to perform the action on.
     * @return the value
     **/
    
    public java.util.List<String> getKeys() {
        return keys;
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
        sb.append("BulkDeleteNotificationDetails(");
        sb.append("keys=").append(String.valueOf(this.keys));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BulkDeleteNotificationDetails)) {
            return false;
        }

        BulkDeleteNotificationDetails other = (BulkDeleteNotificationDetails) o;
        return java.util.Objects.equals(this.keys, other.keys);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.keys == null ? 43 : this.keys.hashCode());
        return result;
    }


}
