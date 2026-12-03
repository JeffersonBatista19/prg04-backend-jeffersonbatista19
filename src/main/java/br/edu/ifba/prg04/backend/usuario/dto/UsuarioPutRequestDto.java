package br.edu.ifba.prg04.backend.usuario.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de ENTRADA (input) da atualização — o que a API recebe no PUT /usuarios/update.
 *
 * Aula 20: diferente do POST, aqui o id É necessário,
 * porque é por ele que sabemos qual usuário vai ser atualizado.
 *
 * @author Jefferson Batista
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioPutRequestDto {

    /** O id do usuário que será atualizado (id). */
    @JsonProperty(value = "id")
    private Long id;

    /** O nome do usuário (nome). */
    @JsonProperty(value = "nome")
    private String nome;

    /** O email do usuário (email). */
    @JsonProperty(value = "email")
    private String email;

    /** A nova senha (senha). Opcional: se não vier, a senha atual é mantida. */
    @JsonProperty(value = "senha")
    private String senha;

    /** O status do usuário (status). */
    @JsonProperty(value = "status")
    private String status;
}
