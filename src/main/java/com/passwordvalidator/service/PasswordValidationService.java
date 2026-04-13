package com.passwordvalidator.service;

import com.passwordvalidator.dto.PasswordValidationResponse;

/**
 * Interface do serviço de validação de senha.
 */
public interface PasswordValidationService {

    /**
     * Valida uma senha conforme os critérios estabelecidos.
     *
     * @param password senha a ser validada
     * @return PasswordValidationResponse contendo o resultado e mensagem
     */
    PasswordValidationResponse validate(String password);
}
