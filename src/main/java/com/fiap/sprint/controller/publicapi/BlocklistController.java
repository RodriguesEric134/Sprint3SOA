package com.fiap.sprint.controller.publicapi;

import com.fiap.sprint.dto.response.BlockRuleResponse;
import com.fiap.sprint.service.BlockRuleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public/blocklist")
public class BlocklistController {

    private final BlockRuleService blockRuleService;

    public BlocklistController(BlockRuleService blockRuleService) {
        this.blockRuleService = blockRuleService;
    }

    /**
     * Retorna a lista completa de sites bloqueados.
     */
    @GetMapping
    public ResponseEntity<List<BlockRuleResponse>> getBlocklist() {
        return ResponseEntity.ok(blockRuleService.findAllActive());
    }

    /**
     * Retorna informações sobre um domínio específico.
     */
    @GetMapping("/{domain}")
    public ResponseEntity<BlockRuleResponse> getByDomain(@PathVariable String domain) {
        return ResponseEntity.ok(blockRuleService.findByDomain(domain));
    }
}
