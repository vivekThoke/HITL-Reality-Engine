package com.project.HITL_Reality_Engine.service.decision;

import com.project.HITL_Reality_Engine.dto.CreateDecisionRequest;
import com.project.HITL_Reality_Engine.model.Decision;
import com.project.HITL_Reality_Engine.repository.DecisionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DecisionService {
    private final DecisionRepository decisionRepository;

    public Long createDecision(CreateDecisionRequest request){
        Decision decision = Decision.builder()
                .domain(request.getDomain())
                .aiModelName(request.getAiModelName())
                .aiDecision(request.getAiDecision())
                .aiConfidence(request.getAiConfidence())
                .aiReason(request.getAiReason())
                .createdAt(LocalDateTime.now())
                .build();

        decisionRepository.save(decision);
        return decision.getDecisionId();
    }

    public Decision getDecision(Long id){
        return decisionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Decision not found"));
    }
}
