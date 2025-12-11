package com.rnr.ddd.emoney.error;


public class SubstractionNotAllowed extends RuntimeException {

    private final double quantity;

    public SubstractionNotAllowed(String message, Number quantity) {
        super(message);
        this.quantity = quantity.doubleValue();
    }

    public double getQuantity() {
        return quantity;
    }
}
