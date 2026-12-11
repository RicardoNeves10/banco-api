# Banco API - Spring Boot

API REST desenvolvida em Java com Spring Boot para simulação de operações bancárias (abertura de contas, depósitos, transferências e consulta de extrato).

## Tecnologias Utilizadas
* **Java 17+**
* **Spring Boot** (Spring Web)
* **Maven**
* **Insomnia** (testes de requisição HTTP)
* Spring Data JPA / Hibernate e Banco de Dados H2 (em memória)

## Arquitetura do Projeto
* `controller`: Endpoints REST e tratamento global de exceções (`@ExceptionHandler`).
* `service`: Regras de negócio e validações de saldo e contas.
* `model`: Entidade `ContaCorrente` com manipulação monetária via `BigDecimal`.
* `dto`: Objetos imutáveis (`record`) para entrada de dados.
* repository : Interfaces Spring Data JPA para persistência no banco de dados junto com controller, service, model e dto.

## Endpoints Disponíveis
* `POST /api/contas` — Abre uma nova conta corrente.
* `GET /api/contas/{numeroConta}` — Consulta saldo e extrato de uma conta.
* `POST /api/contas/{numeroConta}/depositar` — Realiza depósito em uma conta.
* `POST /api/contas/transferir` — Transfere valores entre duas contas.
