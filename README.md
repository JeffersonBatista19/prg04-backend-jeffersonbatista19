# PRG04 — Backend (API REST Spring Boot)

**Aula 18 — Conectando Frontend com Backend**

API REST desenvolvida em Spring Boot para o projeto PRG04, seguindo a arquitetura em camadas ensinada em aula.

---

## Arquitetura em Camadas

```
src/main/java/br/edu/ifba/prg04/backend/
├── Prg04BackendApplication.java       ← Ponto de entrada
├── model/
│   └── Usuario.java                   ← Entity (mapeada no BD)
├── repository/
│   └── UsuarioRepository.java         ← Acesso a dados (JpaRepository)
├── service/
│   └── UsuarioService.java            ← Regras de negócio
├── controller/
│   └── UsuarioController.java         ← Endpoints REST
└── config/
    └── CorsConfig.java                ← Configuração CORS (frontend)
```

---

## Pré-requisitos

- **Java 17** ou superior → https://adoptium.net
- **Maven** (ou use o `mvnw` incluído no projeto)
- **IntelliJ IDEA** (recomendado) ou VS Code com extensão Spring

---

## Como rodar

### 1. Importar no IntelliJ IDEA
1. Abrir IntelliJ → **File > Open** → selecionar a pasta `prg04-backend`
2. O IntelliJ detecta automaticamente o `pom.xml` e baixa as dependências
3. Aguardar o Maven baixar tudo (barra de progresso no canto inferior)
4. Executar a classe `Prg04BackendApplication` (botão ▶ verde)

### 2. Via terminal (Maven)
```bash
cd prg04-backend
./mvnw spring-boot:run      # Linux/Mac
mvnw.cmd spring-boot:run    # Windows
```

---

## Endpoints da API

Base URL: `http://localhost:8080`

| Método | Rota                         | Ação              | Status de Retorno |
|--------|------------------------------|-------------------|-------------------|
| GET    | /usuarios/findall            | Listar todos      | 200 OK            |
| GET    | /usuarios/findbyid/{id}      | Buscar por ID     | 200 OK / 404      |
| POST   | /usuarios/save               | Cadastrar         | 201 Created       |
| PUT    | /usuarios/update/{id}        | Atualizar         | 200 OK / 404      |
| DELETE | /usuarios/delete/{id}        | Remover           | 204 No Content    |

---

## Testando com Postman

### Configuração inicial
1. Baixar Postman em https://www.postman.com/downloads
2. Criar uma **Collection** chamada `PRG04API`

### Exemplos de requisições

#### GET — Listar todos os usuários
```
GET http://localhost:8080/usuarios/findall
```

#### GET — Buscar usuário por ID
```
GET http://localhost:8080/usuarios/findbyid/1
```

#### POST — Cadastrar novo usuário
```
POST http://localhost:8080/usuarios/save
Content-Type: application/json

{
  "nome": "João Silva",
  "email": "joao.silva@email.com",
  "senha": "minhasenha123",
  "status": "Ativo"
}
```

#### PUT — Atualizar usuário
```
PUT http://localhost:8080/usuarios/update/1
Content-Type: application/json

{
  "nome": "João Atualizado",
  "email": "joao.novo@email.com",
  "senha": "novasenha456",
  "status": "Inativo"
}
```

#### DELETE — Remover usuário
```
DELETE http://localhost:8080/usuarios/delete/1
```

---

## Console do banco de dados (H2)

Acesse `http://localhost:8080/h2-console` com:
- **JDBC URL:** `jdbc:h2:mem:prg04db`
- **User:** `sa`
- **Password:** *(vazio)*

---

## Dependências (pom.xml)

| Dependência         | Para que serve                                   |
|---------------------|--------------------------------------------------|
| spring-boot-starter-web   | Cria endpoints REST (@RestController)      |
| spring-boot-starter-data-jpa | Acesso ao BD via JPA/Hibernate           |
| h2                  | Banco em memória para desenvolvimento            |
| lombok              | Elimina getters/setters repetitivos              |

---

## Como criar o repositório no GitHub

```bash
# 1. Inicializar Git
git init
git add .
git commit -m "feat: criação do backend Spring Boot — Aula 18

Co-Authored-By: Claude Sonnet 4.6 <noreply@anthropic.com>"

# 2. Criar repositório no GitHub com nome: prg04-backend-jeffersonbatista19
# (faça isso em github.com → New repository)

# 3. Conectar e enviar
git remote add origin https://github.com/JeffersonBatista19/prg04-backend-jeffersonbatista19.git
git branch -M main
git push -u origin main
```
