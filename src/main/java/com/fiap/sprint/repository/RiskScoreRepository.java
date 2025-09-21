package com.fiap.sprint.repository;

import com.fiap.sprint.entity.RiskScore;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RiskScoreRepository extends JpaRepository<RiskScore, Long> {

    Optional<RiskScore> findTop1BySiteIdOrderByCalculatedAtDesc(Long siteId);
}
