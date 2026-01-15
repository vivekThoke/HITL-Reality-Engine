package com.project.HITL_Reality_Engine.dto;

import com.project.HITL_Reality_Engine.model.ReasonCategory;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ReasonsResponse {
    private ReasonCategory reasonCategory;
    private String description;
}
