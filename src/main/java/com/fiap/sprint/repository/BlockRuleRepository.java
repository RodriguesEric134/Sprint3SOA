package com.fiap.sprint.repository;

import com.fiap.sprint.domain.enums.BlockRuleStatus;
import com.fiap.sprint.entity.BlockRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BlockRuleRepository extends JpaRepository<BlockRule, Long> {

    List<BlockRule> findAllByStatusAndDataExpiracaoAfter(BlockRuleStatus status, LocalDate today);

    Optional<BlockRule> findByDomainIgnoreCaseAndStatus(String domain, BlockRuleStatus status);

    List<BlockRule> findByStatus(BlockRuleStatus status);
}
