package io.ethertale.webshopapp2.Exceptions;

public class RegisterUserAlreadyExists extends RuntimeException {
    public RegisterUserAlreadyExists() {}
    public RegisterUserAlreadyExists(String message) {
        super(message);
    }
}
