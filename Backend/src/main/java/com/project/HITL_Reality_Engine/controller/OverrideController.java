package com.project.HITL_Reality_Engine.controller;

import com.project.HITL_Reality_Engine.dto.CreateOverrideRequest;
import com.project.HITL_Reality_Engine.model.Decision;
import com.project.HITL_Reality_Engine.model.HumanOverride;
import com.project.HITL_Reality_Engine.model.OverrideReason;
import com.project.HITL_Reality_Engine.model.OverrideReasonMapping;
import com.project.HITL_Reality_Engine.repository.DecisionRepository;
import com.project.HITL_Reality_Engine.repository.HumanOverrideRepository;
import com.project.HITL_Reality_Engine.repository.OverrideReasonMappingRepository;
import com.project.HITL_Reality_Engine.repository.OverrideReasonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/overrides")
@RequiredArgsConstructor
public class OverrideController {

    private final DecisionRepository decisionRepository;
    private final HumanOverrideRepository humanOverrideRepository;
    private final OverrideReasonRepository overrideReasonRepository;
    private final OverrideReasonMappingRepository overrideReasonMappingRepository;

    @PostMapping
    public ResponseEntity<?> submitOverride(@RequestBody CreateOverrideRequest request){
        if(humanOverrideRepository.existsByDecision_DecisionIdAndHumanId(request.getDecisionId(), request.getHumanId())){
            return ResponseEntity.badRequest().body("Decision Already reviewed by human");
        }

        Decision decision = decisionRepository.findById(request.getDecisionId())
                .orElseThrow(() -> new RuntimeException("Decision not found"));

        HumanOverride humanOverride = HumanOverride.builder()
                .decision(decision)
                .humanId(request.getHumanId())
                .overrideType(request.getOverrideType())
                .humanDecision(request.getHumanDecision())
                .confidenceLevel(request.getConfidenceLevel())
                .decisionTimeSeconds(request.getDecisionTimeSeconds())
                .createdAt(LocalDateTime.now())
                .build();

        humanOverrideRepository.save(humanOverride);

        for (Long reasonId : request.getReasonId()){
            OverrideReason reason = overrideReasonRepository.findById(reasonId)
                    .orElseThrow(() -> new RuntimeException("Reason not found"));

            overrideReasonMappingRepository.save(
                    OverrideReasonMapping.builder()
                            .humanOverride(humanOverride)
                            .overrideReason(reason)
                            .build()
            );
        }

        return ResponseEntity.ok("Override recorded successfully");
    }
}
