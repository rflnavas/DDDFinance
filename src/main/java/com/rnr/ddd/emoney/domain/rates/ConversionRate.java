package com.rnr.ddd.emoney.domain.rates;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
import com.rnr.ddd.emoney.domain.money.Currency;
import com.rnr.ddd.emoney.error.InvalidValue;

public final class ConversionRate {

    private final Currency baseCurrency;
    private final Currency quoteCurrency;
    private final BigDecimal rate;

    private ConversionRate(Currency baseCurrency, Currency quoteCurrency, double rate) {
        Objects.requireNonNull(baseCurrency, "Base currency cannot be null");
        Objects.requireNonNull(quoteCurrency, "Quote currency cannot be null");
        checkRate(rate);
        this.baseCurrency = baseCurrency;
        this.quoteCurrency = quoteCurrency;
        this.rate = configureBigDecimal(rate);
    }

    public static ConversionRate of(Currency baseCurrency, Currency quoteCurrency, double rate) {
        return new ConversionRate(baseCurrency, quoteCurrency, rate);
    }

    public Currency getBaseCurrency() {
        return baseCurrency;
    }

    public Currency getQuoteCurrency() {
        return quoteCurrency;
    }

    public BigDecimal getRate() {
        return rate;
    }

    @Override
    public String toString() {
        return "ConversionRate{" +
                "baseCurrency=" + baseCurrency +
                ", quoteCurrency=" + quoteCurrency +
                ", rate=" + rate +
                '}';
    }

    private void checkRate(double rate) {
        if (rate < 0) {
            throw new InvalidValue("Rate cannot be negative");
        }
    }
    private BigDecimal configureBigDecimal(double rate) {
        return BigDecimal.valueOf(rate).setScale(4, RoundingMode.HALF_UP);
    }
}
