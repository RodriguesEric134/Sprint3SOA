package com.fiap.sprint.controller.citizen;

import com.fiap.sprint.dto.request.ReportRequest;
import com.fiap.sprint.dto.response.ReportResponse;
import com.fiap.sprint.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/citizen/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    /**
     * Cria uma nova denúncia de site de apostas.
     */
    @PostMapping
    public ResponseEntity<ReportResponse> createReport(@Valid @RequestBody ReportRequest request) {
        ReportResponse created = reportService.createReport(request);
        // location: /api/citizen/reports/{id}
        return ResponseEntity
                .created(URI.create("/api/citizen/reports/" + created.id()))
                .body(created);
    }

    /**
     * Busca uma denúncia específica pelo ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ReportResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(reportService.getById(id));
    }

    /**
     * Lista denúncias (opcionalmente filtrando por domínio).
     * Ex.: /api/citizen/reports?domain=site-exemplo.com
     */
    @GetMapping
    public ResponseEntity<List<ReportResponse>> list(
            @RequestParam(value = "domain", required = false) String domain) {
        return ResponseEntity.ok(reportService.list(domain));
    }
}
