package com.project.HITL_Reality_Engine.controller;

import com.project.HITL_Reality_Engine.dto.CreateDecisionRequest;
import com.project.HITL_Reality_Engine.dto.DecisionResponse;
import com.project.HITL_Reality_Engine.model.Decision;
import com.project.HITL_Reality_Engine.repository.DecisionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/{id}")
    public ResponseEntity<DecisionResponse> getDecision(@PathVariable Long id){
        Decision decision = decisionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Decision with id not found"));

        return ResponseEntity.ok(
                DecisionResponse.builder()
                        .decisionId(decision.getDecisionId())
                        .domain(decision.getDomain())
                        .aiModelName(decision.getAiModelName())
                        .aiDecision(decision.getAiDecision())
                        .aiConfidence(decision.getAiConfidence())
                        .aiReason(decision.getAiReason())
                        .build()
        );
    }
}
