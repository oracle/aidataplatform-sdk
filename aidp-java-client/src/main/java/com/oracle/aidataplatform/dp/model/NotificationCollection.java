// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * A collection of notifications.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=NotificationCollection.Builder.class)

public final class NotificationCollection  {
    @Deprecated
    @java.beans.ConstructorProperties({"items"})
    public NotificationCollection(java.util.List<NotificationSummary> items) {
        super();
        this.items = items;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Details of the notification to be sent to a user,
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("items")
private java.util.List<NotificationSummary> items;

        /**
         * Details of the notification to be sent to a user,
         * @param items the value to set
         * @return this builder
         **/
        

public Builder items(java.util.List<NotificationSummary> items) {
    this.items = items;
    return this;
}


        public NotificationCollection build() {
            NotificationCollection model = new NotificationCollection(this.items);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NotificationCollection model) {
                this.items(model.getItems());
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
     * Details of the notification to be sent to a user,
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("items")
    private final java.util.List<NotificationSummary> items;

        /**
     * Details of the notification to be sent to a user,
     * @return the value
     **/
    
    public java.util.List<NotificationSummary> getItems() {
        return items;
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
        sb.append("NotificationCollection(");
        sb.append("items=").append(String.valueOf(this.items));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationCollection)) {
            return false;
        }

        NotificationCollection other = (NotificationCollection) o;
        return java.util.Objects.equals(this.items, other.items);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.items == null ? 43 : this.items.hashCode());
        return result;
    }


}
