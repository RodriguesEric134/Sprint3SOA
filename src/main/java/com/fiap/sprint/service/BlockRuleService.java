package com.fiap.sprint.service;

import com.fiap.sprint.dto.response.BlockRuleResponse;

import java.util.List;

public interface BlockRuleService {

    List<BlockRuleResponse> findAllActive();

    BlockRuleResponse findByDomain(String domain);
}
