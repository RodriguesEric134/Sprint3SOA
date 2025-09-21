package com.fiap.sprint.domain.vo;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Value Object para representar um intervalo de datas.
 */
public class DateRange {

    private final LocalDate start;
    private final LocalDate end;

    public DateRange(LocalDate start, LocalDate end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("Datas não podem ser nulas");
        }
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("Data final não pode ser anterior à inicial");
        }
        this.start = start;
        this.end = end;
    }

    public LocalDate getStart() {
        return start;
    }

    public LocalDate getEnd() {
        return end;
    }

    public boolean contains(LocalDate date) {
        return (date.isEqual(start) || date.isAfter(start))
                && (date.isEqual(end) || date.isBefore(end));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DateRange that)) return false;
        return Objects.equals(start, that.start) &&
                Objects.equals(end, that.end);
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }

    @Override
    public String toString() {
        return start + " até " + end;
    }
}
