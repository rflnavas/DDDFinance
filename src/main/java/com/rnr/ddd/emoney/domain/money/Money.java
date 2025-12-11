package com.rnr.ddd.emoney.domain.money;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
import com.rnr.ddd.emoney.domain.policies.NegativeValuePolicy;
import com.rnr.ddd.emoney.error.CurrencyMismatch;
import com.rnr.ddd.emoney.error.InvalidValue;

public final class Money implements Comparable<Money> {

    private final BigDecimal amount;

    private final Currency currency;

    private static final int SCALE = 2;

    private Money(double amount, Currency currency) {
        this(amount, currency,NegativeValuePolicy.FORBID_NEGATIVE);
    }

    private Money(double amount, Currency currency, NegativeValuePolicy negativeValuePolicy) {
        this(new BigDecimal(Double.toString(amount)), currency, negativeValuePolicy);
    }

    private Money(BigDecimal amount, Currency currency) {
        this(amount, currency, NegativeValuePolicy.FORBID_NEGATIVE);
    }

    private Money(BigDecimal amount, Currency currency, NegativeValuePolicy negativeValuePolicy) {
        validateMoney(amount, currency, negativeValuePolicy);
        this.amount = truncate(amount, SCALE);
        this.currency = currency;
    }

    private void validateMoney(BigDecimal amount, Currency currency, NegativeValuePolicy negativeValuePolicy) {
        if(currency == null) {
            throw new InvalidValue("Currency required");
        }
        negativeValuePolicy.validate(amount);
    }

    public static BigDecimal truncate(BigDecimal value, int scale) {
        return value.setScale(scale, RoundingMode.DOWN);
    }

    public static Money of(double amount, Currency currency) {
        return new Money(amount, currency);
    }

    public static Money of(BigDecimal amount, Currency currency) {
        return new Money(amount, currency);
    }

    public static Money zero(Currency currency) {
        return Money.of(BigDecimal.ZERO, currency);
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Currency getCurrency() {
        return currency;
    }

    public Money add(Money otherMoney) {
        checkNullMoney(otherMoney);
        return new Money(this.amount.add(otherMoney.amount).doubleValue(), otherMoney.getCurrency());
    }

    public Money substract(Money money) {
        return substract(money, NegativeValuePolicy.FORBID_NEGATIVE);
    }

    public Money substract(Money money, NegativeValuePolicy negativeValuePolicy) {
        checkNullMoney(money);
        BigDecimal result = this.amount.subtract(money.amount);
        negativeValuePolicy.validate(result);
        return new Money(result, money.getCurrency());
    }

    public Money multiply(double factor) {
        checkFactorNotNegative(factor);
        return new Money(
                this.amount.multiply(new BigDecimal(Double.toString(factor))),
                this.getCurrency());
    }

    public Money divide(double factor) {
        checkFactorNotNegative(factor);
        if(factor == 0) {
            throw new InvalidValue("Division by zero is not allowed");
        }
        BigDecimal result = this.amount.divide(BigDecimal.valueOf(factor), RoundingMode.DOWN);
        return new Money(result, this.getCurrency());
    }

    @Override
    public int compareTo(Money otherMoney) {
        checkNullMoney(otherMoney);
        if(!sameCurrencies(this, otherMoney)) {
            throw new CurrencyMismatch("Cannot perform comparison. Currency mismatch.");
        }
        return this.amount.compareTo(otherMoney.amount);
    }

    public static boolean sameCurrencies(Money money1, Money money2) {
        return money1.getCurrency().equals(money2.getCurrency());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Money money = (Money) o;
        return Objects.equals(amount, money.amount) && Objects.equals(currency, money.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, currency);
    }

    @Override
    public String toString() {
        return this.amount.toPlainString();
    }

    private static void checkNullMoney(Money otherMoney) {
        if(otherMoney == null) {
            throw new InvalidValue("Cannot operate with null Money");
        }
    }

    private static void checkFactorNotNegative(double factor) {
        if(factor < 0) {
            throw new InvalidValue("Factor cannot be negative");
        }
    }
}
