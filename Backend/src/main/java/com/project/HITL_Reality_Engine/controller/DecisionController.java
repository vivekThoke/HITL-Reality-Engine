package com.project.HITL_Reality_Engine.controller;

import com.project.HITL_Reality_Engine.dto.CreateDecisionRequest;
import com.project.HITL_Reality_Engine.model.Decision;
import com.project.HITL_Reality_Engine.repository.DecisionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/decisions")
@RequiredArgsConstructor
public class DecisionController {
    private final DecisionRepository decisionRepository;

    @PostMapping
    public ResponseEntity<Long> createDecision(@RequestBody CreateDecisionRequest request){
        Decision decision = Decision.builder()
                .domain(request.getDomain())
                .aiModelName(request.getAiModelName())
                .aiDecision(request.getAiDecision())
                .aiConfidence(request.getAiConfidence())
                .aiReason(request.getAiReason())
                .createdAt(LocalDateTime.now())
                .build();

        decisionRepository.save(decision);
        return ResponseEntity.ok(decision.getDecisionId());
    }
}
