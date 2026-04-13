package com.passwordvalidator.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("MinimumLengthValidator Tests")
class MinimumLengthValidatorTest {

    private final MinimumLengthValidator validator = new MinimumLengthValidator();

    @Test
    @DisplayName("Deve validar senha com exatamente 9 caracteres")
    void shouldValidatePasswordWithExactly9Characters() {
        assertTrue(validator.validate("Abcd1@efg"));
    }

    @Test
    @DisplayName("Deve validar senha com mais de 9 caracteres")
    void shouldValidatePasswordWithMoreThan9Characters() {
        assertTrue(validator.validate("Abcd1@efghijk"));
    }

    @Test
    @DisplayName("Deve rejeitar senha com menos de 9 caracteres")
    void shouldRejectPasswordWithLessThan9Characters() {
        assertFalse(validator.validate("Abcd1@ef"));
    }

    @Test
    @DisplayName("Deve rejeitar senha nula")
    void shouldRejectNullPassword() {
        assertFalse(validator.validate(null));
    }

    @Test
    @DisplayName("Deve retornar mensagem de erro apropriada")
    void shouldReturnProperErrorMessage() {
        String errorMessage = validator.getErrorMessage();
        assertNotNull(errorMessage);
        assertTrue(errorMessage.contains("9"));
    }
}
