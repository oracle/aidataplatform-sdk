// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Details of the notification to be sent to a user.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=NotificationSummary.Builder.class)

public final class NotificationSummary  {
    @Deprecated
    @java.beans.ConstructorProperties({"notificationDestinations", "id", "resourceDetails", "notification", "lifecycleState", "timeCreated", "timeRead"})
    public NotificationSummary(java.util.List<NotificationDestinationChannelType> notificationDestinations, String id, ResourceDetails resourceDetails, NotificationDetails notification, LifecycleState lifecycleState, java.util.Date timeCreated, java.util.Date timeRead) {
        super();
        this.notificationDestinations = notificationDestinations;
        this.id = id;
        this.resourceDetails = resourceDetails;
        this.notification = notification;
        this.lifecycleState = lifecycleState;
        this.timeCreated = timeCreated;
        this.timeRead = timeRead;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Deduplicated routing channels for this event, not delivery-success status. An empty
* list records a suppressed event. Channels reflect the saved rule evaluation decision.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("notificationDestinations")
private java.util.List<NotificationDestinationChannelType> notificationDestinations;

        /**
         * Deduplicated routing channels for this event, not delivery-success status. An empty
* list records a suppressed event. Channels reflect the saved rule evaluation decision.
         * @param notificationDestinations the value to set
         * @return this builder
         **/
        

public Builder notificationDestinations(java.util.List<NotificationDestinationChannelType> notificationDestinations) {
    this.notificationDestinations = notificationDestinations;
    return this;
}
            /**
     * The id of the notification.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("id")
private String id;

        /**
         * The id of the notification.
         * @param id the value to set
         * @return this builder
         **/
        

public Builder id(String id) {
    this.id = id;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("resourceDetails")
private ResourceDetails resourceDetails;



public Builder resourceDetails(ResourceDetails resourceDetails) {
    this.resourceDetails = resourceDetails;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("notification")
private NotificationDetails notification;



public Builder notification(NotificationDetails notification) {
    this.notification = notification;
    return this;
}
            /**
     * The current state of the Data Lake Workspace.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
private LifecycleState lifecycleState;

        /**
         * The current state of the Data Lake Workspace.
         * @param lifecycleState the value to set
         * @return this builder
         **/
        

public Builder lifecycleState(LifecycleState lifecycleState) {
    this.lifecycleState = lifecycleState;
    return this;
}
            /**
     * Timestamp when the notification was created.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
private java.util.Date timeCreated;

        /**
         * Timestamp when the notification was created.
         * @param timeCreated the value to set
         * @return this builder
         **/
        

public Builder timeCreated(java.util.Date timeCreated) {
    this.timeCreated = timeCreated;
    return this;
}
            /**
     * Timestamp when the notification was read, it is only set after the Global Notifications tab is opened or mark-all-notifications-read is set as true.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("timeRead")
private java.util.Date timeRead;

        /**
         * Timestamp when the notification was read, it is only set after the Global Notifications tab is opened or mark-all-notifications-read is set as true.
         * @param timeRead the value to set
         * @return this builder
         **/
        

public Builder timeRead(java.util.Date timeRead) {
    this.timeRead = timeRead;
    return this;
}


        public NotificationSummary build() {
            NotificationSummary model = new NotificationSummary(this.notificationDestinations
                , this.id
                , this.resourceDetails
                , this.notification
                , this.lifecycleState
                , this.timeCreated
                , this.timeRead);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NotificationSummary model) {
                this.notificationDestinations(model.getNotificationDestinations());
    this.id(model.getId());
    this.resourceDetails(model.getResourceDetails());
    this.notification(model.getNotification());
    this.lifecycleState(model.getLifecycleState());
    this.timeCreated(model.getTimeCreated());
    this.timeRead(model.getTimeRead());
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
     * Deduplicated routing channels for this event, not delivery-success status. An empty
* list records a suppressed event. Channels reflect the saved rule evaluation decision.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("notificationDestinations")
    private final java.util.List<NotificationDestinationChannelType> notificationDestinations;

        /**
     * Deduplicated routing channels for this event, not delivery-success status. An empty
* list records a suppressed event. Channels reflect the saved rule evaluation decision.
     * @return the value
     **/
    
    public java.util.List<NotificationDestinationChannelType> getNotificationDestinations() {
        return notificationDestinations;
    }


        /**
     * The id of the notification.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("id")
    private final String id;

        /**
     * The id of the notification.
     * @return the value
     **/
    
    public String getId() {
        return id;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("resourceDetails")
    private final ResourceDetails resourceDetails;

    
    public ResourceDetails getResourceDetails() {
        return resourceDetails;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("notification")
    private final NotificationDetails notification;

    
    public NotificationDetails getNotification() {
        return notification;
    }

    /**
     * The current state of the Data Lake Workspace.
     **/
    public enum LifecycleState implements com.oracle.bmc.http.internal.BmcEnum {
        Active("ACTIVE"),
        ;

        

        private final String value;
        private static java.util.Map<String, LifecycleState> map;

        static {
            map = new java.util.HashMap<>();
            for (LifecycleState v : LifecycleState.values()) {
                    map.put(v.getValue(), v);
                
            }
        }

        LifecycleState(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static LifecycleState create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            throw new IllegalArgumentException("Invalid LifecycleState: " + key);
        }
    };
        /**
     * The current state of the Data Lake Workspace.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
    private final LifecycleState lifecycleState;

        /**
     * The current state of the Data Lake Workspace.
     * @return the value
     **/
    
    public LifecycleState getLifecycleState() {
        return lifecycleState;
    }


        /**
     * Timestamp when the notification was created.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
    private final java.util.Date timeCreated;

        /**
     * Timestamp when the notification was created.
     * @return the value
     **/
    
    public java.util.Date getTimeCreated() {
        return timeCreated;
    }


        /**
     * Timestamp when the notification was read, it is only set after the Global Notifications tab is opened or mark-all-notifications-read is set as true.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("timeRead")
    private final java.util.Date timeRead;

        /**
     * Timestamp when the notification was read, it is only set after the Global Notifications tab is opened or mark-all-notifications-read is set as true.
     * @return the value
     **/
    
    public java.util.Date getTimeRead() {
        return timeRead;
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
        sb.append("NotificationSummary(");
        sb.append("notificationDestinations=").append(String.valueOf(this.notificationDestinations));
        sb.append(", id=").append(String.valueOf(this.id));
        sb.append(", resourceDetails=").append(String.valueOf(this.resourceDetails));
        sb.append(", notification=").append(String.valueOf(this.notification));
        sb.append(", lifecycleState=").append(String.valueOf(this.lifecycleState));
        sb.append(", timeCreated=").append(String.valueOf(this.timeCreated));
        sb.append(", timeRead=").append(String.valueOf(this.timeRead));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationSummary)) {
            return false;
        }

        NotificationSummary other = (NotificationSummary) o;
        return java.util.Objects.equals(this.notificationDestinations, other.notificationDestinations) &&
            java.util.Objects.equals(this.id, other.id) &&
            java.util.Objects.equals(this.resourceDetails, other.resourceDetails) &&
            java.util.Objects.equals(this.notification, other.notification) &&
            java.util.Objects.equals(this.lifecycleState, other.lifecycleState) &&
            java.util.Objects.equals(this.timeCreated, other.timeCreated) &&
            java.util.Objects.equals(this.timeRead, other.timeRead);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.notificationDestinations == null ? 43 : this.notificationDestinations.hashCode());
        result = (result * PRIME) + (this.id == null ? 43 : this.id.hashCode());
        result = (result * PRIME) + (this.resourceDetails == null ? 43 : this.resourceDetails.hashCode());
        result = (result * PRIME) + (this.notification == null ? 43 : this.notification.hashCode());
        result = (result * PRIME) + (this.lifecycleState == null ? 43 : this.lifecycleState.hashCode());
        result = (result * PRIME) + (this.timeCreated == null ? 43 : this.timeCreated.hashCode());
        result = (result * PRIME) + (this.timeRead == null ? 43 : this.timeRead.hashCode());
        return result;
    }


}
