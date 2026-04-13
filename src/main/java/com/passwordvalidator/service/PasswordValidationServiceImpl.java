package com.passwordvalidator.service;

import com.passwordvalidator.dto.PasswordValidationResponse;
import com.passwordvalidator.validator.PasswordValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Serviço de validação de senha com abordagem Strategy Pattern.
 */
@Service
public class PasswordValidationServiceImpl implements PasswordValidationService {

    private static final Logger logger = LoggerFactory.getLogger(PasswordValidationServiceImpl.class);
    private final List<PasswordValidator> validators;

    /**
     * Construtor com injeção de dependências.
     * Inicializa os validadores em uma sequência específica.
     *
     * Princípio aplicado: Dependency Injection (DI) para facilitar testes e manutenção
     */
    public PasswordValidationServiceImpl() {
        this.validators = initializeValidators();
    }

    /**
     * Inicializa a lista de validadores em uma ordem lógica.
     *
     * @return lista de validadores
     */
    private List<PasswordValidator> initializeValidators() {
        List<PasswordValidator> validatorList = new ArrayList<>();
        // Validadores são adicionados em ordem de prioridade para melhor UX
        validatorList.add(new com.passwordvalidator.validator.MinimumLengthValidator());
        validatorList.add(new com.passwordvalidator.validator.DigitValidator());
        validatorList.add(new com.passwordvalidator.validator.LowercaseValidator());
        validatorList.add(new com.passwordvalidator.validator.UppercaseValidator());
        validatorList.add(new com.passwordvalidator.validator.SpecialCharacterValidator());
        validatorList.add(new com.passwordvalidator.validator.UniqueCharacterValidator());
        return validatorList;
    }

    /**
     * Valida uma senha executando todos os validadores.
     *
     * @param password senha a validar (null-safe)
     * @return PasswordValidationResponse com resultado da validação
     */
    @Override
    public PasswordValidationResponse validate(String password) {
        // Log seguro: não registra a senha
        logger.info("Iniciando validação de senha");

        // Tratamento de null/vazio
        if (password == null || password.trim().isEmpty()) {
            String message = "A senha não pode estar vazia";
            logger.warn("Validação falhou: {}", message);
            return new PasswordValidationResponse(false, message);
        }

        // Executa cada validador até encontrar uma falha
        for (PasswordValidator validator : validators) {
            if (!validator.validate(password)) {
                String errorMessage = validator.getErrorMessage();
                logger.warn("Validação falhou: {}", errorMessage);
                return new PasswordValidationResponse(false, errorMessage);
            }
        }

        // Todas as validações passaram
        logger.info("Senha validada com sucesso");
        return new PasswordValidationResponse(true, "Senha válida");
    }
}
