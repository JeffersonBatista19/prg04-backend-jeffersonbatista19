package br.edu.ifba.prg04.backend.infrastructure.exception;

import java.io.Serial;

/**
 * Lançada quando um registro procurado não existe no banco.
 * O ApiExceptionHandler transforma esta exceção em HTTP 404 (Not Found).
 *
 * Aula 20: estende a BusinessException (é um tipo de erro de negócio),
 * mas com tratamento próprio, porque "não encontrado" é 404 e não 400.
 *
 * @author Jefferson Batista
 */
public class ResourceNotFoundException extends BusinessException {

    @Serial
    private static final long serialVersionUID = 1L;

    public ResourceNotFoundException(final String message) {
        super(message);
    }
}
