package com.fiap.sprint.rules;

import java.util.Set;
import java.util.regex.Pattern;

/**
 * Calculadora de pontuação de risco (0..100) para um domínio.
 * Não acessa banco nem integrações externas — apenas aplica regras/ponderações
 * com base em sinais já calculados por serviços superiores.
 *
 * Use esta classe em um Service que:
 *  - conte denúncias totais e recentes (ex.: últimos 30 dias),
 *  - identifique TLD suspeito,
 *  - verifique match em listas conhecidas (blacklist/seed),
 *  - estime idade do domínio (se disponível),
 *  - detecte palavras-chave de apostas no domínio.
 */
public class RiskScoreCalculator {

    // Pesos base (ajuste fino conforme calibração)
    private static final int WEIGHT_TOTAL_REPORTS      = 30; // impacto do volume total de denúncias
    private static final int WEIGHT_RECENT_REPORTS     = 25; // denúncias recentes (ex.: 30 dias) pesam mais
    private static final int WEIGHT_SUSPICIOUS_TLD     = 10; // TLD "exótico" ou frequentemente abusado
    private static final int WEIGHT_BLACKLIST_MATCH    = 25; // bateu em blacklist/seed confiável
    private static final int WEIGHT_YOUNG_DOMAIN       = 10; // domínio muito jovem (ex.: < 90 dias)
    private static final int WEIGHT_GAMBLING_KEYWORDS  = 10; // contém palavras típicas (bet, odds, etc.)

    // Parâmetros de normalização
    private static final int MAX_TOTAL_REPORTS_FOR_SCORE  = 20; // satura a partir deste volume
    private static final int MAX_RECENT_REPORTS_FOR_SCORE = 10; // satura a partir deste volume
    private static final int YOUNG_DOMAIN_DAYS_THRESHOLD  = 90; // < 90 dias conta como jovem

    private static final Set<String> SUSPICIOUS_TLDS = Set.of(
            "xyz", "top", "click", "link", "win", "vip", "casino", "bet"
    );

    private static final Pattern GAMBLING_KEYWORDS = Pattern.compile(
            "(bet|aposta|casino|cassino|odds|stake|spin|slot|bingo|poker|365|pixbet|1xbet|betano)",
            Pattern.CASE_INSENSITIVE
    );

    /**
     * Calcula um score 0..100 com base nos sinais informados.
     *
     * @param domain               domínio canônico (sem protocolo, minúsculo)
     * @param totalReports         total de denúncias históricas para o domínio
     * @param recentReports        denúncias recentes (ex.: últimos 30 dias)
     * @param isBlacklisted        true se bateu em lista confiável (seed/blacklist)
     * @param domainAgeDays        idade aproximada do domínio em dias (ou -1 se desconhecido)
     * @return score de risco (0..100)
     */
    public int calculateScore(
            String domain,
            int totalReports,
            int recentReports,
            boolean isBlacklisted,
            int domainAgeDays
    ) {
        String d = normalizeDomain(domain);

        int score = 0;

        // 1) Volume total de denúncias (curva que satura)
        int totalClamped = clamp(totalReports, 0, MAX_TOTAL_REPORTS_FOR_SCORE);
        score += scale(totalClamped, MAX_TOTAL_REPORTS_FOR_SCORE, WEIGHT_TOTAL_REPORTS);

        // 2) Denúncias recentes (peso maior)
        int recentClamped = clamp(recentReports, 0, MAX_RECENT_REPORTS_FOR_SCORE);
        score += scale(recentClamped, MAX_RECENT_REPORTS_FOR_SCORE, WEIGHT_RECENT_REPORTS);

        // 3) TLD suspeito
        if (hasSuspiciousTld(d)) {
            score += WEIGHT_SUSPICIOUS_TLD;
        }

        // 4) Blacklist
        if (isBlacklisted) {
            score += WEIGHT_BLACKLIST_MATCH;
        }

        // 5) Domínio jovem
        if (domainAgeDays >= 0 && domainAgeDays < YOUNG_DOMAIN_DAYS_THRESHOLD) {
            score += WEIGHT_YOUNG_DOMAIN;
        }

        // 6) Palavras-chave de apostas no domínio
        if (hasGamblingKeywords(d)) {
            score += WEIGHT_GAMBLING_KEYWORDS;
        }

        // Garante limite 0..100
        return clamp(score, 0, 100);
    }

    /** Normaliza domínio (trim + lower) e remove prefixos comuns. */
    private String normalizeDomain(String domain) {
        if (domain == null) return "";
        String d = domain.trim().toLowerCase();
        if (d.startsWith("http://"))  d = d.substring(7);
        if (d.startsWith("https://")) d = d.substring(8);
        if (d.startsWith("www."))     d = d.substring(4);
        // remove trailings de path se vierem
        int slash = d.indexOf('/');
        if (slash > 0) d = d.substring(0, slash);
        return d;
    }

    /** Verifica se o TLD (último rótulo) está na lista de TLDs suspeitos. */
    private boolean hasSuspiciousTld(String domain) {
        int lastDot = domain.lastIndexOf('.');
        if (lastDot <= 0 || lastDot == domain.length() - 1) return false;
        String tld = domain.substring(lastDot + 1);
        return SUSPICIOUS_TLDS.contains(tld);
    }

    /** Verifica se o domínio contém termos comuns de apostas. */
    private boolean hasGamblingKeywords(String domain) {
        return GAMBLING_KEYWORDS.matcher(domain).find();
    }

    /** Escala linearmente um valor para um peso máximo. */
    private int scale(int value, int maxValue, int weight) {
        if (maxValue <= 0) return 0;
        double ratio = Math.min(1.0, Math.max(0.0, (double) value / (double) maxValue));
        return (int) Math.round(ratio * weight);
    }

    /** Limita um inteiro ao intervalo [min, max]. */
    private int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }
}
