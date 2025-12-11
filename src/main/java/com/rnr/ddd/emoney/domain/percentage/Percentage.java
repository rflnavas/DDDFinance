package com.rnr.ddd.emoney.domain.percentage;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
import com.rnr.ddd.emoney.error.InvalidValue;

public final class Percentage implements Comparable<Percentage> {

    private final BigDecimal value;

    private Percentage(double value) {
        if (value < 0 || value > 100) {
            throw new InvalidValue("Percentage must be between 0 and 1");
        }
        this.value = BigDecimal.valueOf(value/100.0).setScale(4, RoundingMode.DOWN);
    }

    public static Percentage of(double value) {
        return new Percentage(value);
    }

    public BigDecimal getValue() {
        return value;
    }

    @Override
    public int compareTo(Percentage o) {
        return this.value.compareTo(o.value);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Percentage that = (Percentage) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
