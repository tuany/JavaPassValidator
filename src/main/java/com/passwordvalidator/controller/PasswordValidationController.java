package com.passwordvalidator.controller;

import com.passwordvalidator.dto.PasswordValidationRequest;
import com.passwordvalidator.dto.PasswordValidationResponse;
import com.passwordvalidator.service.PasswordValidationService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller REST para validação de senhas.
 */
@RestController
@RequestMapping("/api/v1/password")
public class PasswordValidationController {

    private static final Logger logger = LoggerFactory.getLogger(PasswordValidationController.class);

    private final PasswordValidationService validationService;

    /**
     * Construtor com injeção de dependência do serviço de validação.
     *
     * @param validationService serviço de validação de senha
     */
    @Autowired
    public PasswordValidationController(PasswordValidationService validationService) {
        this.validationService = validationService;
    }

    /**
     * Endpoint POST para validar uma senha.
     *
     * @param request PasswordValidationRequest contendo a senha
     * @return PasswordValidationResponse com resultado booleano e mensagem
     */
    @PostMapping("/validate")
    public ResponseEntity<PasswordValidationResponse> validatePassword(
            @Valid @RequestBody PasswordValidationRequest request) {

        logger.info("Requisição recebida para validação de senha");

        try {
            // Valida a senha usando o serviço
            PasswordValidationResponse response = validationService.validate(request.getPassword());

            // Retorna a resposta com status apropriado
            // Nota: 200 OK independentemente do resultado para não vazar informações
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Erro durante validação de senha", e);
            // Retorna erro genérico para não expor detalhes internos
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new PasswordValidationResponse(false, "Erro ao processar validação"));
        }
    }
}
