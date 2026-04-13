package com.passwordvalidator.validator;

/**
 * Validador: Não possuir caracteres repetidos e sem espaços em branco.
 */
public class UniqueCharacterValidator implements PasswordValidator {

    @Override
    public boolean validate(String password) {
        if (password == null || password.isEmpty()) {
            return false;
        }

        // Verifica se contém espaços em branco
        if (password.matches(".*\\s.*")) {
            return false;
        }

        // Verifica caracteres únicos
        return password.length() == password.chars().distinct().count();
    }

    @Override
    public String getErrorMessage() {
        return "A senha não deve possuir caracteres repetidos ou espaços em branco";
    }
}
