package com.passwordvalidator.validator;

/**
 * Validador: Presença de pelo menos 1 letra maiúscula.
 */
public class UppercaseValidator implements PasswordValidator {

    @Override
    public boolean validate(String password) {
        if (password == null || password.isEmpty()) {
            return false;
        }
        return password.matches(".*[A-Z].*");
    }

    @Override
    public String getErrorMessage() {
        return "A senha deve conter pelo menos 1 letra maiúscula (A-Z)";
    }
}
