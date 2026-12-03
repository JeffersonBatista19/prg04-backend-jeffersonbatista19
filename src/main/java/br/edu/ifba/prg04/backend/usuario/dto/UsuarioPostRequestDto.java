package br.edu.ifba.prg04.backend.usuario.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de ENTRADA (input) do cadastro — o que a API recebe no POST /usuarios/save.
 *
 * Aula 20: não recebe o id, porque quem gera o id é o banco de dados.
 *
 * @author Jefferson Batista
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioPostRequestDto {

    /** O nome do usuário (nome). */
    @JsonProperty(value = "nome")
    private String nome;

    /** O email do usuário (email). */
    @JsonProperty(value = "email")
    private String email;

    /** A senha do usuário (senha). */
    @JsonProperty(value = "senha")
    private String senha;

    /** O status do usuário (status). Opcional: se não vier, fica "Ativo". */
    @JsonProperty(value = "status")
    private String status;
}
