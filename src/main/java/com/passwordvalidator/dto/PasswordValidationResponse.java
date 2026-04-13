package com.passwordvalidator.dto;

/**
 * DTO (Data Transfer Object) para resposta de validação de senha.
 */
public class PasswordValidationResponse {

    private boolean valid;
    private String message;

    public PasswordValidationResponse() {
    }

    public PasswordValidationResponse(boolean valid, String message) {
        this.valid = valid;
        this.message = message;
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
