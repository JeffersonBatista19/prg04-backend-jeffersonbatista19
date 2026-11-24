package br.edu.ifba.prg04.backend.controller;

import br.edu.ifba.prg04.backend.model.Usuario;
import br.edu.ifba.prg04.backend.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLLER — Camada de Endpoints REST
 *
 * @RestController → combinação de @Controller + @ResponseBody
 *   Faz com que todos os métodos retornem dados (JSON) em vez de views HTML.
 *
 * @RequestMapping(path = "/usuarios") → prefixo de URL para todos os endpoints desta classe.
 *   Convenção: plural e em letras minúsculas.
 *
 * @RequiredArgsConstructor → Lombok gera construtor com injeção de dependência.
 *   (boa prática: não usar @Autowired diretamente no campo)
 *
 * @CrossOrigin → permite que o frontend React (localhost:3000) acesse esta API
 *   sem bloqueio de CORS (Cross-Origin Resource Sharing).
 */
@RestController
@RequestMapping(path = "/usuarios")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService usuarioService;

    // ================================================================
    // GET /usuarios/findall
    // ================================================================
    /**
     * Lista todos os usuários cadastrados.
     *
     * @author Jefferson Batista
     * @apiNote Endpoint criado desde a versão 1.0.0
     *
     * Rota completa: http://localhost:8080/usuarios/findall
     * Método HTTP:   GET
     * Retorno:       200 OK + array JSON com todos os usuários
     */
    @GetMapping(
        path = "/findall",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> findAll() {
        List<Usuario> usuarios = usuarioService.findAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(usuarios);
    }

    // ================================================================
    // GET /usuarios/findbyid/{id}
    // ================================================================
    /**
     * Busca um usuário específico pelo seu ID.
     *
     * @PathVariable → captura o {id} da URL.
     *
     * Rota completa: http://localhost:8080/usuarios/findbyid/1
     * Método HTTP:   GET
     * Retorno:       200 OK + objeto JSON do usuário
     *                400 Bad Request se não encontrado
     */
    @GetMapping(
        path = "/findbyid/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> findById(@PathVariable Long id) {
        try {
            Usuario usuario = usuarioService.findById(id);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(usuario);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    // ================================================================
    // POST /usuarios/save
    // ================================================================
    /**
     * Cadastra um novo usuário.
     *
     * @RequestBody → captura o JSON enviado no corpo da requisição
     *   e converte automaticamente para o objeto Usuario.
     *
     * Rota completa: http://localhost:8080/usuarios/save
     * Método HTTP:   POST
     * Body (JSON):   { "nome": "João", "email": "joao@email.com", "senha": "123456" }
     * Retorno:       201 Created + objeto JSON do usuário salvo
     *                400 Bad Request se dados inválidos
     */
    @PostMapping(
        path = "/save",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> save(@RequestBody Usuario usuario) {
        try {
            Usuario salvo = usuarioService.save(usuario);
            return ResponseEntity
                    .status(HttpStatus.CREATED)   // 201 Created
                    .body(salvo);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    // ================================================================
    // PUT /usuarios/update/{id}
    // ================================================================
    /**
     * Atualiza um usuário existente.
     *
     * Rota completa: http://localhost:8080/usuarios/update/1
     * Método HTTP:   PUT
     * Body (JSON):   { "nome": "João Atualizado", "email": "novo@email.com",
     *                  "senha": "nova123", "status": "Inativo" }
     * Retorno:       200 OK + objeto JSON atualizado
     *                404 Not Found se o ID não existir
     */
    @PutMapping(
        path = "/update/{id}",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Usuario usuario) {
        try {
            Usuario atualizado = usuarioService.update(id, usuario);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(atualizado);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    // ================================================================
    // DELETE /usuarios/delete/{id}
    // ================================================================
    /**
     * Remove um usuário pelo ID.
     *
     * Rota completa: http://localhost:8080/usuarios/delete/1
     * Método HTTP:   DELETE
     * Retorno:       204 No Content (sem corpo na resposta — padrão REST)
     *                404 Not Found se o ID não existir
     */
    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            usuarioService.delete(id);
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)   // 204 No Content
                    .build();
        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
}
