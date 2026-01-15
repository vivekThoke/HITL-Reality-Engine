package com.project.HITL_Reality_Engine.dto;

import lombok.Data;

@Data
public class DecisionResponse {
    private Long decisionId;
    private String domain;
    private String aiModelName;
    private String aiDecision;
    private Integer aiConfidence;
    private String aiReason;
}


