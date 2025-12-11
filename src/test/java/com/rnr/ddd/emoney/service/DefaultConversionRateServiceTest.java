package com.rnr.ddd.emoney.service;

import static org.assertj.core.api.Assertions.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import com.rnr.ddd.emoney.domain.money.Currency;
import com.rnr.ddd.emoney.domain.money.Money;
import com.rnr.ddd.emoney.domain.rates.ConversionRate;
import org.junit.jupiter.api.Test;

class DefaultConversionRateServiceTest {

    private final ConversionRateService conversionRateService = new DefaultConversionRateService();

    @Test
    void givenMoneyAmount_whenApplyConversionRate_thenConvertedToBaseCurrency() {
        Currency euro = Currency.of("EUR", "Euro");
        Currency dollar = Currency.of("USD", "United States Dollar");
        Money originalAmount = Money.of(100);
        BigDecimal rate = BigDecimal.valueOf(1.10);
        ConversionRate conversionRate = ConversionRate.of(euro, dollar, rate.doubleValue());
        BigDecimal expectedResult = originalAmount.getAmount().multiply(rate);
        Money moneyToDollars = conversionRateService.calculateFromBaseCurrency(originalAmount, conversionRate);
        assertThatComparable(moneyToDollars.getAmount()).isEqualByComparingTo(expectedResult);
    }

    @Test
    void givenMoneyAmount_whenApplyConversionRate_thenConvertedToQuotedCurrency() {
        Currency euro = Currency.of("EUR", "Euro");
        Currency dollar = Currency.of("USD", "United States Dollar");
        Money originalAmount = Money.of(100);
        BigDecimal rate = BigDecimal.valueOf(1.10);
        BigDecimal expectedResult = originalAmount.getAmount().divide(rate, 2, RoundingMode.HALF_UP);
        ConversionRate conversionRate = ConversionRate.of(euro, dollar, rate.doubleValue());
        Money moneyToEuro = conversionRateService.calculateFromQuotedCurrency(originalAmount, conversionRate);
        assertThatComparable(moneyToEuro.getAmount()).isEqualByComparingTo(expectedResult);
    }
}
