package com.rnr.ddd.emoney.error;

public class CurrencyMismatch extends RuntimeException {
    public CurrencyMismatch(String message) {
        super(message);
    }
}
