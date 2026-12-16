// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * A Bundle is a portable package containing AIDP resource definitions.
* 
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=Bundle.Builder.class)

public final class Bundle  {
    @Deprecated
    @java.beans.ConstructorProperties({"key", "path", "name", "description", "lifecycleState", "operationalStatus", "timeCreated"})
    public Bundle(String key, String path, String name, String description, LifecycleState lifecycleState, OperationalStatus operationalStatus, java.util.Date timeCreated) {
        super();
        this.key = key;
        this.path = path;
        this.name = name;
        this.description = description;
        this.lifecycleState = lifecycleState;
        this.operationalStatus = operationalStatus;
        this.timeCreated = timeCreated;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Stable bundle key returned by create or list. A move within the workspace preserves the key; a copy has its own key.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("key")
private String key;

        /**
         * Stable bundle key returned by create or list. A move within the workspace preserves the key; a copy has its own key.
         * @param key the value to set
         * @return this builder
         **/
        

public Builder key(String key) {
    this.key = key;
    return this;
}
            /**
     * Current complete bundle root path, such as /Workspace/team/demo.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("path")
private String path;

        /**
         * Current complete bundle root path, such as /Workspace/team/demo.
         * @param path the value to set
         * @return this builder
         **/
        

public Builder path(String path) {
    this.path = path;
    return this;
}
            /**
     * Name from the bundle manifest.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("name")
private String name;

        /**
         * Name from the bundle manifest.
         * @param name the value to set
         * @return this builder
         **/
        

public Builder name(String name) {
    this.name = name;
    return this;
}
            /**
     * Description from the bundle manifest.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("description")
private String description;

        /**
         * Description from the bundle manifest.
         * @param description the value to set
         * @return this builder
         **/
        

public Builder description(String description) {
    this.description = description;
    return this;
}
            /**
     * Package lifecycle state. ACTIVE means ready for use, not necessarily published. Publish, purge, sync, and metadata updates are UPDATING; failures are reported through the async operation.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
private LifecycleState lifecycleState;

        /**
         * Package lifecycle state. ACTIVE means ready for use, not necessarily published. Publish, purge, sync, and metadata updates are UPDATING; failures are reported through the async operation.
         * @param lifecycleState the value to set
         * @return this builder
         **/
        

public Builder lifecycleState(LifecycleState lifecycleState) {
    this.lifecycleState = lifecycleState;
    return this;
}
            /**
     * Detailed package state. READY means no package operation is in progress and does not imply publication.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("operationalStatus")
private OperationalStatus operationalStatus;

        /**
         * Detailed package state. READY means no package operation is in progress and does not imply publication.
         * @param operationalStatus the value to set
         * @return this builder
         **/
        

public Builder operationalStatus(OperationalStatus operationalStatus) {
    this.operationalStatus = operationalStatus;
    return this;
}
            /**
     * Time the bundle was created.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
private java.util.Date timeCreated;

        /**
         * Time the bundle was created.
         * @param timeCreated the value to set
         * @return this builder
         **/
        

public Builder timeCreated(java.util.Date timeCreated) {
    this.timeCreated = timeCreated;
    return this;
}


        public Bundle build() {
            Bundle model = new Bundle(this.key
                , this.path
                , this.name
                , this.description
                , this.lifecycleState
                , this.operationalStatus
                , this.timeCreated);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(Bundle model) {
                this.key(model.getKey());
    this.path(model.getPath());
    this.name(model.getName());
    this.description(model.getDescription());
    this.lifecycleState(model.getLifecycleState());
    this.operationalStatus(model.getOperationalStatus());
    this.timeCreated(model.getTimeCreated());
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
     * Stable bundle key returned by create or list. A move within the workspace preserves the key; a copy has its own key.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("key")
    private final String key;

        /**
     * Stable bundle key returned by create or list. A move within the workspace preserves the key; a copy has its own key.
     * @return the value
     **/
    
    public String getKey() {
        return key;
    }


        /**
     * Current complete bundle root path, such as /Workspace/team/demo.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("path")
    private final String path;

        /**
     * Current complete bundle root path, such as /Workspace/team/demo.
     * @return the value
     **/
    
    public String getPath() {
        return path;
    }


        /**
     * Name from the bundle manifest.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("name")
    private final String name;

        /**
     * Name from the bundle manifest.
     * @return the value
     **/
    
    public String getName() {
        return name;
    }


        /**
     * Description from the bundle manifest.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("description")
    private final String description;

        /**
     * Description from the bundle manifest.
     * @return the value
     **/
    
    public String getDescription() {
        return description;
    }

    /**
     * Package lifecycle state. ACTIVE means ready for use, not necessarily published. Publish, purge, sync, and metadata updates are UPDATING; failures are reported through the async operation.
     **/
    public enum LifecycleState implements com.oracle.bmc.http.internal.BmcEnum {
        Creating("CREATING"),
        Active("ACTIVE"),
        Updating("UPDATING"),
        Deleting("DELETING"),
        Deleted("DELETED"),
        

        /**
         * This value is used if a service returns a value for this enum that is not recognized by this
         * version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(LifecycleState.class);

        private final String value;
        private static java.util.Map<String, LifecycleState> map;

        static {
            map = new java.util.HashMap<>();
            for (LifecycleState v : LifecycleState.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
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
            LOG.warn("Received unknown value '{}' for enum 'LifecycleState', returning UnknownEnumValue", key);
            return UnknownEnumValue;
        }
    };
        /**
     * Package lifecycle state. ACTIVE means ready for use, not necessarily published. Publish, purge, sync, and metadata updates are UPDATING; failures are reported through the async operation.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
    private final LifecycleState lifecycleState;

        /**
     * Package lifecycle state. ACTIVE means ready for use, not necessarily published. Publish, purge, sync, and metadata updates are UPDATING; failures are reported through the async operation.
     * @return the value
     **/
    
    public LifecycleState getLifecycleState() {
        return lifecycleState;
    }

    /**
     * Detailed package state. READY means no package operation is in progress and does not imply publication.
     **/
    public enum OperationalStatus implements com.oracle.bmc.http.internal.BmcEnum {
        Ready("READY"),
        Creating("CREATING"),
        Updating("UPDATING"),
        Publishing("PUBLISHING"),
        Purging("PURGING"),
        Syncing("SYNCING"),
        Deleting("DELETING"),
        

        /**
         * This value is used if a service returns a value for this enum that is not recognized by this
         * version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(OperationalStatus.class);

        private final String value;
        private static java.util.Map<String, OperationalStatus> map;

        static {
            map = new java.util.HashMap<>();
            for (OperationalStatus v : OperationalStatus.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        OperationalStatus(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static OperationalStatus create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn("Received unknown value '{}' for enum 'OperationalStatus', returning UnknownEnumValue", key);
            return UnknownEnumValue;
        }
    };
        /**
     * Detailed package state. READY means no package operation is in progress and does not imply publication.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("operationalStatus")
    private final OperationalStatus operationalStatus;

        /**
     * Detailed package state. READY means no package operation is in progress and does not imply publication.
     * @return the value
     **/
    
    public OperationalStatus getOperationalStatus() {
        return operationalStatus;
    }


        /**
     * Time the bundle was created.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
    private final java.util.Date timeCreated;

        /**
     * Time the bundle was created.
     * @return the value
     **/
    
    public java.util.Date getTimeCreated() {
        return timeCreated;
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
        sb.append("Bundle(");
        sb.append("key=").append(String.valueOf(this.key));
        sb.append(", path=").append(String.valueOf(this.path));
        sb.append(", name=").append(String.valueOf(this.name));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(", lifecycleState=").append(String.valueOf(this.lifecycleState));
        sb.append(", operationalStatus=").append(String.valueOf(this.operationalStatus));
        sb.append(", timeCreated=").append(String.valueOf(this.timeCreated));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Bundle)) {
            return false;
        }

        Bundle other = (Bundle) o;
        return java.util.Objects.equals(this.key, other.key) &&
            java.util.Objects.equals(this.path, other.path) &&
            java.util.Objects.equals(this.name, other.name) &&
            java.util.Objects.equals(this.description, other.description) &&
            java.util.Objects.equals(this.lifecycleState, other.lifecycleState) &&
            java.util.Objects.equals(this.operationalStatus, other.operationalStatus) &&
            java.util.Objects.equals(this.timeCreated, other.timeCreated);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.key == null ? 43 : this.key.hashCode());
        result = (result * PRIME) + (this.path == null ? 43 : this.path.hashCode());
        result = (result * PRIME) + (this.name == null ? 43 : this.name.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.lifecycleState == null ? 43 : this.lifecycleState.hashCode());
        result = (result * PRIME) + (this.operationalStatus == null ? 43 : this.operationalStatus.hashCode());
        result = (result * PRIME) + (this.timeCreated == null ? 43 : this.timeCreated.hashCode());
        return result;
    }


}
