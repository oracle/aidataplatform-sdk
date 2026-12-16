// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * The cluster configuration that can be shared by tasks in the job.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=JobCluster.Builder.class)

public final class JobCluster  {
    @Deprecated
    @java.beans.ConstructorProperties({"computeMode", "clusterKey", "clusterName", "newCluster"})
    public JobCluster(ComputeMode computeMode, String clusterKey, String clusterName, NewClusterConfiguration newCluster) {
        super();
        this.computeMode = computeMode;
        this.clusterKey = clusterKey;
        this.clusterName = clusterName;
        this.newCluster = newCluster;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Select SERVERLESS for a Python, Notebook, or Jar task without customer-managed compute.
* This task-level selection cannot be combined with clusterKey, clusterName, or newCluster.
* When omitted, existing customer-managed compute selection is unchanged.
* 
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("computeMode")
private ComputeMode computeMode;

        /**
         * Select SERVERLESS for a Python, Notebook, or Jar task without customer-managed compute.
* This task-level selection cannot be combined with clusterKey, clusterName, or newCluster.
* When omitted, existing customer-managed compute selection is unchanged.
* 
         * @param computeMode the value to set
         * @return this builder
         **/
        

public Builder computeMode(ComputeMode computeMode) {
    this.computeMode = computeMode;
    return this;
}
            /**
     * Workspace USER Spark compute key for customer jobs.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("clusterKey")
private String clusterKey;

        /**
         * Workspace USER Spark compute key for customer jobs.
         * @param clusterKey the value to set
         * @return this builder
         **/
        

public Builder clusterKey(String clusterKey) {
    this.clusterKey = clusterKey;
    return this;
}
            /**
     * A unique name for the job cluster.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("clusterName")
private String clusterName;

        /**
         * A unique name for the job cluster.
         * @param clusterName the value to set
         * @return this builder
         **/
        

public Builder clusterName(String clusterName) {
    this.clusterName = clusterName;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("newCluster")
private NewClusterConfiguration newCluster;



public Builder newCluster(NewClusterConfiguration newCluster) {
    this.newCluster = newCluster;
    return this;
}


        public JobCluster build() {
            JobCluster model = new JobCluster(this.computeMode
                , this.clusterKey
                , this.clusterName
                , this.newCluster);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(JobCluster model) {
                this.computeMode(model.getComputeMode());
    this.clusterKey(model.getClusterKey());
    this.clusterName(model.getClusterName());
    this.newCluster(model.getNewCluster());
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
     * Select SERVERLESS for a Python, Notebook, or Jar task without customer-managed compute.
* This task-level selection cannot be combined with clusterKey, clusterName, or newCluster.
* When omitted, existing customer-managed compute selection is unchanged.
* 
     **/
    public enum ComputeMode implements com.oracle.bmc.http.internal.BmcEnum {
        Serverless("SERVERLESS"),
        

        /**
         * This value is used if a service returns a value for this enum that is not recognized by this
         * version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(ComputeMode.class);

        private final String value;
        private static java.util.Map<String, ComputeMode> map;

        static {
            map = new java.util.HashMap<>();
            for (ComputeMode v : ComputeMode.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        ComputeMode(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static ComputeMode create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn("Received unknown value '{}' for enum 'ComputeMode', returning UnknownEnumValue", key);
            return UnknownEnumValue;
        }
    };
        /**
     * Select SERVERLESS for a Python, Notebook, or Jar task without customer-managed compute.
* This task-level selection cannot be combined with clusterKey, clusterName, or newCluster.
* When omitted, existing customer-managed compute selection is unchanged.
* 
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("computeMode")
    private final ComputeMode computeMode;

        /**
     * Select SERVERLESS for a Python, Notebook, or Jar task without customer-managed compute.
* This task-level selection cannot be combined with clusterKey, clusterName, or newCluster.
* When omitted, existing customer-managed compute selection is unchanged.
* 
     * @return the value
     **/
    
    public ComputeMode getComputeMode() {
        return computeMode;
    }


        /**
     * Workspace USER Spark compute key for customer jobs.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("clusterKey")
    private final String clusterKey;

        /**
     * Workspace USER Spark compute key for customer jobs.
     * @return the value
     **/
    
    public String getClusterKey() {
        return clusterKey;
    }


        /**
     * A unique name for the job cluster.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("clusterName")
    private final String clusterName;

        /**
     * A unique name for the job cluster.
     * @return the value
     **/
    
    public String getClusterName() {
        return clusterName;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("newCluster")
    private final NewClusterConfiguration newCluster;

    
    public NewClusterConfiguration getNewCluster() {
        return newCluster;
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
        sb.append("JobCluster(");
        sb.append("computeMode=").append(String.valueOf(this.computeMode));
        sb.append(", clusterKey=").append(String.valueOf(this.clusterKey));
        sb.append(", clusterName=").append(String.valueOf(this.clusterName));
        sb.append(", newCluster=").append(String.valueOf(this.newCluster));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JobCluster)) {
            return false;
        }

        JobCluster other = (JobCluster) o;
        return java.util.Objects.equals(this.computeMode, other.computeMode) &&
            java.util.Objects.equals(this.clusterKey, other.clusterKey) &&
            java.util.Objects.equals(this.clusterName, other.clusterName) &&
            java.util.Objects.equals(this.newCluster, other.newCluster);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.computeMode == null ? 43 : this.computeMode.hashCode());
        result = (result * PRIME) + (this.clusterKey == null ? 43 : this.clusterKey.hashCode());
        result = (result * PRIME) + (this.clusterName == null ? 43 : this.clusterName.hashCode());
        result = (result * PRIME) + (this.newCluster == null ? 43 : this.newCluster.hashCode());
        return result;
    }


}
