package com.passwordvalidator.service;

import com.passwordvalidator.dto.PasswordValidationResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("PasswordValidationServiceImpl Integration Tests")
class PasswordValidationServiceImplTest {

    private PasswordValidationService service;

    @BeforeEach
    void setUp() {
        service = new PasswordValidationServiceImpl();
    }

    @Test
    @DisplayName("Deve validar senha correta com todos os critérios")
    void shouldValidateCorrectPassword() {
        PasswordValidationResponse response = service.validate("MyPasw1@bC");
        assertTrue(response.isValid());
        assertEquals("Senha válida", response.getMessage());
    }

    @Test
    @DisplayName("Deve rejeitar senha muito curta")
    void shouldRejectShortPassword() {
        PasswordValidationResponse response = service.validate("Pass1@");
        assertFalse(response.isValid());
        assertTrue(response.getMessage().contains("mínimo"));
    }

    @Test
    @DisplayName("Deve rejeitar senha sem dígito")
    void shouldRejectPasswordWithoutDigit() {
        PasswordValidationResponse response = service.validate("MyPassword@");
        assertFalse(response.isValid());
        assertTrue(response.getMessage().contains("dígito"));
    }

    @Test
    @DisplayName("Deve rejeitar senha sem letra minúscula")
    void shouldRejectPasswordWithoutLowercase() {
        PasswordValidationResponse response = service.validate("MYPASS123@");
        assertFalse(response.isValid());
        assertTrue(response.getMessage().contains("minúscula"));
    }

    @Test
    @DisplayName("Deve rejeitar senha sem letra maiúscula")
    void shouldRejectPasswordWithoutUppercase() {
        PasswordValidationResponse response = service.validate("mypass123@");
        assertFalse(response.isValid());
        assertTrue(response.getMessage().contains("maiúscula"));
    }

    @Test
    @DisplayName("Deve rejeitar senha sem caractere especial")
    void shouldRejectPasswordWithoutSpecialCharacter() {
        PasswordValidationResponse response = service.validate("MyPassword123");
        assertFalse(response.isValid());
        assertTrue(response.getMessage().contains("especial"));
    }

    @Test
    @DisplayName("Deve rejeitar senha com caracteres repetidos")
    void shouldRejectPasswordWithRepeatedCharacters() {
        PasswordValidationResponse response = service.validate("MyPaasss1@");
        assertFalse(response.isValid());
        assertTrue(response.getMessage().contains("repetidos"));
    }

    @Test
    @DisplayName("Deve rejeitar senha com espaços em branco")
    void shouldRejectPasswordWithWhitespace() {
        PasswordValidationResponse response = service.validate("MyPass 123@");
        assertFalse(response.isValid());
        assertTrue(response.getMessage().contains("espaço"));
    }

    @Test
    @DisplayName("Deve rejeitar senha vazia")
    void shouldRejectEmptyPassword() {
        PasswordValidationResponse response = service.validate("");
        assertFalse(response.isValid());
        assertTrue(response.getMessage().contains("vazia"));
    }

    @Test
    @DisplayName("Deve rejeitar senha nula")
    void shouldRejectNullPassword() {
        PasswordValidationResponse response = service.validate(null);
        assertFalse(response.isValid());
        assertTrue(response.getMessage().contains("vazia"));
    }

    @Test
    @DisplayName("Deve validar sen ha com 9 caracteres exatos")
    void shouldValidatePasswordWithExactly9Characters() {
        PasswordValidationResponse response = service.validate("MyPasw1@b");
        assertTrue(response.isValid());
    }

    @Test
    @DisplayName("Deve validar senha com múltiplos caracteres especiais")
    void shouldValidatePasswordWithMultipleSpecialCharacters() {
        PasswordValidationResponse response = service.validate("MyPa$w1@bC");
        assertTrue(response.isValid());
    }
}
