package com.fiap.sprint.service;

import com.fiap.sprint.dto.request.ReportRequest;
import com.fiap.sprint.dto.response.ReportResponse;

import java.util.List;

public interface ReportService {

    ReportResponse createReport(ReportRequest request);

    ReportResponse getById(Long id);

    List<ReportResponse> list(String domainFilter);
}
