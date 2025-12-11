package com.rnr.ddd.emoney.service;

import com.rnr.ddd.emoney.domain.money.Money;
import com.rnr.ddd.emoney.domain.rates.ConversionRate;

public interface ConversionRateService {
    Money calculateFromBaseCurrency(Money money, ConversionRate conversionRate);
    Money calculateFromQuotedCurrency(Money money, ConversionRate conversionRate);
}
