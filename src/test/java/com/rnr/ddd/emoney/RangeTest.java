package com.rnr.ddd.emoney;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import com.rnr.ddd.emoney.domain.money.Money;
import com.rnr.ddd.emoney.domain.money.MoneyRange;
import com.rnr.error.InvalidRange;
import org.junit.jupiter.api.Test;

class RangeTest {

    @Test
    void givenRange_whenMinOverMax_thenIsInvalidRange() {
        Money from = Money.of(200);
        Money to = Money.of(100);
        assertThatExceptionOfType(InvalidRange.class)
                .isThrownBy(() ->
                        new MoneyRange(from, to)
                )
                .withMessageContaining("Invalid Money Range: min should be less than or equal to max");
    }

    @Test
    void givenRange_whenValueIsInRange_thenSuccess() {
        MoneyRange range = new MoneyRange(Money.of(100), Money.of(200));
        assertThat(range.contains(Money.of(150))).isTrue();
    }

}
