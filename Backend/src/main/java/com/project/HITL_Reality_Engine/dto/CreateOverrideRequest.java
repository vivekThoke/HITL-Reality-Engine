package com.project.HITL_Reality_Engine.dto;

import com.project.HITL_Reality_Engine.model.OverrideType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NonNull;

import java.util.List;

@Data
public class CreateOverrideRequest {
    @NonNull
    private Long decisionId;

    @NonNull
    private String humanId;

    @NonNull
    private OverrideType overrideType;

    @NonNull
    private String humanDecision;

    @NonNull
    private Integer confidenceLevel;

    private Long decisionTimeSeconds;

    private List<Long> reasonId;

    private String comment;

}
