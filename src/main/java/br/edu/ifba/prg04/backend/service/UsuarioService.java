package br.edu.ifba.prg04.backend.service;

import br.edu.ifba.prg04.backend.model.Usuario;
import br.edu.ifba.prg04.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * SERVICE — Camada de Regras de Negócio
 *
 * Aqui ficam as regras do sistema: validações, lógica de negócio etc.
 * O Controller chama o Service, e o Service chama o Repository.
 *
 * @Service → marca como componente Spring da camada de serviço.
 * @RequiredArgsConstructor → Lombok gera o construtor com os campos final
 *   (substitui @Autowired — boa prática em projetos modernos)
 */
@Service
@RequiredArgsConstructor
public class UsuarioService {

    // Logger para registrar informações no console
    private static final Logger log = LoggerFactory.getLogger(UsuarioService.class);

    // Injeção de dependência via construtor (gerada pelo Lombok)
    private final UsuarioRepository usuarioRepository;

    // ----------------------------------------------------------------
    // FIND ALL — busca todos os usuários
    // ----------------------------------------------------------------
    /**
     * Retorna a lista completa de usuários cadastrados.
     */
    public List<Usuario> findAll() {
        log.info("Buscando todos os usuários...");
        return usuarioRepository.findAll();
    }

    // ----------------------------------------------------------------
    // FIND BY ID — busca por ID
    // ----------------------------------------------------------------
    /**
     * Busca um usuário pelo seu ID.
     * Lança exceção se não encontrar (o Controller vai devolver 404).
     */
    public Usuario findById(Long id) {
        log.info("Buscando usuário com id={}", id);
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário com id=" + id + " não encontrado."));
    }

    // ----------------------------------------------------------------
    // SAVE — cadastrar novo usuário
    // ----------------------------------------------------------------
    /**
     * Regras de negócio para salvar um novo usuário:
     *  1. Dados não podem ser nulos
     *  2. Novo usuário NÃO pode já ter um id (seria uma atualização)
     *  3. E-mail não pode já estar em uso
     */
    public Usuario save(Usuario usuario) {
        // Regra 1: dados obrigatórios
        if (usuario == null) {
            throw new RuntimeException("Os dados do usuário são obrigatórios.");
        }

        // Regra 2: se veio com ID, não é um novo usuário
        if (usuario.getId() != null) {
            throw new RuntimeException("Usuário novo não pode ter ID. Use o endpoint de atualização.");
        }

        // Regra 3: e-mail único
        usuarioRepository.findByEmail(usuario.getEmail()).ifPresent(u -> {
            throw new RuntimeException("Já existe um usuário com o e-mail: " + usuario.getEmail());
        });

        // Status padrão se não informado
        if (usuario.getStatus() == null || usuario.getStatus().isBlank()) {
            usuario.setStatus("Ativo");
        }

        log.info("Salvando novo usuário: {}", usuario.getNome());
        return usuarioRepository.save(usuario);
    }

    // ----------------------------------------------------------------
    // UPDATE — atualizar usuário existente
    // ----------------------------------------------------------------
    /**
     * Atualiza os dados de um usuário existente.
     * O id do PathVariable prevalece sobre qualquer id no body.
     */
    public Usuario update(Long id, Usuario dadosAtualizados) {
        // Verifica se o usuário existe (lança exceção se não existir)
        Usuario usuarioExistente = findById(id);

        // Atualiza apenas os campos permitidos
        usuarioExistente.setNome(dadosAtualizados.getNome());
        usuarioExistente.setEmail(dadosAtualizados.getEmail());
        usuarioExistente.setStatus(dadosAtualizados.getStatus());

        // Atualiza senha apenas se foi enviada
        if (dadosAtualizados.getSenha() != null && !dadosAtualizados.getSenha().isBlank()) {
            usuarioExistente.setSenha(dadosAtualizados.getSenha());
        }

        log.info("Atualizando usuário id={}", id);
        return usuarioRepository.save(usuarioExistente);
    }

    // ----------------------------------------------------------------
    // DELETE — remover usuário
    // ----------------------------------------------------------------
    /**
     * Remove um usuário pelo ID.
     * Verifica antes se ele existe (evita deletar sem confirmação).
     */
    public void delete(Long id) {
        // Verifica existência antes de deletar
        findById(id);

        log.info("Removendo usuário id={}", id);
        usuarioRepository.deleteById(id);
    }
}
