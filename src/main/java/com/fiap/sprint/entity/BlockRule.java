package com.fiap.sprint.entity;

import com.fiap.sprint.domain.enums.BlockRuleStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "block_rules")
public class BlockRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String domain;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BlockRuleStatus status = BlockRuleStatus.ATIVO;

    @Column(nullable = false, length = 500)
    private String motivo;

    @Column(nullable = false)
    private LocalDate dataExpiracao;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    // getters e setters
    public Long getId() { return id; }
    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }
    public BlockRuleStatus getStatus() { return status; }
    public void setStatus(BlockRuleStatus status) { this.status = status; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public LocalDate getDataExpiracao() { return dataExpiracao; }
    public void setDataExpiracao(LocalDate dataExpiracao) { this.dataExpiracao = dataExpiracao; }
    public Instant getCreatedAt() { return createdAt; }
}
