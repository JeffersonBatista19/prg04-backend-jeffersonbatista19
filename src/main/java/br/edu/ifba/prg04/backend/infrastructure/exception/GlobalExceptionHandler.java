package br.edu.ifba.prg04.backend.infrastructure.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * TRATADOR GLOBAL DE ERROS
 *
 * @RestControllerAdvice → "escuta" as exceções lançadas por QUALQUER controller
 *   e devolve uma resposta HTTP padronizada em JSON.
 *
 * Com isso os métodos do controller ficam limpos (sem try/catch),
 * no mesmo estilo dos exemplos do slide.
 *
 * Exemplo de resposta de erro:
 * {
 *   "timestamp": "2026-11-29T20:00:00",
 *   "status": 404,
 *   "erro": "Not Found",
 *   "mensagem": "Usuário com id=99 não encontrado."
 * }
 *
 * @author Jefferson Batista
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Aula 19: criei para corrigir os códigos de erro. Antes, qualquer erro virava 404;
    // agora "não encontrado" é 404 e "dado inválido" é 400.

    /** Registro não encontrado → 404 Not Found */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(ResourceNotFoundException e) {
        return montarResposta(HttpStatus.NOT_FOUND, e.getMessage());
    }

    /** Regra de negócio violada → 400 Bad Request */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Map<String, Object>> handleBusiness(BusinessException e) {
        return montarResposta(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    /** JSON mal formado no corpo da requisição → 400 Bad Request */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleJsonInvalido(HttpMessageNotReadableException e) {
        return montarResposta(HttpStatus.BAD_REQUEST, "JSON inválido no corpo da requisição.");
    }

    private ResponseEntity<Map<String, Object>> montarResposta(HttpStatus status, String mensagem) {
        Map<String, Object> corpo = new LinkedHashMap<>();
        corpo.put("timestamp", LocalDateTime.now().toString());
        corpo.put("status", status.value());
        corpo.put("erro", status.getReasonPhrase());
        corpo.put("mensagem", mensagem);
        return ResponseEntity.status(status).body(corpo);
    }
}
