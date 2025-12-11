package com.rnr.ddd.emoney.error;

public class InvalidCurrency extends RuntimeException {

  public InvalidCurrency(String message) {
    super(message);
  }

}
