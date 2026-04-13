package com.passwordvalidator.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("DigitValidator Tests")
class DigitValidatorTest {

    private final DigitValidator validator = new DigitValidator();

    @Test
    @DisplayName("Deve validar senha com dígito")
    void shouldValidatePasswordWithDigit() {
        assertTrue(validator.validate("Abcd1@efg"));
    }

    @Test
    @DisplayName("Deve rejeitar senha sem dígito")
    void shouldRejectPasswordWithoutDigit() {
        assertFalse(validator.validate("Abcd@efgh"));
    }

    @Test
    @DisplayName("Deve rejeitar senha nula ou vazia")
    void shouldRejectNullOrEmptyPassword() {
        assertFalse(validator.validate(null));
        assertFalse(validator.validate(""));
    }
}
