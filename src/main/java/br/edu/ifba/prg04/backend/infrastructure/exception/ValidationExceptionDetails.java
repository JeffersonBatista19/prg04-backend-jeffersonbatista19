package br.edu.ifba.prg04.backend.infrastructure.exception;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Corpo da resposta quando a validação dos campos (@Valid) falha.
 *
 * Exemplo:
 * {
 *   "title": "Bad Request Exception, Campos Fields",
 *   "status": 400,
 *   "details": "Cheque o(s) campo(s) com erro(s)",
 *   "developerMessage": "org.springframework.web.bind.MethodArgumentNotValidException",
 *   "timestamp": "2026-12-05T20:00:00",
 *   "fields": "email, senha",
 *   "fieldsMessage": "E-mail inválido!, A senha é obrigatória!",
 *   "errors": { "email": "E-mail inválido!", "senha": "A senha é obrigatória!" }
 * }
 *
 * @author Jefferson Batista
 */
// Aula 21: criei esta classe seguindo o slide (ValidationExceptionDetails com builder).
// Adicionei o "errors" para ficar claro qual mensagem é de qual campo.
@Getter
@Builder
public class ValidationExceptionDetails {

    private final String title;
    private final int status;
    private final String details;
    private final String developerMessage;
    private final LocalDateTime timestamp;
    private final String fields;
    private final String fieldsMessage;
    private final Map<String, String> errors;
}
