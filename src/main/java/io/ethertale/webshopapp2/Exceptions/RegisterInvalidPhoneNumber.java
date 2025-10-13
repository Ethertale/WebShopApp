package io.ethertale.webshopapp2.Exceptions;

public class RegisterInvalidPhoneNumber extends RuntimeException {
  public RegisterInvalidPhoneNumber() {
  }

  public RegisterInvalidPhoneNumber(String message) {
        super(message);
    }
}
