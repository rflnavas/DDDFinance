package com.rnr.ddd.emoney;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import com.rnr.ddd.emoney.domain.money.Currencies;
import com.rnr.ddd.emoney.domain.money.Currency;
import com.rnr.ddd.emoney.domain.money.Money;
import com.rnr.ddd.emoney.domain.policies.NegativeValuePolicy;
import com.rnr.ddd.emoney.error.InvalidValue;
import com.rnr.ddd.emoney.error.SubstractionNotAllowed;
import org.junit.jupiter.api.Test;


class MoneyTest {

    static final String FACTOR_CANNOT_BE_NEGATIVE = "Factor cannot be negative";

    @Test
    void givenDoubleWithLotsOfDecimalHalfUpper_whenIsMoney_thenOnlyTwoDecimals() {
        Money money = Money.of(999.99999999, Currencies.EURO.getCurrency());
        assertEquals(Money.of(999.99, Currencies.EURO.getCurrency()), money);
    }

    @Test
    void givenDoubleWithLotsOfDecimalHalfLower_whenIsMoney_thenOnlyTwoDecimals() {
        Money money = Money.of(1000.2555555, Currencies.EURO.getCurrency());
        assertEquals(1000.25, money.getAmount().doubleValue());
    }

    @Test
    void givenSameAmount_whenComparingMoney_thenTheyAreEqual() {
        Money money = Money.of(100, Currencies.DOLLAR.getCurrency());
        assertEquals(100, money.getAmount().doubleValue());
    }

    @Test
    void givenDifferentAmounts_whenComparingMoney_thenTheyAreNotEqual() {
        Money money = Money.of(25, Currencies.DOLLAR.getCurrency());
        assertNotEquals(50, money.getAmount().doubleValue());
    }

    @Test
    void givenTwoMoney_whenAdding_thenCorrectResult() {
        Money money = Money.zero(Currency.of("EUR", "Euro"));
        money = money.add(Money.of(100, Currencies.EURO.getCurrency()));
        assertEquals(Money.of(100, Currencies.EURO.getCurrency()), money);
    }

    @Test
    void givenTwoMoney_whenSubstracting_thenCorrectResult() {
        Money money1 = Money.of(200, Currencies.EURO.getCurrency());
        Money money2 = Money.of(50, Currencies.EURO.getCurrency());
        Money result = money1.substract(money2);
        assertEquals(Money.of(150, Currencies.EURO.getCurrency()), result);
    }

    @Test
    void givenTwoMoney_whenSubstractingNotAllowingNegativeValues_thenError() {
        Money money1 = Money.of(1000, Currencies.EURO.getCurrency());
        Money money2 = Money.of(1333.33, Currencies.EURO.getCurrency());
        assertThatExceptionOfType(SubstractionNotAllowed.class)
                .isThrownBy(() ->
            money1.substract(money2))
            .withMessageContaining("Resulting amount cannot be negative")
            .satisfies( ex ->
                assertThat(ex.getQuantity()).isEqualTo(-333.33)
            );
    }

    @Test
    void givenTwoMoney_whenSubstractingAllowingNegativeValues_thenCorrectResult() {
        Money money1 = Money.of(1000, Currencies.EURO.getCurrency());
        Money money2 = Money.of(1333.33, Currencies.EURO.getCurrency());
        Money result = money1.substract(money2, NegativeValuePolicy.ALLOW_NEGATIVE);
        assertEquals(Money.of(-333.33, Currencies.EURO.getCurrency()), result);
    }

    @Test
    void givenMoney_whenMultiplyingByFactor_thenCorrectResult() {
        Money money = Money.of(250, Currencies.DOLLAR.getCurrency());
        Money result = money.multiply(0.21);
        assertEquals(Money.of(52.5, Currencies.DOLLAR.getCurrency()), result);
    }

    @Test
    void givenMoney_whenMultiplyingByNegativeFactor_thenError() {
        Money money = Money.of(250, Currencies.EURO.getCurrency());
        assertThatExceptionOfType(InvalidValue.class)
                .isThrownBy(() ->
                        money.multiply(-2))
                .withMessageContaining(FACTOR_CANNOT_BE_NEGATIVE);
    }

    @Test
    void givenMoney_whenDividingByFactor_thenCorrectResult() {
        Money money = Money.of(334, Currencies.DOLLAR.getCurrency());
        Money result = money.divide(3);
        assertEquals(Money.of(111.33, Currencies.DOLLAR.getCurrency()), result);
    }

    @Test
    void givenMoney_whenDividingByZeroFactor_thenError() {
        Money money = Money.of(333, Currencies.DOLLAR.getCurrency());
        assertThatExceptionOfType(InvalidValue.class)
                .isThrownBy(() ->
                        money.divide(0))
                .withMessageContaining("Division by zero is not allowed");
    }

    @Test
    void givenMoney_whenDividingByNegativeFactor_thenError() {
        Money money = Money.of(333, Currencies.DOLLAR.getCurrency());
        assertThatExceptionOfType(InvalidValue.class)
                .isThrownBy(() ->
                        money.divide(-3))
                .withMessageContaining(FACTOR_CANNOT_BE_NEGATIVE);
    }
}
