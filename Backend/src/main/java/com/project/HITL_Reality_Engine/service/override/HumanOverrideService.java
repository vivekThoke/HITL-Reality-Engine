package com.project.HITL_Reality_Engine.service.override;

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
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class HumanOverrideService {

    private final DecisionRepository decisionRepository;
    private final HumanOverrideRepository humanOverrideRepository;
    private final OverrideReasonRepository overrideReasonRepository;
    private final OverrideReasonMappingRepository overrideReasonMappingRepository;

    public void submitOverride(CreateOverrideRequest request){

        if(humanOverrideRepository.existsByDecision_DecisionIdAndHumanId(
                request.getDecisionId(), request.getHumanId()
        )){
            throw new IllegalStateException("Decision already reviewed by human");
        }

        if(request.getReasonId().isEmpty()){
            throw new IllegalStateException("At least one reason is required");
        }

        Decision decision = decisionRepository.findById(request.getDecisionId())
                .orElseThrow(() -> new RuntimeException("Decision not found"));

        HumanOverride override = HumanOverride.builder()
                .decision(decision)
                .humanId(request.getHumanId())
                .overrideType(request.getOverrideType())
                .humanDecision(request.getHumanDecision())
                .confidenceLevel(request.getConfidenceLevel())
                .decisionTimeSeconds(request.getDecisionTimeSeconds())
                .createdAt(LocalDateTime.now())
                .build();

        humanOverrideRepository.save(override);

        for(Long reasonId : request.getReasonId()){
            OverrideReason reason = overrideReasonRepository.findById(reasonId)
                    .orElseThrow(() -> new RuntimeException("Reason not found"));

            overrideReasonMappingRepository.save(
                    OverrideReasonMapping.builder()
                            .humanOverride(override)
                            .overrideReason(reason)
                            .build()
            );
        }

    }

}
