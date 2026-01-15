package com.project.HITL_Reality_Engine.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "override_reasons")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OverrideReason {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reasonId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReasonCategory category;

    @Column(nullable = false, length = 500)
    private String description;
}
