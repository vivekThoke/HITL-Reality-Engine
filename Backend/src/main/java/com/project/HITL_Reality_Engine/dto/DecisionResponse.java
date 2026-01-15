package com.project.HITL_Reality_Engine.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DecisionResponse {
    private Long decisionId;
    private String domain;
    private String aiModelName;
    private String aiDecision;
    private Integer aiConfidence;
    private String aiReason;
}


