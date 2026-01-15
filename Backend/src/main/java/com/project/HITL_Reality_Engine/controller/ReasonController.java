package com.project.HITL_Reality_Engine.controller;

import com.project.HITL_Reality_Engine.dto.ReasonsResponse;
import com.project.HITL_Reality_Engine.model.OverrideReason;
import com.project.HITL_Reality_Engine.model.OverrideReasonMapping;
import com.project.HITL_Reality_Engine.repository.OverrideReasonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reasons")
@RequiredArgsConstructor
public class ReasonController {

    private final OverrideReasonRepository reason;

    @GetMapping
    public List<ReasonsResponse> getAllReasons(){
        List<OverrideReason> reasons = reason.findAll();

        return reasons.
                stream().
                map(res -> ReasonsResponse.builder()
                .reasonCategory(res.getCategory())
                .description(res.getDescription())
                        .build()).toList();
    }
}
