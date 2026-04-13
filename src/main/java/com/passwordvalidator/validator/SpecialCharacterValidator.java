package com.passwordvalidator.validator;

/**
 * Validador: Presença de pelo menos 1 caractere especial.
 * Caracteres especiais válidos: !@#$%^&*()-+
 */
public class SpecialCharacterValidator implements PasswordValidator {

    private static final String SPECIAL_CHARACTERS = "!@#$%^&*()-+";

    @Override
    public boolean validate(String password) {
        if (password == null || password.isEmpty()) {
            return false;
        }
        return password.chars()
                .anyMatch(c -> SPECIAL_CHARACTERS.indexOf(c) >= 0);
    }

    @Override
    public String getErrorMessage() {
        return "A senha deve conter pelo menos 1 caractere especial: " + SPECIAL_CHARACTERS;
    }
}
