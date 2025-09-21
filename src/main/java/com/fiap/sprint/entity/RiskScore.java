package com.fiap.sprint.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "risk_scores")
public class RiskScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer score; // 0..100

    @Column(nullable = false, updatable = false)
    private Instant calculatedAt = Instant.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "site_id", nullable = false)
    private Site site;

    // getters e setters
    public Long getId() { return id; }
    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
    public Instant getCalculatedAt() { return calculatedAt; }
    public Site getSite() { return site; }
    public void setSite(Site site) { this.site = site; }
}
