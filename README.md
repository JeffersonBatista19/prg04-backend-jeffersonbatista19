# PRG04 — Programação Web IV
## Atividade Prática — Aula 19: Métodos GET, POST, PUT e DELETE

**Instituição:** Instituto Federal de Educação, Ciência e Tecnologia da Bahia — IFBA Campus Irecê  
**Disciplina:** Programação Web IV (PRG04)  
**Aluno:** Jefferson Batista Amaral  
**Professor:** Jonatas Bastos  
**Data de entrega:** Novembro / 2026  

---

## 1. Descrição da Atividade

**Desafio — Mapeamento Completo dos Métodos HTTP no Controller.**
Implementar e mapear os métodos HTTP restantes no controller do projeto — **GET**, **PUT** e **DELETE** —, complementando a estrutura já iniciada com o **POST**, e validar cada endpoint com as requisições e códigos de resposta adequados.

| Entrega | Anotação | O que faz |
|---|---|---|
| 1 | `@GetMapping` | Listagem de todos os usuários e busca por ID |
| 2 | `@PutMapping` | Atualização de um registro |
| 3 | `@DeleteMapping` | Remoção de um registro |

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
| JUnit 5 + MockMvc | — | Testes automatizados dos endpoints |
| Postman | — | Teste manual dos endpoints |

---

## 3. Arquitetura do Projeto

A estrutura segue a padronização do projeto exemplo apresentado em aula (pacotes organizados por funcionalidade):

```
src/main/java/br/edu/ifba/prg04/backend/
├── Prg04BackendApplication.java              ← Ponto de entrada da aplicação
├── infrastructure/
│   ├── config/
│   │   └── CorsConfig.java                   ← Libera o acesso do frontend (CORS)
│   ├── entity/
│   │   └── PersistenceEntity.java            ← Classe base com o campo id
│   └── exception/
│       ├── BusinessException.java            ← Erro de regra de negócio → 400
│       ├── ResourceNotFoundException.java    ← Registro não encontrado  → 404
│       └── GlobalExceptionHandler.java       ← Converte exceções em respostas HTTP
└── usuario/
    ├── controller/
    │   └── UsuarioController.java            ← Endpoints REST (API)
    ├── dao/
    │   └── UsuarioIDao.java                  ← Acesso a dados (JpaRepository)
    ├── entity/
    │   └── Usuario.java                      ← Entidade (tabela "usuarios")
    └── service/
        ├── UsuarioIService.java              ← Contrato (interface) do serviço
        └── UsuarioService.java               ← Regras de negócio
```

### Responsabilidade de cada camada

- **Entity:** `Usuario` representa a tabela `usuarios` (`nome`, `email`, `senha`, `status`) e herda o `id` de `PersistenceEntity`.
- **Dao:** `UsuarioIDao` estende `JpaRepository`; o Spring Data JPA gera as consultas automaticamente.
- **Service:** `UsuarioIService` define o contrato e `UsuarioService` implementa as regras (campos obrigatórios, e-mail único, status padrão).
- **Controller:** `UsuarioController` expõe os endpoints, recebe as requisições, delega ao Service e devolve o `ResponseEntity` com o status HTTP adequado.
- **Exception:** `GlobalExceptionHandler` (`@RestControllerAdvice`) transforma as exceções do Service em respostas **400** ou **404** em JSON.

---

## 4. Endpoints da API

**URL base:** `http://localhost:8080`

| Método HTTP | Endpoint | Descrição | Status de Retorno |
|---|---|---|---|
| GET | `/usuarios/findall` | Retorna todos os usuários cadastrados | 200 OK |
| GET | `/usuarios/findbyid/{id}` | Retorna um usuário pelo ID | 200 OK / 404 Not Found |
| POST | `/usuarios/save` | Cadastra um novo usuário | 201 Created / 400 Bad Request |
| PUT | `/usuarios/update` | Atualiza um usuário (o `id` vai no corpo JSON) | 204 No Content / 400 Bad Request / 404 Not Found |
| DELETE | `/usuarios/delete/{id}` | Remove um usuário pelo ID | 204 No Content / 404 Not Found |

> A `senha` é aceita no corpo das requisições, mas **não** é devolvida nas respostas (`@JsonProperty(access = WRITE_ONLY)`).

---

## 5. Exemplos de Requisições (Postman)

A coleção pronta está em [`postman/PRG04-Usuarios.postman_collection.json`](postman/PRG04-Usuarios.postman_collection.json)
(Postman → **Import** → selecionar o arquivo). Cada requisição já confere o status esperado na aba *Test Results*.

### Entrega 1 — GET: listar todos
```
GET http://localhost:8080/usuarios/findall
```
Resposta: **200 OK** + lista JSON.

### Entrega 1 — GET: buscar por ID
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
Resposta: **201 Created** + usuário salvo. E-mail repetido ou campo obrigatório vazio: **400 Bad Request**.

### Entrega 2 — PUT: atualizar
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

### Entrega 3 — DELETE: remover
```
DELETE http://localhost:8080/usuarios/delete/3
```
Resposta: **204 No Content**. Com id inexistente: **404 Not Found**.

### Formato das respostas de erro
```json
{
  "timestamp": "2026-11-29T20:00:00",
  "status": 404,
  "erro": "Not Found",
  "mensagem": "Usuário com id=99 não encontrado."
}
```

---

## 6. Validação Automatizada

A classe `src/test/java/.../usuario/controller/UsuarioControllerTest.java` faz 10 requisições contra a API e confere os códigos de resposta:

| Teste | Esperado |
|---|---|
| GET findall | 200 + 5 usuários, sem senha no JSON |
| GET findbyid/1 | 200 |
| GET findbyid/99 | 404 |
| POST save | 201 |
| POST save (e-mail repetido) | 400 |
| PUT update | 204 e os dados realmente mudam |
| PUT update (id inexistente) | 404 |
| PUT update (sem id) | 400 |
| DELETE delete/3 | 204 e o usuário some |
| DELETE delete/99 | 404 |

Para rodar no IntelliJ: botão direito em `UsuarioControllerTest` → **Run**. Resultado: **10 testes, 0 falhas**.

---

## 7. Como Executar o Projeto

### Pré-requisitos
- Java 21 ou superior
- IntelliJ IDEA (recomendado)

### Passos
1. Clonar ou extrair o projeto
2. Abrir o IntelliJ IDEA → **File > Open** → selecionar a pasta do projeto
3. Aguardar o Maven baixar as dependências automaticamente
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

O projeto completa o mapeamento dos métodos HTTP no `UsuarioController`, utilizando `@GetMapping`, `@PostMapping`, `@PutMapping` e `@DeleteMapping`, junto com `@PathVariable` (variável de caminho `{id}`) e `@RequestBody` (desserialização do JSON via Jackson). Cada endpoint devolve o código HTTP adequado — **200**, **201**, **204**, **400** e **404** — e foi validado tanto por testes automatizados quanto pela coleção do Postman.
