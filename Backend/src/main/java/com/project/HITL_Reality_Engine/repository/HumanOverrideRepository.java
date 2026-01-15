package com.project.HITL_Reality_Engine.repository;


import com.project.HITL_Reality_Engine.model.HumanOverride;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HumanOverrideRepository extends JpaRepository<HumanOverride, Long> {
    boolean existsByDecision_DecisionIdAndHumanId(Long decisionId, String humanId);
}
