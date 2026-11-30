package br.edu.ifba.prg04.backend.usuario.dao;

import br.edu.ifba.prg04.backend.usuario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * DAO — UsuarioIDao (Data Access Object)
 *
 * Interface de acesso ao banco de dados para a entidade Usuario.
 * Ao estender JpaRepository<Usuario, Long> ganhamos prontos:
 *   findAll(), findById(id), save(entidade), deleteById(id), existsById(id)...
 *
 * O Spring Data JPA gera o SQL a partir do NOME do método:
 *   findByEmail → SELECT * FROM usuarios WHERE email = ?
 *
 * @author Jefferson Batista
 */
@Repository
public interface UsuarioIDao extends JpaRepository<Usuario, Long> {

    // Aula 19: renomeei de UsuarioRepository para UsuarioIDao e deixei só o
    // findByEmail, que é o único usado (na validação de e-mail repetido).

    Optional<Usuario> findByEmail(String email);
}
