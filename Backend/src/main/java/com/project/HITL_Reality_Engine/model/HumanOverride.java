package com.project.HITL_Reality_Engine.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@Table(name = "human_overrides")
public class HumanOverride {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long overrideId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "decision_id", nullable = false)
    private Decision decision;

    @Column(nullable = false)
    private String humanId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OverrideType overrideType;

    @Column(nullable = false)
    private String humanDecision;

    @Column(nullable = false)
    private Integer confidenceLevel;

    @Column(nullable = false)
    private Long decisionTimeSeconds;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}
