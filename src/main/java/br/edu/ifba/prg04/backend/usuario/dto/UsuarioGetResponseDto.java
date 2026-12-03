package br.edu.ifba.prg04.backend.usuario.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de SAÍDA (output) — o que a API devolve quando mostra um usuário.
 *
 * Aula 20: como no slide, aqui NÃO vai o id nem a senha.
 * Assim nenhum dado sensível sai da API.
 *
 * @author Jefferson Batista
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioGetResponseDto {

    /** O nome do usuário (nome). */
    @JsonProperty(value = "nome")
    private String nome;

    /** O email do usuário (email). */
    @JsonProperty(value = "email")
    private String email;

    /** O status do usuário (status): Ativo, Inativo ou Pendente. */
    @JsonProperty(value = "status")
    private String status;
}
