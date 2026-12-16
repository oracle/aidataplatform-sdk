// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * The request payload to perform an action on notifications.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=NotificationActionDetails.Builder.class)

public final class NotificationActionDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"ids", "action"})
    public NotificationActionDetails(java.util.List<String> ids, Action action) {
        super();
        this.ids = ids;
        this.action = action;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * The list of notification IDs to perform the action on.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("ids")
private java.util.List<String> ids;

        /**
         * The list of notification IDs to perform the action on.
         * @param ids the value to set
         * @return this builder
         **/
        

public Builder ids(java.util.List<String> ids) {
    this.ids = ids;
    return this;
}
            /**
     * The action to be performed (e.g., sent, read).
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("action")
private Action action;

        /**
         * The action to be performed (e.g., sent, read).
         * @param action the value to set
         * @return this builder
         **/
        

public Builder action(Action action) {
    this.action = action;
    return this;
}


        public NotificationActionDetails build() {
            NotificationActionDetails model = new NotificationActionDetails(this.ids
                , this.action);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NotificationActionDetails model) {
                this.ids(model.getIds());
    this.action(model.getAction());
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
    
    @com.fasterxml.jackson.annotation.JsonProperty("ids")
    private final java.util.List<String> ids;

        /**
     * The list of notification IDs to perform the action on.
     * @return the value
     **/
    
    public java.util.List<String> getIds() {
        return ids;
    }

    /**
     * The action to be performed (e.g., sent, read).
     **/
    public enum Action implements com.oracle.bmc.http.internal.BmcEnum {
        Sent("SENT"),
        Read("READ"),
        ;

        

        private final String value;
        private static java.util.Map<String, Action> map;

        static {
            map = new java.util.HashMap<>();
            for (Action v : Action.values()) {
                    map.put(v.getValue(), v);
                
            }
        }

        Action(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static Action create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            throw new IllegalArgumentException("Invalid Action: " + key);
        }
    };
        /**
     * The action to be performed (e.g., sent, read).
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("action")
    private final Action action;

        /**
     * The action to be performed (e.g., sent, read).
     * @return the value
     **/
    
    public Action getAction() {
        return action;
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
        sb.append("NotificationActionDetails(");
        sb.append("ids=").append(String.valueOf(this.ids));
        sb.append(", action=").append(String.valueOf(this.action));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotificationActionDetails)) {
            return false;
        }

        NotificationActionDetails other = (NotificationActionDetails) o;
        return java.util.Objects.equals(this.ids, other.ids) &&
            java.util.Objects.equals(this.action, other.action);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.ids == null ? 43 : this.ids.hashCode());
        result = (result * PRIME) + (this.action == null ? 43 : this.action.hashCode());
        return result;
    }


}
