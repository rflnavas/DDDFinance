package com.rnr.ddd.emoney.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import com.rnr.ddd.emoney.domain.money.Money;
import com.rnr.ddd.emoney.domain.rates.ConversionRate;

public class DefaultConversionRateService implements ConversionRateService {
    @Override
    public Money calculateFromBaseCurrency(Money money, ConversionRate conversionRate) {
        return Money.of(money.getAmount().multiply(conversionRate.getRate()), money.getCurrency());
    }

    @Override
    public Money calculateFromQuotedCurrency(Money money, ConversionRate conversionRate) {
        BigDecimal inverseRate = BigDecimal.ONE.divide(conversionRate.getRate(), 4, RoundingMode.HALF_UP);
        return Money.of(money.getAmount().multiply(inverseRate), money.getCurrency());
    }
}

