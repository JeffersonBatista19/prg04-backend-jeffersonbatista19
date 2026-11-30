package br.edu.ifba.prg04.backend.infrastructure.exception;

/**
 * Lançada quando os dados enviados quebram uma regra de negócio
 * (campo obrigatório vazio, e-mail repetido...).
 * O GlobalExceptionHandler transforma esta exceção em HTTP 400 (Bad Request).
 *
 * @author Jefferson Batista
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }
}
