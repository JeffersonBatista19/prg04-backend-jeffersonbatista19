package br.edu.ifba.prg04.backend.usuario.entity;

import br.edu.ifba.prg04.backend.infrastructure.entity.PersistenceEntity;
import com.fasterxml.jackson.annotation.JsonProperty;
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
 * Desserialização (Jackson): quando chega um JSON como
 *   { "nome": "Ana", "email": "ana@email.com" }
 * o Jackson procura atributos com o MESMO nome nesta classe e preenche o objeto.
 * Campos do JSON que não existem aqui são ignorados.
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

    /**
     * WRITE_ONLY → a senha pode ser RECEBIDA no JSON (POST/PUT),
     * mas nunca é DEVOLVIDA nas respostas (GET). Assim ela não vaza.
     */
    // Aula 19: antes a senha aparecia no GET; agora ela só entra, não sai.
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "senha", nullable = false)
    private String senha;

    /** Status do usuário: "Ativo", "Inativo" ou "Pendente". */
    @Column(name = "status", nullable = false)
    private String status = "Ativo";
}
