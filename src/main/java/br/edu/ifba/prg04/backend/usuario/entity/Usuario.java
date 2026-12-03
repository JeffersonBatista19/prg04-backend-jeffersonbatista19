package br.edu.ifba.prg04.backend.usuario.entity;

import br.edu.ifba.prg04.backend.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * ENTITY — Usuario
 *
 * Representa a tabela "usuarios" no banco de dados.
 * Herda o campo {@code id} de {@link PersistenceEntity}.
 *
 * @Entity  → classe mapeada pelo JPA (vira tabela)
 * @Table   → nome da tabela no banco
 * @Data    → Lombok gera getters, setters, toString, equals e hashCode
 * @EqualsAndHashCode(callSuper = false) → igual ao projeto exemplo do professor
 *
 * Aula 20: a entidade não sai mais direto na API. O controller recebe e
 * devolve DTOs (pacote usuario.dto), e o ObjectMapperUtil faz a conversão.
 *
 * @author Jefferson Batista
 */
@Entity
@Table(name = "usuarios")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Usuario extends PersistenceEntity implements Serializable {

    // Aula 19: o id saiu daqui e foi para a PersistenceEntity (herança),
    // e as colunas ganharam name = "...", igual ao exemplo do slide.

    @Serial
    private static final long serialVersionUID = 1L;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    // Aula 20: tirei o @JsonProperty(WRITE_ONLY) que usei na Aula 19.
    // Agora quem esconde a senha é o UsuarioGetResponseDto, que não tem esse campo.
    @Column(name = "senha", nullable = false)
    private String senha;

    /** Status do usuário: "Ativo", "Inativo" ou "Pendente". */
    @Column(name = "status", nullable = false)
    private String status = "Ativo";
}
