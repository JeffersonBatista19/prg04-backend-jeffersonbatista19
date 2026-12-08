# PRG04 — Programação Web IV
## Atividade Prática — Aula 22: Paginação e Consumo de APIs com WebClient

**Instituição:** Instituto Federal de Educação, Ciência e Tecnologia da Bahia — IFBA Campus Irecê  
**Disciplina:** Programação Web IV (PRG04)  
**Aluno:** Jefferson Batista Amaral  
**Professor:** Jonatas Bastos  
**Data de entrega:** Dezembro / 2026  

---

## 1. Descrição da Atividade

### Aula 22 — Paginação no findAll e Consumo de APIs com WebClient

| Entrega | O que foi feito |
|---|---|
| 1 — Paginação | `findAll` recebe um `Pageable` e retorna `Page<UsuarioGetResponseDto>` (controller, service e interface) |
| 2 — WebClient | Dependência `spring-boot-starter-webflux` e classe `client/SpringClient`, que consome a própria API (GET paginado e POST) |

### Aula 21 — Transações, Validações de Campos e Handler de Exceções

Incorporar o controle de transações com `@Transactional`, implementar validações de campos nos DTOs com Bean Validation e estender o handler global de exceções para tratar erros de validação de forma padronizada e informativa.

| Entrega | O que foi feito |
|---|---|
| 1 — `@Transactional` | Aplicado em `save`, `update` e `delete` do `UsuarioService` (métodos que escrevem no banco). Teste `UsuarioServiceTransactionTest` prova o rollback |
| 2 — Validações nos DTOs | Dependência `spring-boot-starter-validation`; constraints (`@NotBlank`, `@NotNull`, `@Email`, `@Size`, `@Pattern`) em `UsuarioPostRequestDto` e `UsuarioPutRequestDto`; `@Valid` no controller. Os `if`s de campo obrigatório saíram do service |
| 3 — Handler de validação | `ApiExceptionHandler` sobrescreve `handleMethodArgumentNotValid` e devolve um `ValidationExceptionDetails` dizendo qual campo falhou e por quê |

### Aula 20 — Padrão DTO, Object Mapper e Tratamento de Exceções
Refatorar o projeto para adotar o padrão DTO (Data Transfer Object) na comunicação entre as camadas da API, utilizar o ObjectMapper para conversão entre objetos e implementar um tratamento de exceções centralizado e padronizado com Spring.

| Entrega | O que foi feito |
|---|---|
| 1 — Padrão DTO | Pacote `usuario/dto` com `UsuarioPostRequestDto` e `UsuarioPutRequestDto` (o que a API **recebe**) e `UsuarioGetResponseDto` (o que a API **devolve**, sem `id` e sem `senha`) |
| 2 — ObjectMapper | Classe `ObjectMapperUtil` (pacote `infrastructure/mapper`) usando a biblioteca **ModelMapper**, com os métodos `map` e `mapAll`; o controller converte DTO ⇄ entidade com ela |
| 3 — Exceções com Spring | `BusinessException` (400), `ResourceNotFoundException` (404), `ErrorResponse` (formato padrão) e `ApiExceptionHandler` com `@RestControllerAdvice` + `@ExceptionHandler` |

> **Histórico:** a Aula 19 fez o mapeamento completo dos métodos HTTP (GET, POST, PUT e DELETE) e reorganizou o projeto no padrão do professor. A Aula 20 parte dessa base.

---

## 2. Tecnologias Utilizadas

| Tecnologia | Versão | Finalidade |
|---|---|---|
| Java | 21 | Linguagem de programação |
| Spring Boot | 3.3.4 | Framework para criação da API REST |
| Spring Data JPA | — | Camada de acesso a dados |
| H2 Database | — | Banco de dados em memória (desenvolvimento) |
| Lombok | — | Redução de código boilerplate |
| Jackson | — | Conversão JSON ⇄ objeto Java (padrão do Spring) |
| ModelMapper | 3.0.0 | Conversão Entidade ⇄ DTO (Object-to-Object Mapper) |
| Spring Validation | — | Validação dos campos dos DTOs (Bean Validation / `jakarta.validation`) |
| WebClient (WebFlux) | — | Cliente HTTP para consumir APIs |
| JUnit 5 + MockMvc | — | Testes automatizados dos endpoints |
| Postman | — | Teste manual dos endpoints |

---

## 3. Arquitetura do Projeto

```
src/main/java/br/edu/ifba/prg04/backend/
├── Prg04BackendApplication.java              ← Ponto de entrada da aplicação
├── client/
│   └── SpringClient.java                     ← Consome a API com WebClient                 [Aula 22]
├── infrastructure/
│   ├── config/
│   │   └── CorsConfig.java                   ← Libera o acesso do frontend (CORS)
│   ├── entity/
│   │   └── PersistenceEntity.java            ← Classe base com o campo id
│   ├── exception/
│   │   ├── ApiExceptionHandler.java          ← Tratamento global (@RestControllerAdvice)   [Aula 20]
│   │   ├── BusinessException.java            ← Erro de regra de negócio → 400              [Aula 20]
│   │   ├── ErrorResponse.java                ← Formato padrão das respostas de erro        [Aula 20]
│   │   ├── ResourceNotFoundException.java    ← Registro não encontrado  → 404
│   │   └── ValidationExceptionDetails.java   ← Resposta dos erros de validação de campos   [Aula 21]
│   └── mapper/
│       └── ObjectMapperUtil.java             ← Conversão Entidade ⇄ DTO (ModelMapper)      [Aula 20]
└── usuario/
    ├── controller/
    │   └── UsuarioController.java            ← Endpoints REST (recebe e devolve DTOs)
    ├── dao/
    │   └── UsuarioIDao.java                  ← Acesso a dados (JpaRepository)
    ├── dto/                                                                                [Aula 20]
    │   ├── UsuarioGetResponseDto.java        ← Saída: nome, email, status
    │   ├── UsuarioPostRequestDto.java        ← Entrada do POST: nome, email, senha, status
    │   └── UsuarioPutRequestDto.java         ← Entrada do PUT: id, nome, email, senha, status
    ├── entity/
    │   └── Usuario.java                      ← Entidade (tabela "usuarios")
    └── service/
        ├── UsuarioIService.java              ← Contrato (interface) do serviço
        └── UsuarioService.java               ← Regras de negócio
```

### Fluxo de uma requisição

```
JSON ──► Controller ──(ObjectMapperUtil)──► Usuario ──► Service ──► Dao ──► Banco
                                                          │
JSON ◄── Controller ◄──(ObjectMapperUtil)── Usuario ◄─────┘
          (UsuarioGetResponseDto: sem id e sem senha)

Se o Service lançar uma exceção ──► ApiExceptionHandler ──► ErrorResponse (400 / 404 / 500)
```

---

## 4. Endpoints da API

**URL base:** `http://localhost:8080`

| Método HTTP | Endpoint | Recebe | Devolve | Status de Retorno |
|---|---|---|---|---|
| GET | `/usuarios/findall` | `page`, `size`, `sort` (opcionais) | página de `UsuarioGetResponseDto` | 200 OK / 400 |
| GET | `/usuarios/findbyid/{id}` | — | `UsuarioGetResponseDto` | 200 OK / 404 Not Found |
| POST | `/usuarios/save` | `UsuarioPostRequestDto` | `UsuarioGetResponseDto` | 201 Created / 400 Bad Request |
| PUT | `/usuarios/update` | `UsuarioPutRequestDto` (com `id`) | sem corpo | 204 No Content / 400 / 404 |
| DELETE | `/usuarios/delete/{id}` | — | sem corpo | 204 No Content / 404 Not Found |

---

## 5. Exemplos de Requisições (Postman)

A coleção pronta está em [`postman/PRG04-Usuarios.postman_collection.json`](postman/PRG04-Usuarios.postman_collection.json)
(Postman → **Import** → selecionar o arquivo). Cada requisição já confere o status esperado na aba *Test Results*.

### GET — listar com paginação (Aula 22)
```
GET http://localhost:8080/usuarios/findall?page=0&size=3&sort=nome,asc
```
- `page`: número da página, começando em 0
- `size`: registros por página (padrão 20)
- `sort`: campo e direção (padrão `id`); campo inexistente devolve **400**

Resposta **200 OK** (resumida): os usuários vêm em `content`, junto com os dados da página.
```json
{
  "content": [
    { "nome": "Ana Souza", "email": "ana.souza@email.com", "status": "Ativo" }
  ],
  "totalElements": 5,
  "totalPages": 2,
  "number": 0,
  "size": 3
}
```

### Consumindo a API com o WebClient (Aula 22)
Com a aplicação rodando, execute o `main` de `client/SpringClient`. Ele faz um GET paginado e um POST, e mostra as respostas no console. Na segunda execução o POST devolve 400, porque o e-mail já foi cadastrado.

### GET — buscar por ID
```
GET http://localhost:8080/usuarios/findbyid/1
```
Resposta: **200 OK** + usuário. Com um id que não existe (ex.: `99`): **404 Not Found**.

### POST — cadastrar
```
POST http://localhost:8080/usuarios/save
Content-Type: application/json

{
  "nome": "João Silva",
  "email": "joao.silva@email.com",
  "senha": "senha123",
  "status": "Ativo"
}
```
Resposta **201 Created**:
```json
{ "nome": "João Silva", "email": "joao.silva@email.com", "status": "Ativo" }
```
E-mail repetido ou campo obrigatório vazio: **400 Bad Request**.

### PUT — atualizar
```
PUT http://localhost:8080/usuarios/update
Content-Type: application/json

{
  "id": 2,
  "nome": "Bruno Lima Atualizado",
  "email": "bruno.novo@email.com",
  "status": "Inativo"
}
```
Resposta: **204 No Content** (sucesso, sem corpo). Sem `id`: **400**. Com `id` inexistente: **404**.
Se a `senha` não for enviada, a senha atual é mantida.

### DELETE — remover
```
DELETE http://localhost:8080/usuarios/delete/3
```
Resposta: **204 No Content**. Com id inexistente: **404 Not Found**.

### Formato padrão das respostas de erro (`ErrorResponse`)
```json
{
  "timestamp": "2026-12-02T20:00:00",
  "status": 404,
  "erro": "Not Found",
  "mensagem": "Usuário com id=99 não encontrado."
}
```

### Erros de validação de campos (Aula 21)

Quando algum campo do DTO não passa na validação (`@Valid`), a resposta é **400** e diz exatamente qual campo falhou e por quê:

```json
{
  "title": "Bad Request Exception, Campos Fields",
  "status": 400,
  "details": "Cheque o(s) campo(s) com erro(s)",
  "developerMessage": "org.springframework.web.bind.MethodArgumentNotValidException",
  "timestamp": "2026-12-05T20:00:00",
  "fields": "email, senha",
  "fieldsMessage": "E-mail inválido!, A senha é obrigatória!",
  "errors": {
    "email": "E-mail inválido!",
    "senha": "A senha é obrigatória!"
  }
}
```

| Campo | POST (`UsuarioPostRequestDto`) | PUT (`UsuarioPutRequestDto`) |
|---|---|---|
| `id` | — | obrigatório (`@NotNull`) |
| `nome` | obrigatório, 3 a 100 caracteres | obrigatório, 3 a 100 caracteres |
| `email` | obrigatório, formato de e-mail | obrigatório, formato de e-mail |
| `senha` | obrigatória, 6 a 50 caracteres | opcional; se vier, 6 a 50 caracteres |
| `status` | opcional; `Ativo`, `Inativo` ou `Pendente` | opcional; `Ativo`, `Inativo` ou `Pendente` |

### Demais erros

| Situação | Exceção | Status |
|---|---|---|
| Campo inválido no DTO | `MethodArgumentNotValidException` | 400 Bad Request (formato acima) |
| E-mail já cadastrado | `BusinessException` | 400 Bad Request |
| JSON mal formado no corpo | `HttpMessageNotReadableException` (do Spring) | 400 Bad Request |
| Usuário não encontrado | `ResourceNotFoundException` | 404 Not Found |
| Qualquer erro inesperado | `Exception` | 500 Internal Server Error |

> O campo `stacktrace` só aparece se `server.error.include-exception=true` no `application.properties` (fica `false` para não expor detalhes do servidor).

---

## 6. Validação Automatizada

São 18 testes no total:
- `UsuarioControllerTest` (16 testes): faz requisições contra a API e confere os códigos de resposta e o formato dos JSONs.
- `UsuarioServiceTransactionTest` (1 teste): confere o rollback do `@Transactional`.
- `SpringClientTest` (1 teste): sobe a API e consome o GET e o POST com o WebClient.

| Teste | Esperado |
|---|---|
| GET findall | 200 + 5 usuários, sem `id` e sem `senha` |
| GET findall?page=1&size=2 | segunda página, 3 páginas no total |
| GET findall?sort=nome,desc | 200 ordenado |
| GET findall?sort=abc | 400 |
| GET findbyid/1 | 200, sem `id` e sem `senha` |
| GET findbyid/99 | 404 no formato `ErrorResponse` |
| POST save | 201, resposta sem `id` e sem `senha` |
| POST save (e-mail repetido) | 400 |
| POST save (sem senha) | 400 com `errors.senha` explicando o erro |
| POST save (e-mail, senha e status inválidos) | 400 listando os 3 campos, e nada é salvo |
| POST save (JSON quebrado) | 400 |
| PUT update | 204 e os dados realmente mudam |
| PUT update (id inexistente) | 404 |
| PUT update (sem id) | 400 com `errors.id` |
| DELETE delete/3 | 204 e o usuário some |
| DELETE delete/99 | 404 |
| `@Transactional` no save | erro depois de gravar → usuário **não** fica no banco |

Para rodar no IntelliJ: botão direito na pasta `src/test/java` → **Run 'All Tests'**. Resultado: **18 testes, 0 falhas**.

---

## 7. Como Executar o Projeto

### Pré-requisitos
- Java 21 ou superior
- IntelliJ IDEA (recomendado)

### Passos
1. Clonar ou extrair o projeto
2. Abrir o IntelliJ IDEA → **File > Open** → selecionar a pasta do projeto
3. Aguardar o Maven baixar as dependências (se algo aparecer em vermelho: aba **Maven → Reload**)
4. Executar a classe `Prg04BackendApplication`
5. A API estará disponível em: `http://localhost:8080`

### Console do banco de dados H2
Acesse `http://localhost:8080/h2-console` com as configurações:
- **JDBC URL:** `jdbc:h2:mem:prg04db`
- **User:** `sa`
- **Password:** *(deixar em branco)*

O banco já sobe com 5 usuários de exemplo (arquivo `data.sql`).

---

## 8. Considerações Finais

Com a Aula 20, a API deixou de expor a entidade `Usuario` diretamente: as requisições chegam em **DTOs de entrada**, as respostas saem em um **DTO de saída** sem dados sensíveis (`id` e `senha`), e a conversão entre eles é feita pelo `ObjectMapperUtil` (ModelMapper). Os erros passaram a ser tratados em um único lugar, o `ApiExceptionHandler` (`@RestControllerAdvice`), que devolve sempre o mesmo formato de resposta (`ErrorResponse`) com o código HTTP adequado — **400**, **404** ou **500** — deixando o controller sem nenhum `try/catch`.
