package io.ethertale.webshopapp2.Exceptions;

public class RegisterInvalidPassword extends RuntimeException {
  public RegisterInvalidPassword() {
  }

  public RegisterInvalidPassword(String message) {
        super(message);
    }
}
