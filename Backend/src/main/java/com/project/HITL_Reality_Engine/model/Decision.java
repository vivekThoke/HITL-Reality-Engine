package com.project.HITL_Reality_Engine.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "decisions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Decision {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long decisionId;

    @Column(nullable = false)
    private String domain;

    @Column(nullable = false)
    private String aiModelName;

    @Column(nullable = false)
    private String aiDecision;

    @Column(nullable = false)
    private Integer aiConfidence;

    @Column(length = 1000)
    private String aiReason;

    @Column(nullable = false)
    private LocalDateTime createdAt;

}
