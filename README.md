# API Tarefas

API REST simples para gerenciar tarefas.

## Como rodar

1. Ajuste `src/main/resources/application.properties` com as credenciais do MySQL.
2. Crie o schema no MySQL, por exemplo: `CREATE DATABASE api_tarefas;`
3. Rode com: `mvn spring-boot:run` ou gere o jar com `mvn package`.

## Endpoints

- `GET /tarefas` - listar todas
- `GET /tarefas/{id}` - buscar por id
- `POST /tarefas` - criar (JSON)
- `PUT /tarefas/{id}` - atualizar
- `DELETE /tarefas/{id}` - remover

## Testes

Use Postman ou similar. Há um collection de exemplo no arquivo `postman_collection_tarefas.json`.
