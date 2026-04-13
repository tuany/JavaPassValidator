package com.passwordvalidator.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO (Data Transfer Object) para requisição de validação de senha.
 */
public class PasswordValidationRequest {

    @NotBlank(message = "A senha não pode estar vazia")
    private String password;

    public PasswordValidationRequest() {
    }

    public PasswordValidationRequest(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
