package com.fiap.sprint.domain.vo;

import java.util.Objects;

/**
 * Value Object para representar um domínio normalizado.
 */
public class DomainName {

    private final String value;

    public DomainName(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Domínio não pode ser nulo ou vazio");
        }
        this.value = normalize(value);
    }

    private String normalize(String input) {
        return input.trim().toLowerCase();
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DomainName that)) return false;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
