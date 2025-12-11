package com.rnr.ddd.emoney.domain.money;

import java.util.Objects;
import java.util.regex.Pattern;

import com.rnr.ddd.emoney.DataUtils;
import com.rnr.ddd.emoney.error.InvalidCurrency;


public final class Currency {

    private static final Pattern CURRENCY_CODE_PATTERN = Pattern.compile("^[A-Z]{3}$");
    private final String code;
    private final String name;

    private Currency(String code, String name) {
        if(DataUtils.isEmpty(code)) {
            throw new InvalidCurrency("Currency Code cannot be empty");
        }
        if(DataUtils.isEmpty(name)) {
            throw new InvalidCurrency("Currency name cannot be empty");
        }
        if(!CURRENCY_CODE_PATTERN.matcher(code).matches()) {
            throw new InvalidCurrency("Invalid code format: " + code);
        }
        this.code = code;
        this.name = name;
    }

    public static Currency of(String currency, String name) {
        return new Currency(currency, name);
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Currency currency = (Currency) o;
        return Objects.equals(code, currency.code);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(code);
    }
}
