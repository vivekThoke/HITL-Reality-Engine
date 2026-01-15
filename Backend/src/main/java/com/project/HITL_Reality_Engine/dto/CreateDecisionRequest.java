package com.project.HITL_Reality_Engine.dto;

import lombok.Data;
import lombok.NonNull;

@Data
public class CreateDecisionRequest {
    @NonNull
    private String domain;

    @NonNull
    private String aiModelName;

    @NonNull
    private String aiDecision;

    private Integer aiConfidence;

    private String aiReason;
}
