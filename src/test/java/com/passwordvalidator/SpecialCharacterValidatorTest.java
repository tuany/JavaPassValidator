package com.passwordvalidator.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("SpecialCharacterValidator Tests")
class SpecialCharacterValidatorTest {

    private final SpecialCharacterValidator validator = new SpecialCharacterValidator();

    @Test
    @DisplayName("Deve validar senha com caracteres especiais válidos")
    void shouldValidatePasswordWithValidSpecialCharacters() {
        assertTrue(validator.validate("Abcd1@efg"));
        assertTrue(validator.validate("Abcd1!efg"));
        assertTrue(validator.validate("Abcd1#efg"));
        assertTrue(validator.validate("Abcd1$efg"));
        assertTrue(validator.validate("Abcd1%efg"));
        assertTrue(validator.validate("Abcd1^efg"));
        assertTrue(validator.validate("Abcd1&efg"));
        assertTrue(validator.validate("Abcd1*efg"));
        assertTrue(validator.validate("Abcd1(efg"));
        assertTrue(validator.validate("Abcd1)efg"));
        assertTrue(validator.validate("Abcd1-efg"));
        assertTrue(validator.validate("Abcd1+efg"));
    }

    @Test
    @DisplayName("Deve rejeitar senha sem caracteres especiais")
    void shouldRejectPasswordWithoutSpecialCharacters() {
        assertFalse(validator.validate("Abcd1efgh"));
    }

    @Test
    @DisplayName("Deve rejeitar caracteres especiais inválidos")
    void shouldRejectInvalidSpecialCharacters() {
        assertFalse(validator.validate("Abcd1~efg"));
        assertFalse(validator.validate("Abcd1`efg"));
    }
}
