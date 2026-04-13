package com.passwordvalidator.validator;

/**
 * Validador: Presença de pelo menos 1 dígito.
 */
public class DigitValidator implements PasswordValidator {

    @Override
    public boolean validate(String password) {
        if (password == null || password.isEmpty()) {
            return false;
        }
        return password.matches(".*\\d.*");
    }

    @Override
    public String getErrorMessage() {
        return "A senha deve conter pelo menos 1 dígito (0-9)";
    }
}
