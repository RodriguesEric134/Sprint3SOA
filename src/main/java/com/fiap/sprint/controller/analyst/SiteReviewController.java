package com.fiap.sprint.controller.analyst;

import com.fiap.sprint.dto.request.ReviewRequest;
import com.fiap.sprint.dto.response.SiteResponse;
import com.fiap.sprint.service.SiteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analyst/sites")
public class SiteReviewController {

    private final SiteService siteService;

    public SiteReviewController(SiteService siteService) {
        this.siteService = siteService;
    }

    // Listar todos os sites pendentes de revisão
    @GetMapping("/pending")
    public ResponseEntity<List<SiteResponse>> listPendingSites() {
        return ResponseEntity.ok(siteService.findPendingSites());
    }

    // Revisar e atualizar status de um site
    @PostMapping("/{id}/review")
    public ResponseEntity<SiteResponse> reviewSite(
            @PathVariable Long id,
            @RequestBody ReviewRequest request) {

        SiteResponse updated = siteService.reviewSite(id, request);
        return ResponseEntity.ok(updated);
    }
}
