package br.edu.ifba.prg04.backend.infrastructure.exception;

import java.io.Serial;

/**
 * @author Jefferson Batista
 * Desde v1.0.1
 * Classe para lançar exceções genéricas relacionadas a regras de negócio
 * (campo obrigatório vazio, e-mail repetido...).
 * O ApiExceptionHandler transforma esta exceção em HTTP 400 (Bad Request).
 *
 * Aula 20: completei a classe igual ao slide (serialVersionUID + os 4 construtores).
 */
public class BusinessException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public BusinessException() {
        super();
    }

    /** Cria a exceção com uma mensagem de erro. */
    public BusinessException(final String message) {
        super(message);
    }

    /** Cria a exceção a partir de outra exceção (a causa). */
    public BusinessException(final Throwable cause) {
        super(cause);
    }

    /**
     * Cria a exceção com mensagem e causa.
     *
     * @param message a mensagem de erro.
     * @param cause   a causa.
     */
    public BusinessException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
