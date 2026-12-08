package br.edu.ifba.prg04.backend.usuario.service;

import br.edu.ifba.prg04.backend.usuario.entity.Usuario;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * SERVICE (contrato) — UsuarioIService
 *
 * Interface que define O QUE a camada de serviço de usuários oferece.
 * O Controller depende desta interface (e não da classe concreta),
 * seguindo o padrão do projeto exemplo do professor.
 *
 * @author Jefferson Batista
 */
public interface UsuarioIService {

    // Aula 19: criei essa interface para seguir a estrutura do projeto exemplo.

    // Aula 22: findAll agora recebe um Pageable e devolve uma página (Page).
    Page<Usuario> findAll(Pageable pageable);

    Usuario findById(Long id);

    Usuario save(Usuario usuario);

    Usuario update(Usuario usuario);

    void delete(Long id);
}
