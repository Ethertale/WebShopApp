package io.ethertale.webshopapp2.Exceptions;

public class RegisterInvalidEmail extends RuntimeException {
    public RegisterInvalidEmail() {
    }

    public RegisterInvalidEmail(String message) {
        super(message);
    }
}
