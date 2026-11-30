package br.edu.ifba.prg04.backend.usuario.service;

import br.edu.ifba.prg04.backend.infrastructure.exception.BusinessException;
import br.edu.ifba.prg04.backend.infrastructure.exception.ResourceNotFoundException;
import br.edu.ifba.prg04.backend.usuario.dao.UsuarioIDao;
import br.edu.ifba.prg04.backend.usuario.entity.Usuario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * SERVICE — UsuarioService
 *
 * Implementa as regras de negócio de usuários.
 * Fluxo: Controller → Service → Dao → Banco de dados.
 *
 * Quando algo dá errado, o Service lança uma exceção:
 *   - ResourceNotFoundException → o usuário não existe   → vira HTTP 404
 *   - BusinessException          → dados inválidos       → vira HTTP 400
 * Quem converte a exceção em resposta HTTP é o GlobalExceptionHandler.
 *
 * @author Jefferson Batista
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioIService {

    // Aula 19: o antigo UsuarioRepository virou UsuarioIDao (nome usado pelo professor).
    private final UsuarioIDao usuarioDao;

    /** Lista todos os usuários. */
    @Override
    public List<Usuario> findAll() {
        log.info("Buscando todos os usuários");
        return usuarioDao.findAll();
    }

    /** Busca um usuário pelo id; se não existir, lança 404. */
    @Override
    public Usuario findById(Long id) {
        log.info("Buscando usuário id={}", id);
        return usuarioDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuário com id=" + id + " não encontrado."));
    }

    /** Cadastra um novo usuário. */
    @Override
    public Usuario save(Usuario usuario) {
        if (usuario.getId() != null) {
            throw new BusinessException("Usuário novo não pode ter id. Para alterar use PUT /usuarios/update.");
        }
        validarCamposObrigatorios(usuario, true);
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
    public Usuario update(Usuario usuario) {
        // Aula 19: como o id agora vem no JSON, primeiro confiro se ele foi enviado (400),
        // depois se o usuário existe (404) e se o e-mail não é de outra pessoa (400).
        if (usuario.getId() == null) {
            throw new BusinessException("Informe o id do usuário que será atualizado.");
        }

        // Garante que o usuário existe (senão → 404)
        Usuario existente = findById(usuario.getId());

        validarCamposObrigatorios(usuario, false);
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
    public void delete(Long id) {
        Usuario usuario = findById(id);
        log.info("Removendo usuário id={}", id);
        usuarioDao.delete(usuario);
    }

    // ---------------------------------------------------------------
    // Métodos auxiliares de validação
    // ---------------------------------------------------------------
    // Aula 19: separei as validações aqui para usar tanto no save quanto no update.

    private void validarCamposObrigatorios(Usuario usuario, boolean senhaObrigatoria) {
        if (isBlank(usuario.getNome())) {
            throw new BusinessException("O campo 'nome' é obrigatório.");
        }
        if (isBlank(usuario.getEmail())) {
            throw new BusinessException("O campo 'email' é obrigatório.");
        }
        if (senhaObrigatoria && isBlank(usuario.getSenha())) {
            throw new BusinessException("O campo 'senha' é obrigatório.");
        }
    }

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
