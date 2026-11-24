package br.edu.ifba.prg04.backend.repository;

import br.edu.ifba.prg04.backend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * REPOSITORY — Camada de Acesso a Dados
 *
 * Interface responsável por toda a comunicação com o banco de dados.
 * Ao estender JpaRepository, herdamos gratuitamente:
 *   - findAll()         → busca todos os registros
 *   - findById(id)      → busca por ID
 *   - save(entidade)    → insere ou atualiza um registro
 *   - deleteById(id)    → remove por ID
 *   - existsById(id)    → verifica se o ID existe
 *   - count()           → conta registros
 *   ... e muito mais
 *
 * JpaRepository<Usuario, Long>:
 *   - Usuario → tipo da entidade
 *   - Long    → tipo da chave primária (@Id)
 *
 * @Repository → marca como componente Spring da camada de dados
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Método de busca por nome.
     * O Spring Data JPA gera o SQL automaticamente a partir do nome do método:
     * "findByNome" → SELECT * FROM usuarios WHERE nome = ?
     */
    List<Usuario> findByNome(String nome);

    /**
     * Busca por e-mail.
     * Optional<> indica que pode ou não encontrar resultado (evita NullPointerException).
     */
    Optional<Usuario> findByEmail(String email);

    /**
     * Busca usuários por status.
     */
    List<Usuario> findByStatus(String status);
}
