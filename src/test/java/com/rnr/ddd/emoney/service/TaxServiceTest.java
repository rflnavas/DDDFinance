package com.rnr.ddd.emoney.service;

import static org.junit.jupiter.api.Assertions.*;

import com.rnr.domain.money.Money;
import com.rnr.domain.percentage.Percentage;
import com.rnr.service.TaxService;
import org.junit.jupiter.api.Test;

class TaxServiceTest {

    @Test
    void testCalculateTax_CA() {
        TaxService taxService = new TaxService();
        var money = Money.of(100.00);
        var tax = taxService.calculateTax(money, "CA");
        assertEquals(Money.of(7.50).getAmount(), tax.getAmount());
    }

    @Test
    void testCalculateTotalWithTax() {
        TaxService taxService = new TaxService();
        var money = Money.of(200.00);
        var percentage = Percentage.of(21);
        var totalWithTax = taxService.calculateTotalWithTax(money, percentage);
        assertEquals(Money.of(242.00).getAmount(), totalWithTax.getAmount());
    }

    @Test
    void testCalculateTotalWithTax2() {
        TaxService taxService = new TaxService();
        var money = Money.of(100.00);
        var percentage = Percentage.of(16.25);
        var totalWithTax = taxService.calculateTotalWithTax(money, percentage);
        assertEquals(Money.of(116.25).getAmount(), totalWithTax.getAmount());
    }

}