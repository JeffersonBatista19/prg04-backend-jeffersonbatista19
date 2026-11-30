package br.edu.ifba.prg04.backend.infrastructure.exception;

/**
 * Lançada quando um registro procurado não existe no banco.
 * O GlobalExceptionHandler transforma esta exceção em HTTP 404 (Not Found).
 *
 * @author Jefferson Batista
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
