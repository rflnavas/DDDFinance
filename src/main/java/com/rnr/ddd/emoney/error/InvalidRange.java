package com.rnr.ddd.emoney.error;

public class InvalidRange extends RuntimeException {

    public InvalidRange(String message) {
        super(message);
    }
}
