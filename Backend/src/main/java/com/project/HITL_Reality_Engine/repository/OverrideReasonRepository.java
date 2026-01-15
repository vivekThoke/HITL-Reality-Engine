package com.project.HITL_Reality_Engine.repository;

import com.project.HITL_Reality_Engine.model.OverrideReason;
import org.hibernate.sql.ast.tree.expression.Over;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OverrideReasonRepository extends JpaRepository<OverrideReason, Long> {
}
