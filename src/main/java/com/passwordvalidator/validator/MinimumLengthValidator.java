package com.passwordvalidator.validator;

/**
 * Validador: Comprimento mínimo de 9 caracteres.
 */
public class MinimumLengthValidator implements PasswordValidator {

    private static final int MINIMUM_LENGTH = 9;

    @Override
    public boolean validate(String password) {
        if (password == null) {
            return false;
        }
        return password.length() >= MINIMUM_LENGTH;
    }

    @Override
    public String getErrorMessage() {
        return "A senha deve conter no mínimo " + MINIMUM_LENGTH + " caracteres";
    }
}
