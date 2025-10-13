package io.ethertale.webshopapp2.Exceptions;

public class RegisterInvalidName extends RuntimeException {
    public RegisterInvalidName(String message) {
        super(message);
    }
}
