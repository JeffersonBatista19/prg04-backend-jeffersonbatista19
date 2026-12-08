package br.edu.ifba.prg04.backend.usuario.service;

import br.edu.ifba.prg04.backend.infrastructure.exception.BusinessException;
import br.edu.ifba.prg04.backend.infrastructure.exception.ResourceNotFoundException;
import br.edu.ifba.prg04.backend.usuario.dao.UsuarioIDao;
import br.edu.ifba.prg04.backend.usuario.entity.Usuario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * SERVICE — UsuarioService
 *
 * Implementa as regras de negócio de usuários.
 * Fluxo: Controller → Service → Dao → Banco de dados.
 *
 * Quando algo dá errado, o Service lança uma exceção:
 *   - ResourceNotFoundException → o usuário não existe   → vira HTTP 404
 *   - BusinessException          → regra de negócio      → vira HTTP 400
 * Quem converte a exceção em resposta HTTP é o ApiExceptionHandler.
 *
 * @author Jefferson Batista
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioIService {

    // Aula 19: o antigo UsuarioRepository virou UsuarioIDao (nome usado pelo professor).
    private final UsuarioIDao usuarioDao;

    /** Lista os usuários, uma página por vez. */
    @Override
    public Page<Usuario> findAll(Pageable pageable) {
        // Aula 22: o JpaRepository já tem o findAll(pageable), o banco traz só a página pedida.
        log.info("Buscando usuários: página {} com até {} registros", pageable.getPageNumber(), pageable.getPageSize());
        return usuarioDao.findAll(pageable);
    }

    /** Busca um usuário pelo id; se não existir, lança 404. */
    @Override
    public Usuario findById(Long id) {
        log.info("Buscando usuário id={}", id);
        return usuarioDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuário com id=" + id + " não encontrado."));
    }

    // Aula 21: coloquei @Transactional nos métodos que ESCREVEM no banco (save, update, delete).
    // Se der qualquer erro (RuntimeException) no meio do método, o Spring desfaz tudo (rollback).

    /** Cadastra um novo usuário. */
    @Override
    @Transactional
    public Usuario save(Usuario usuario) {
        // Aula 21: tirei os ifs de campo obrigatório daqui, agora quem valida é o @Valid no DTO.
        // Ficou só a regra que precisa consultar o banco (e-mail repetido).
        validarEmailUnico(usuario.getEmail(), null);

        if (isBlank(usuario.getStatus())) {
            usuario.setStatus("Ativo");
        }

        log.info("Salvando novo usuário: {}", usuario.getNome());
        return usuarioDao.save(usuario);
    }

    /**
     * Atualiza um usuário existente.
     * Assim como no slide do professor, o id vem DENTRO do JSON (corpo da requisição).
     */
    @Override
    @Transactional
    public Usuario update(Usuario usuario) {
        // Aula 21: o "id obrigatório" agora é validado no UsuarioPutRequestDto (@NotNull).
        // Garante que o usuário existe (senão → 404)
        Usuario existente = findById(usuario.getId());

        validarEmailUnico(usuario.getEmail(), existente.getId());

        existente.setNome(usuario.getNome());
        existente.setEmail(usuario.getEmail());
        if (!isBlank(usuario.getStatus())) {
            existente.setStatus(usuario.getStatus());
        }
        // A senha só muda se uma nova for enviada
        if (!isBlank(usuario.getSenha())) {
            existente.setSenha(usuario.getSenha());
        }

        log.info("Atualizando usuário id={}", existente.getId());
        return usuarioDao.save(existente);
    }

    /** Remove um usuário pelo id; se não existir, lança 404. */
    @Override
    @Transactional
    public void delete(Long id) {
        Usuario usuario = findById(id);
        log.info("Removendo usuário id={}", id);
        usuarioDao.delete(usuario);
    }

    // ---------------------------------------------------------------
    // Métodos auxiliares
    // ---------------------------------------------------------------

    /** O e-mail não pode pertencer a OUTRO usuário (idAtual = quem está sendo editado). */
    private void validarEmailUnico(String email, Long idAtual) {
        usuarioDao.findByEmail(email).ifPresent(outro -> {
            if (!outro.getId().equals(idAtual)) {
                throw new BusinessException("Já existe um usuário com o e-mail: " + email);
            }
        });
    }

    private boolean isBlank(String valor) {
        return valor == null || valor.isBlank();
    }
}
