package com.rnr.ddd.emoney.error;

public class InvalidValue extends RuntimeException {

    public InvalidValue(String message) {
        super(message);
    }
}
