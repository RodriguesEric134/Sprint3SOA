package com.fiap.sprint.service;

import com.fiap.sprint.dto.request.ReviewRequest;
import com.fiap.sprint.dto.response.SiteResponse;

import java.util.List;

public interface SiteService {

    List<SiteResponse> findPendingSites();

    SiteResponse reviewSite(Long id, ReviewRequest request);
}
