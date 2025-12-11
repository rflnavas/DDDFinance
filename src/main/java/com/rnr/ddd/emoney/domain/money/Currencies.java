package com.rnr.ddd.emoney.domain.money;

/**
 * Default pre-built currencies
 */
public enum Currencies {
    EURO(Currency.of("EUR", "Euro")),
    DOLLAR(Currency.of("USD", "United States Dollar"));

    private final Currency currency;
    Currencies(Currency currency) {
        this.currency = currency;
    }

    public Currency getCurrency() {
        return currency;
    }
}
