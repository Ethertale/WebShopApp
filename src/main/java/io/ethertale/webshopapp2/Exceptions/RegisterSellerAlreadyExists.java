package io.ethertale.webshopapp2.Exceptions;

public class RegisterSellerAlreadyExists extends RuntimeException {
    public RegisterSellerAlreadyExists() {
    }

    public RegisterSellerAlreadyExists(String message) {
        super(message);
    }
}
