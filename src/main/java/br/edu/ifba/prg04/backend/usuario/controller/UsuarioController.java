package br.edu.ifba.prg04.backend.usuario.controller;

import br.edu.ifba.prg04.backend.infrastructure.mapper.ObjectMapperUtil;
import br.edu.ifba.prg04.backend.usuario.dto.UsuarioGetResponseDto;
import br.edu.ifba.prg04.backend.usuario.dto.UsuarioPostRequestDto;
import br.edu.ifba.prg04.backend.usuario.dto.UsuarioPutRequestDto;
import br.edu.ifba.prg04.backend.usuario.entity.Usuario;
import br.edu.ifba.prg04.backend.usuario.service.UsuarioIService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * CONTROLLER — UsuarioController (API)
 *
 * Mapeamento completo dos métodos HTTP para o recurso "usuarios":
 *
 *   GET    /usuarios/findall          → lista paginada          → 200 OK | 400
 *   GET    /usuarios/findbyid/{id}    → busca por id            → 200 OK  | 404 Not Found
 *   POST   /usuarios/save             → cadastra                → 201 Created | 400 Bad Request
 *   PUT    /usuarios/update           → atualiza (id no corpo)  → 204 No Content | 400 | 404
 *   DELETE /usuarios/delete/{id}      → remove                  → 204 No Content | 404 Not Found
 *
 * Aula 20: o controller não recebe nem devolve mais a entidade Usuario.
 *   Entrada → DTOs de requisição (UsuarioPostRequestDto / UsuarioPutRequestDto)
 *   Saída   → DTO de resposta (UsuarioGetResponseDto), sem id e sem senha
 * A conversão DTO <-> Usuario é feita pelo ObjectMapperUtil.
 *
 * Os erros (400/404) são tratados no ApiExceptionHandler, por isso
 * os métodos abaixo não precisam de try/catch.
 *
 * @author Jefferson Batista
 * Desde V1.0.1
 */
@RestController
@RequestMapping(path = "/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    // Aula 19: passei a depender da interface UsuarioIService (e não da classe),
    // seguindo o padrão do projeto exemplo do professor.
    // Também tirei o @CrossOrigin daqui, porque o CorsConfig já libera o acesso.
    private final UsuarioIService usuarioService;

    // Aula 20: variável do tipo ObjectMapperUtil, usada para converter Entidade <-> DTO.
    private final ObjectMapperUtil objectMapperUtil;

    // =================================================================
    // GET — Listagem e Busca por ID
    // =================================================================
    // Aula 19: os GETs eu já tinha feito na Aula 18. Aqui tirei o try/catch
    // (agora o handler de exceções devolve o 404) e deixei o @PathVariable("id") explícito.
    // Aula 20: agora devolvem UsuarioGetResponseDto em vez da entidade.

    /**
     * @author Jefferson Batista
     * @apiNote Endpoint criado desde a versão V1.0.1
     * Lista os usuários cadastrados, de forma paginada.
     * Ex.: /usuarios/findall?page=0&size=3&sort=nome,asc
     * @return 200 OK + página de UsuarioGetResponseDto.
     */
    @GetMapping(path = "/findall", produces = MediaType.APPLICATION_JSON_VALUE)
    // Aula 22: recebo o Pageable por parâmetro (page, size e sort vêm da URL).
    // Se não vier ordenação, ordeno pelo id para as páginas saírem sempre iguais.
    public ResponseEntity<?> findAll(@PageableDefault(sort = "id") Pageable pageable) {
        // Aula 22: o map do Page usa uma lambda para transformar cada Usuario em DTO.
        return ResponseEntity.status(HttpStatus.OK)
                .body(this.usuarioService.findAll(pageable)
                        .map(usuario -> objectMapperUtil.map(usuario, UsuarioGetResponseDto.class)));
    }

    /**
     * @author Jefferson Batista
     * @apiNote Endpoint criado desde a versão V1.0.1
     * Busca um usuário pelo id informado na URL.
     * {id} é uma variável de caminho, capturada pelo @PathVariable.
     * @return 200 OK + UsuarioGetResponseDto, ou 404 Not Found se o id não existir.
     */
    @GetMapping(path = "/findbyid/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> findById(@PathVariable("id") Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(objectMapperUtil.map(
                        usuarioService.findById(id),
                        UsuarioGetResponseDto.class));
    }

    // =================================================================
    // POST — Cadastro
    // =================================================================

    /**
     * @author Jefferson Batista
     * @apiNote Endpoint criado desde a versão V1.0.1
     * Salva um usuário na base de dados.
     * @RequestBody → o JSON do corpo é convertido (Jackson) em UsuarioPostRequestDto.
     * @return 201 Created + UsuarioGetResponseDto, ou 400 Bad Request se os dados forem inválidos.
     */
    @PostMapping(path = "/save",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    // Aula 21: @Valid faz o Spring validar o DTO antes de entrar no método (se falhar → 400).
    public ResponseEntity<?> save(@RequestBody @Valid UsuarioPostRequestDto usuarioPostRequestDto) {
        // Aula 20: igual ao slide → DTO vira Usuario, o service salva,
        // e o Usuario salvo vira UsuarioGetResponseDto (assim id e senha não voltam na resposta).
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(objectMapperUtil.map(usuarioService.save(
                        objectMapperUtil.map(usuarioPostRequestDto, Usuario.class)),
                        UsuarioGetResponseDto.class));
    }

    // =================================================================
    // PUT — Atualização de Registro
    // =================================================================
    // Aula 19: mudei de "/update/{id}" para "/update" com o id dentro do JSON, igual ao slide.
    // E agora retorna 204 (NO_CONTENT): deu certo, mas não manda nada no corpo.

    /**
     * @author Jefferson Batista
     * @apiNote Endpoint criado desde a versão V1.0.1
     * Atualiza um usuário na base de dados (o id vai dentro do JSON).
     * @return 204 No Content (sucesso, sem corpo), 400 Bad Request ou 404 Not Found.
     */
    @PutMapping(path = "/update",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    // Aula 21: @Valid aqui também, para validar o UsuarioPutRequestDto.
    public ResponseEntity<Void> update(@RequestBody @Valid UsuarioPutRequestDto usuarioPutRequestDto) {
        // Aula 20: recebe o UsuarioPutRequestDto e converte para Usuario antes de mandar ao service.
        usuarioService.update(objectMapperUtil.map(usuarioPutRequestDto, Usuario.class));
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // =================================================================
    // DELETE — Remoção de Registro
    // =================================================================
    // Aula 19: o {id} da URL é a variável de caminho, capturada pelo @PathVariable.
    // Sucesso devolve 204; se o id não existir, o handler devolve 404.

    /**
     * @author Jefferson Batista
     * @apiNote Endpoint criado desde a versão V1.0.1
     * Deleta um usuário da base de dados pelo id informado na URL.
     * @return 204 No Content (sucesso, sem corpo), ou 404 Not Found se o id não existir.
     */
    @DeleteMapping(path = "/delete/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        usuarioService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
