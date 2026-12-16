// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * Search-index build progress for the published ontology of a publish status row. DFL schedules an index import when a publish registers a natural-language binding, and its background crawler rebuilds the index when the deployed ontology changes; this reflects the most recent known state of that work.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyProjectIndexStatusDetails.Builder.class)

public final class OntologyProjectIndexStatusDetails  {
    @Deprecated
    @java.beans.ConstructorProperties({"lifecycleState", "phase", "progressPercent", "timeUpdated"})
    public OntologyProjectIndexStatusDetails(LifecycleState lifecycleState, String phase, Integer progressPercent, java.util.Date timeUpdated) {
        super();
        this.lifecycleState = lifecycleState;
        this.phase = phase;
        this.progressPercent = progressPercent;
        this.timeUpdated = timeUpdated;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
                /**
     * Lifecycle of the most recent index build. NOT_SCHEDULED means the publish completed but no index build could be queued; DFL's background crawler schedules one later.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
private LifecycleState lifecycleState;

        /**
         * Lifecycle of the most recent index build. NOT_SCHEDULED means the publish completed but no index build could be queued; DFL's background crawler schedules one later.
         * @param lifecycleState the value to set
         * @return this builder
         **/
        

public Builder lifecycleState(LifecycleState lifecycleState) {
    this.lifecycleState = lifecycleState;
    return this;
}
            /**
     * DFL-reported build phase, for example queued, cards, embedding, or publish.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("phase")
private String phase;

        /**
         * DFL-reported build phase, for example queued, cards, embedding, or publish.
         * @param phase the value to set
         * @return this builder
         **/
        

public Builder phase(String phase) {
    this.phase = phase;
    return this;
}
            /**
     * Progress of the most recent index build as a whole percentage, 0 to 100. A completed build reports 100; absent while the build has not reported a measurable total yet.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("progressPercent")
private Integer progressPercent;

        /**
         * Progress of the most recent index build as a whole percentage, 0 to 100. A completed build reports 100; absent while the build has not reported a measurable total yet.
         * @param progressPercent the value to set
         * @return this builder
         **/
        

public Builder progressPercent(Integer progressPercent) {
    this.progressPercent = progressPercent;
    return this;
}
            /**
     * When OMS last refreshed this state from DFL.
     **/
    
@com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
private java.util.Date timeUpdated;

        /**
         * When OMS last refreshed this state from DFL.
         * @param timeUpdated the value to set
         * @return this builder
         **/
        

public Builder timeUpdated(java.util.Date timeUpdated) {
    this.timeUpdated = timeUpdated;
    return this;
}


        public OntologyProjectIndexStatusDetails build() {
            OntologyProjectIndexStatusDetails model = new OntologyProjectIndexStatusDetails(this.lifecycleState
                , this.phase
                , this.progressPercent
                , this.timeUpdated);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyProjectIndexStatusDetails model) {
                this.lifecycleState(model.getLifecycleState());
    this.phase(model.getPhase());
    this.progressPercent(model.getProgressPercent());
    this.timeUpdated(model.getTimeUpdated());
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
     * Lifecycle of the most recent index build. NOT_SCHEDULED means the publish completed but no index build could be queued; DFL's background crawler schedules one later.
     **/
    public enum LifecycleState implements com.oracle.bmc.http.internal.BmcEnum {
        NotScheduled("NOT_SCHEDULED"),
        Queued("QUEUED"),
        Running("RUNNING"),
        Succeeded("SUCCEEDED"),
        Failed("FAILED"),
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
     * Lifecycle of the most recent index build. NOT_SCHEDULED means the publish completed but no index build could be queued; DFL's background crawler schedules one later.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
    private final LifecycleState lifecycleState;

        /**
     * Lifecycle of the most recent index build. NOT_SCHEDULED means the publish completed but no index build could be queued; DFL's background crawler schedules one later.
     * @return the value
     **/
    
    public LifecycleState getLifecycleState() {
        return lifecycleState;
    }


        /**
     * DFL-reported build phase, for example queued, cards, embedding, or publish.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("phase")
    private final String phase;

        /**
     * DFL-reported build phase, for example queued, cards, embedding, or publish.
     * @return the value
     **/
    
    public String getPhase() {
        return phase;
    }


        /**
     * Progress of the most recent index build as a whole percentage, 0 to 100. A completed build reports 100; absent while the build has not reported a measurable total yet.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("progressPercent")
    private final Integer progressPercent;

        /**
     * Progress of the most recent index build as a whole percentage, 0 to 100. A completed build reports 100; absent while the build has not reported a measurable total yet.
     * @return the value
     **/
    
    public Integer getProgressPercent() {
        return progressPercent;
    }


        /**
     * When OMS last refreshed this state from DFL.
     **/
    
    @com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
    private final java.util.Date timeUpdated;

        /**
     * When OMS last refreshed this state from DFL.
     * @return the value
     **/
    
    public java.util.Date getTimeUpdated() {
        return timeUpdated;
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
        sb.append("OntologyProjectIndexStatusDetails(");
        sb.append("lifecycleState=").append(String.valueOf(this.lifecycleState));
        sb.append(", phase=").append(String.valueOf(this.phase));
        sb.append(", progressPercent=").append(String.valueOf(this.progressPercent));
        sb.append(", timeUpdated=").append(String.valueOf(this.timeUpdated));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OntologyProjectIndexStatusDetails)) {
            return false;
        }

        OntologyProjectIndexStatusDetails other = (OntologyProjectIndexStatusDetails) o;
        return java.util.Objects.equals(this.lifecycleState, other.lifecycleState) &&
            java.util.Objects.equals(this.phase, other.phase) &&
            java.util.Objects.equals(this.progressPercent, other.progressPercent) &&
            java.util.Objects.equals(this.timeUpdated, other.timeUpdated);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.lifecycleState == null ? 43 : this.lifecycleState.hashCode());
        result = (result * PRIME) + (this.phase == null ? 43 : this.phase.hashCode());
        result = (result * PRIME) + (this.progressPercent == null ? 43 : this.progressPercent.hashCode());
        result = (result * PRIME) + (this.timeUpdated == null ? 43 : this.timeUpdated.hashCode());
        return result;
    }


}
