# Task Manager API

API REST simples para gerenciar tarefas (CRUD), construída com Spring Boot.

## Objetivo

Este projeto permite:
- criar tarefas
- listar tarefas
- buscar tarefa por ID
- atualizar tarefa
- deletar tarefa

## Tecnologias

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

## Pré-requisitos

- JDK 21+ instalado
- Maven (ou usar o wrapper `mvnw`)

## Como executar

No diretório raiz do projeto:

```bash
./mvnw spring-boot:run
```

No Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

A aplicação sobe em:

```text
http://localhost:8080
```

## Banco de dados (H2)

Atualmente está em memória (`jdbc:h2:mem`), então os dados são apagados ao reiniciar a aplicação.

## Endpoints

Base path: `/tasks`

| Método | Rota         | Descrição                  |
|--------|--------------|----------------------------|
| POST   | `/tasks`     | Cria uma nova tarefa       |
| GET    | `/tasks`     | Lista todas as tarefas     |
| GET    | `/tasks/{id}`| Busca tarefa por ID        |
| PUT    | `/tasks/{id}`| Atualiza uma tarefa        |
| DELETE | `/tasks/{id}`| Remove uma tarefa por ID   |

## Exemplo de payload

### POST /tasks

```json
{
  "titulo": "Estudar Spring Boot",
  "descricao": "Revisar controller e service",
  "status": "PENDENTE"
}
```

### PUT /tasks/{id}

```json
{
  "titulo": "Estudar Spring Boot - atualizado",
  "descricao": "Incluir testes de integração",
  "status": "CONCLUIDA"
}
```

## Exemplos com curl

Criar tarefa:

```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Estudar API","descricao":"Treinar endpoints","status":"PENDENTE"}'
```

Listar tarefas:

```bash
curl http://localhost:8080/tasks
```

Buscar por ID:

```bash
curl http://localhost:8080/tasks/1
```

Atualizar tarefa:

```bash
curl -X PUT http://localhost:8080/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"titulo":"API pronta","descricao":"CRUD completo","status":"CONCLUIDA"}'
```

Deletar tarefa:

```bash
curl -X DELETE http://localhost:8080/tasks/1
```

## Estrutura do projeto

```text
src/main/java/com/pedro/taskmanager
  ├─ controller   -> camada HTTP
  ├─ service      -> regras de negócio
  ├─ repository   -> acesso ao banco
  └─ model        -> entidades e enums
```

## Próximos passos sugeridos

- Adicionar DTOs e validação com `@Valid`
- Padronizar tratamento de erros com `@RestControllerAdvice`
- Adicionar testes de integração para os endpoints
- Gerar documentação com Swagger/OpenAPI
