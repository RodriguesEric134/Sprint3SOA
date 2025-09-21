package com.fiap.sprint.repository;

import com.fiap.sprint.entity.Incident;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Long> {

    List<Incident> findBySiteId(Long siteId);
}
