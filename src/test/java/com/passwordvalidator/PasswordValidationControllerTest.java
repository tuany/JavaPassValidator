package com.passwordvalidator.controller;

import com.passwordvalidator.dto.PasswordValidationRequest;
import com.passwordvalidator.service.PasswordValidationService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("PasswordValidationController Integration Tests")
class PasswordValidationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PasswordValidationService validationService;

    @Test
    @DisplayName("Deve retornar 200 OK com validação bem sucedida")
    void shouldReturn200OkWithValidPassword() throws Exception {
        PasswordValidationRequest request = new PasswordValidationRequest("MyPasw1@bC");

        mockMvc.perform(post("/api/v1/password/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valid").value(true))
                .andExpect(jsonPath("$.message").value("Senha válida"));
    }

    @Test
    @DisplayName("Deve retornar 200 OK com validação falhada (mas senha válida)")
    void shouldReturn200OkWithInvalidPassword() throws Exception {
        PasswordValidationRequest request = new PasswordValidationRequest("weak");

        mockMvc.perform(post("/api/v1/password/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valid").value(false));
    }

    @Test
    @DisplayName("Deve retornar 400 Bad Request para requisição sem senha")
    void shouldReturn400BadRequestForMissingPassword() throws Exception {
        mockMvc.perform(post("/api/v1/password/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Deve retornar 400 Bad Request para requisição com JSON inválido")
    void shouldReturn400BadRequestForInvalidJson() throws Exception {
        mockMvc.perform(post("/api/v1/password/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("invalid json"))
                .andExpect(status().isBadRequest());
    }
}
