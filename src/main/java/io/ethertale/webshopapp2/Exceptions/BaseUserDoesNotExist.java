package io.ethertale.webshopapp2.Exceptions;

public class BaseUserDoesNotExist extends RuntimeException {
    public BaseUserDoesNotExist() {
    }

    public BaseUserDoesNotExist(String message) {
        super(message);
    }
}
