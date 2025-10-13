package io.ethertale.webshopapp2.Exceptions;

public class BaseSellerDoesNotExist extends RuntimeException {
    public BaseSellerDoesNotExist() {
    }

    public BaseSellerDoesNotExist(String message) {
        super(message);
    }
}
