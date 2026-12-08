// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Worker configuration. Spark cluster creation requires workerConfig with workerShape, minWorkerCount, and maxWorkerCount. Individual fields may be omitted on update.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=WorkerConfig.Builder.class)

public final class WorkerConfig  {
    @Deprecated
    @java.beans.ConstructorProperties({"workerShape", "workerShapeConfig", "minWorkerCount", "maxWorkerCount"})
    public WorkerConfig(String workerShape, ShapeConfig workerShapeConfig, Integer minWorkerCount, Integer maxWorkerCount) {
        super();
        this.workerShape = workerShape;
        this.workerShapeConfig = workerShapeConfig;
        this.minWorkerCount = minWorkerCount;
        this.maxWorkerCount = maxWorkerCount;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Worker shape. Spark cluster creation requires workerConfig with this field, minWorkerCount, and maxWorkerCount. May be omitted on update.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("workerShape")
private String workerShape;

        /**
         * Worker shape. Spark cluster creation requires workerConfig with this field, minWorkerCount, and maxWorkerCount. May be omitted on update.
         * @param workerShape the value to set
         * @return this builder
         **/
        

public Builder workerShape(String workerShape) {
    this.workerShape = workerShape;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("workerShapeConfig")
private ShapeConfig workerShapeConfig;



public Builder workerShapeConfig(ShapeConfig workerShapeConfig) {
    this.workerShapeConfig = workerShapeConfig;
    return this;
}
            /**
     * Minimum worker count. Required and at least 1 for Spark cluster creation. May be omitted on update.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("minWorkerCount")
private Integer minWorkerCount;

        /**
         * Minimum worker count. Required and at least 1 for Spark cluster creation. May be omitted on update.
         * @param minWorkerCount the value to set
         * @return this builder
         **/
        

public Builder minWorkerCount(Integer minWorkerCount) {
    this.minWorkerCount = minWorkerCount;
    return this;
}
            /**
     * Maximum worker count. Required for Spark cluster creation. The configured maximum must be at least the configured minimum. May be omitted on update. Equal counts use fixed capacity; different counts define the autoscaling range.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("maxWorkerCount")
private Integer maxWorkerCount;

        /**
         * Maximum worker count. Required for Spark cluster creation. The configured maximum must be at least the configured minimum. May be omitted on update. Equal counts use fixed capacity; different counts define the autoscaling range.
         * @param maxWorkerCount the value to set
         * @return this builder
         **/
        

public Builder maxWorkerCount(Integer maxWorkerCount) {
    this.maxWorkerCount = maxWorkerCount;
    return this;
}


        public WorkerConfig build() {
            WorkerConfig model = new WorkerConfig(this.workerShape
                , this.workerShapeConfig
                , this.minWorkerCount
                , this.maxWorkerCount);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(WorkerConfig model) {
                this.workerShape(model.getWorkerShape());
    this.workerShapeConfig(model.getWorkerShapeConfig());
    this.minWorkerCount(model.getMinWorkerCount());
    this.maxWorkerCount(model.getMaxWorkerCount());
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
     * Worker shape. Spark cluster creation requires workerConfig with this field, minWorkerCount, and maxWorkerCount. May be omitted on update.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("workerShape")
    private final String workerShape;

        /**
     * Worker shape. Spark cluster creation requires workerConfig with this field, minWorkerCount, and maxWorkerCount. May be omitted on update.
     * @return the value
     **/
    
    public String getWorkerShape() {
        return workerShape;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("workerShapeConfig")
    private final ShapeConfig workerShapeConfig;

    
    public ShapeConfig getWorkerShapeConfig() {
        return workerShapeConfig;
    }


        /**
     * Minimum worker count. Required and at least 1 for Spark cluster creation. May be omitted on update.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("minWorkerCount")
    private final Integer minWorkerCount;

        /**
     * Minimum worker count. Required and at least 1 for Spark cluster creation. May be omitted on update.
     * @return the value
     **/
    
    public Integer getMinWorkerCount() {
        return minWorkerCount;
    }


        /**
     * Maximum worker count. Required for Spark cluster creation. The configured maximum must be at least the configured minimum. May be omitted on update. Equal counts use fixed capacity; different counts define the autoscaling range.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("maxWorkerCount")
    private final Integer maxWorkerCount;

        /**
     * Maximum worker count. Required for Spark cluster creation. The configured maximum must be at least the configured minimum. May be omitted on update. Equal counts use fixed capacity; different counts define the autoscaling range.
     * @return the value
     **/
    
    public Integer getMaxWorkerCount() {
        return maxWorkerCount;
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
        sb.append("WorkerConfig(");
        sb.append("workerShape=").append(String.valueOf(this.workerShape));
        sb.append(", workerShapeConfig=").append(String.valueOf(this.workerShapeConfig));
        sb.append(", minWorkerCount=").append(String.valueOf(this.minWorkerCount));
        sb.append(", maxWorkerCount=").append(String.valueOf(this.maxWorkerCount));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkerConfig)) {
            return false;
        }

        WorkerConfig other = (WorkerConfig) o;
        return java.util.Objects.equals(this.workerShape, other.workerShape) &&
            java.util.Objects.equals(this.workerShapeConfig, other.workerShapeConfig) &&
            java.util.Objects.equals(this.minWorkerCount, other.minWorkerCount) &&
            java.util.Objects.equals(this.maxWorkerCount, other.maxWorkerCount);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.workerShape == null ? 43 : this.workerShape.hashCode());
        result = (result * PRIME) + (this.workerShapeConfig == null ? 43 : this.workerShapeConfig.hashCode());
        result = (result * PRIME) + (this.minWorkerCount == null ? 43 : this.minWorkerCount.hashCode());
        result = (result * PRIME) + (this.maxWorkerCount == null ? 43 : this.maxWorkerCount.hashCode());
        return result;
    }


}
