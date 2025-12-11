package com.rnr.ddd.emoney;

import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.stream.Stream;
import com.rnr.ddd.emoney.domain.money.Currency;
import com.rnr.error.InvalidCurrency;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class CurrencyTest {

    @ParameterizedTest
    @MethodSource("incorrectCurrencies")
    void givenCurrencyData_whenInvalidCode_thenRaiseError(String code, String name) {
        assertThatExceptionOfType(InvalidCurrency.class)
                .isThrownBy(() -> Currency.of(code, name))
                .withMessage("Invalid code format: " + code);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  ", "\t", "\n"})
    void givenCurrencyData_whenEmptyCode_thenRaiseError(String currCode) {
        assertThatExceptionOfType(InvalidCurrency.class)
                .isThrownBy(() -> Currency.of(currCode, "Currency name"))
                .withMessage("Currency Code cannot be empty");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  ", "\t", "\n"})
    void givenCurrencyData_whenEmptyName_thenRaiseError(String currName) {
        assertThatExceptionOfType(InvalidCurrency.class)
                .isThrownBy(() -> Currency.of("XTC", currName))
                .withMessage("Currency name cannot be empty");
    }

    private static Stream<Arguments> incorrectCurrencies() {
        return Stream.of(
                Arguments.of("EU", "European currency"),
                Arguments.of("DOLLAR", "USD Dollars"),
                Arguments.of("Y", "Y Coin"));
    }

}
