package br.edu.ifba.prg04.backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ENTITY — Camada de Modelo
 *
 * Representa um usuário do sistema.
 * Esta classe é mapeada para a tabela "usuarios" no banco de dados.
 *
 * @Entity  → indica que esta classe é uma entidade JPA (mapeada no BD)
 * @Table   → define o nome da tabela (opcional; sem ela usa o nome da classe)
 *
 * Anotações Lombok (eliminam código repetitivo):
 * @Data           → gera getters, setters, toString, equals e hashCode
 * @NoArgsConstructor → gera construtor vazio (exigido pelo JPA)
 * @AllArgsConstructor → gera construtor com todos os campos
 */
@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    /**
     * @Id             → campo que identifica unicamente o registro
     * @GeneratedValue → o banco gera o valor automaticamente (auto increment)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * @Column → mapeia o campo para uma coluna da tabela.
     * nullable = false → campo obrigatório no banco de dados.
     */
    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String senha;

    /**
     * Status do usuário: "Ativo", "Inativo" ou "Pendente"
     * Valor padrão definido via columnDefinition
     */
    @Column(nullable = false)
    private String status = "Ativo";
}
