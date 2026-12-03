package br.edu.ifba.prg04.backend.infrastructure.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * ErrorResponse — o "corpo" padrão de TODA resposta de erro da API.
 *
 * Exemplo:
 * {
 *   "timestamp": "2026-12-02T20:00:00",
 *   "status": 404,
 *   "erro": "Not Found",
 *   "mensagem": "Usuário com id=99 não encontrado."
 * }
 *
 * @JsonInclude(NON_NULL) → o campo "stacktrace" só aparece no JSON
 * quando estiver preenchido (ou seja, quando o modo de depuração estiver ligado).
 *
 * Aula 20: classe criada para padronizar as mensagens de erro, como no slide.
 *
 * @author Jefferson Batista
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    private final String timestamp = LocalDateTime.now().toString();
    private final int status;
    private final String erro;
    private final String mensagem;
    private String stacktrace;

    public ErrorResponse(int status, String erro, String mensagem) {
        this.status = status;
        this.erro = erro;
        this.mensagem = mensagem;
    }
}
