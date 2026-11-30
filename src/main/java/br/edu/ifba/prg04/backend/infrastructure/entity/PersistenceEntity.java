package br.edu.ifba.prg04.backend.infrastructure.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;

/**
 * ENTIDADE BASE — PersistenceEntity
 *
 * Classe "mãe" de todas as entidades do sistema (padrão do projeto exemplo).
 * Concentra o campo {@code id}, que toda tabela precisa ter, evitando repetir
 * o mesmo código em cada entidade.
 *
 * @MappedSuperclass → não vira tabela sozinha; seus campos são herdados
 *   pelas tabelas das classes filhas (ex.: Usuario).
 *
 * Obs.: usamos IDENTITY (auto incremento do banco) em vez de AUTO porque
 * o data.sql insere usuários sem informar o id — com IDENTITY o próprio
 * H2 gera o número.
 *
 * @author Jefferson Batista
 */
@MappedSuperclass
@Data
public class PersistenceEntity {

    // Aula 19: classe nova, criada seguindo o projeto exemplo do professor.

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}
