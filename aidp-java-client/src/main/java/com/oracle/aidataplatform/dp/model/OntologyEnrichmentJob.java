// Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.

package com.oracle.aidataplatform.dp.model;



/**
 * OMS enrichment job and DFL ticket progress.
**/
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20260430")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder=OntologyEnrichmentJob.Builder.class)

public final class OntologyEnrichmentJob  {
    @Deprecated
    @java.beans.ConstructorProperties({"enrichmentId", "dflTicketId", "lifecycleState", "progressCompleted", "progressTotal", "currentStage", "errorCode", "errorMessage"})
    public OntologyEnrichmentJob(String enrichmentId, String dflTicketId, LifecycleState lifecycleState, Integer progressCompleted, Integer progressTotal, String currentStage, String errorCode, String errorMessage) {
        super();
        this.enrichmentId = enrichmentId;
        this.dflTicketId = dflTicketId;
        this.lifecycleState = lifecycleState;
        this.progressCompleted = progressCompleted;
        this.progressTotal = progressTotal;
        this.currentStage = currentStage;
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
            
@com.fasterxml.jackson.annotation.JsonProperty("enrichmentId")
private String enrichmentId;



public Builder enrichmentId(String enrichmentId) {
    this.enrichmentId = enrichmentId;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("dflTicketId")
private String dflTicketId;



public Builder dflTicketId(String dflTicketId) {
    this.dflTicketId = dflTicketId;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
private LifecycleState lifecycleState;



public Builder lifecycleState(LifecycleState lifecycleState) {
    this.lifecycleState = lifecycleState;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("progressCompleted")
private Integer progressCompleted;



public Builder progressCompleted(Integer progressCompleted) {
    this.progressCompleted = progressCompleted;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("progressTotal")
private Integer progressTotal;



public Builder progressTotal(Integer progressTotal) {
    this.progressTotal = progressTotal;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("currentStage")
private String currentStage;



public Builder currentStage(String currentStage) {
    this.currentStage = currentStage;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("errorCode")
private String errorCode;



public Builder errorCode(String errorCode) {
    this.errorCode = errorCode;
    return this;
}
        
@com.fasterxml.jackson.annotation.JsonProperty("errorMessage")
private String errorMessage;



public Builder errorMessage(String errorMessage) {
    this.errorMessage = errorMessage;
    return this;
}


        public OntologyEnrichmentJob build() {
            OntologyEnrichmentJob model = new OntologyEnrichmentJob(this.enrichmentId
                , this.dflTicketId
                , this.lifecycleState
                , this.progressCompleted
                , this.progressTotal
                , this.currentStage
                , this.errorCode
                , this.errorMessage);            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OntologyEnrichmentJob model) {
                this.enrichmentId(model.getEnrichmentId());
    this.dflTicketId(model.getDflTicketId());
    this.lifecycleState(model.getLifecycleState());
    this.progressCompleted(model.getProgressCompleted());
    this.progressTotal(model.getProgressTotal());
    this.currentStage(model.getCurrentStage());
    this.errorCode(model.getErrorCode());
    this.errorMessage(model.getErrorMessage());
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

    


    
    @com.fasterxml.jackson.annotation.JsonProperty("enrichmentId")
    private final String enrichmentId;

    
    public String getEnrichmentId() {
        return enrichmentId;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("dflTicketId")
    private final String dflTicketId;

    
    public String getDflTicketId() {
        return dflTicketId;
    }

    /**
     **/
    public enum LifecycleState implements com.oracle.bmc.http.internal.BmcEnum {
        Queued("QUEUED"),
        Running("RUNNING"),
        Succeeded("SUCCEEDED"),
        Failed("FAILED"),
        Cancelled("CANCELLED"),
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
    
    @com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
    private final LifecycleState lifecycleState;

    
    public LifecycleState getLifecycleState() {
        return lifecycleState;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("progressCompleted")
    private final Integer progressCompleted;

    
    public Integer getProgressCompleted() {
        return progressCompleted;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("progressTotal")
    private final Integer progressTotal;

    
    public Integer getProgressTotal() {
        return progressTotal;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("currentStage")
    private final String currentStage;

    
    public String getCurrentStage() {
        return currentStage;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("errorCode")
    private final String errorCode;

    
    public String getErrorCode() {
        return errorCode;
    }


    
    @com.fasterxml.jackson.annotation.JsonProperty("errorMessage")
    private final String errorMessage;

    
    public String getErrorMessage() {
        return errorMessage;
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
        sb.append("OntologyEnrichmentJob(");
        sb.append("enrichmentId=").append(String.valueOf(this.enrichmentId));
        sb.append(", dflTicketId=").append(String.valueOf(this.dflTicketId));
        sb.append(", lifecycleState=").append(String.valueOf(this.lifecycleState));
        sb.append(", progressCompleted=").append(String.valueOf(this.progressCompleted));
        sb.append(", progressTotal=").append(String.valueOf(this.progressTotal));
        sb.append(", currentStage=").append(String.valueOf(this.currentStage));
        sb.append(", errorCode=").append(String.valueOf(this.errorCode));
        sb.append(", errorMessage=").append(String.valueOf(this.errorMessage));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OntologyEnrichmentJob)) {
            return false;
        }

        OntologyEnrichmentJob other = (OntologyEnrichmentJob) o;
        return java.util.Objects.equals(this.enrichmentId, other.enrichmentId) &&
            java.util.Objects.equals(this.dflTicketId, other.dflTicketId) &&
            java.util.Objects.equals(this.lifecycleState, other.lifecycleState) &&
            java.util.Objects.equals(this.progressCompleted, other.progressCompleted) &&
            java.util.Objects.equals(this.progressTotal, other.progressTotal) &&
            java.util.Objects.equals(this.currentStage, other.currentStage) &&
            java.util.Objects.equals(this.errorCode, other.errorCode) &&
            java.util.Objects.equals(this.errorMessage, other.errorMessage);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.enrichmentId == null ? 43 : this.enrichmentId.hashCode());
        result = (result * PRIME) + (this.dflTicketId == null ? 43 : this.dflTicketId.hashCode());
        result = (result * PRIME) + (this.lifecycleState == null ? 43 : this.lifecycleState.hashCode());
        result = (result * PRIME) + (this.progressCompleted == null ? 43 : this.progressCompleted.hashCode());
        result = (result * PRIME) + (this.progressTotal == null ? 43 : this.progressTotal.hashCode());
        result = (result * PRIME) + (this.currentStage == null ? 43 : this.currentStage.hashCode());
        result = (result * PRIME) + (this.errorCode == null ? 43 : this.errorCode.hashCode());
        result = (result * PRIME) + (this.errorMessage == null ? 43 : this.errorMessage.hashCode());
        return result;
    }


}
