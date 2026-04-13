package com.passwordvalidator.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("UniqueCharacterValidator Tests")
class UniqueCharacterValidatorTest {

    private final UniqueCharacterValidator validator = new UniqueCharacterValidator();

    @Test
    @DisplayName("Deve validar senha com caracteres únicos")
    void shouldValidatePasswordWithUniqueCharacters() {
        assertTrue(validator.validate("Abcd1@efg"));
    }

    @Test
    @DisplayName("Deve rejeitar senha com caracteres repetidos")
    void shouldRejectPasswordWithRepeatedCharacters() {
        assertFalse(validator.validate("Abcd1@eea"));  // 'a' repetido
        assertFalse(validator.validate("Abcd11@efg")); // '1' repetido
    }

    @Test
    @DisplayName("Deve rejeitar senha com espaços em branco")
    void shouldRejectPasswordWithWhitespace() {
        assertFalse(validator.validate("Abcd1@ef g"));
        assertFalse(validator.validate("Abcd1@ef\t"));
        assertFalse(validator.validate("Abcd1@ef\n"));
    }

    @Test
    @DisplayName("Deve rejeitar senha nula ou vazia")
    void shouldRejectNullOrEmptyPassword() {
        assertFalse(validator.validate(null));
        assertFalse(validator.validate(""));
    }
}
