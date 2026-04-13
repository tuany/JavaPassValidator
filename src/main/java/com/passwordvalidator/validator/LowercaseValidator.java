package com.passwordvalidator.validator;

/**
 * Validador: Presença de pelo menos 1 letra minúscula.
 */
public class LowercaseValidator implements PasswordValidator {

    @Override
    public boolean validate(String password) {
        if (password == null || password.isEmpty()) {
            return false;
        }
        return password.matches(".*[a-z].*");
    }

    @Override
    public String getErrorMessage() {
        return "A senha deve conter pelo menos 1 letra minúscula (a-z)";
    }
}
