package com.passwordvalidator.validator;

/**
 * Interface base para validadores de senha.
 */
public interface PasswordValidator {

    /**
     * Valida um aspecto específico da senha.
     *
     * @param password senha a validar
     * @return true se a senha atende ao critério específico, false caso contrário
     */
    boolean validate(String password);

    /**
     * Retorna a mensagem de erro quando a validação falha.
     *
     * @return mensagem descritiva do erro
     */
    String getErrorMessage();
}
