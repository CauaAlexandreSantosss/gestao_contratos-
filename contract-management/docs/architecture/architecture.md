# Arquitetura da aplicação

## 1. Objetivo

O Projeto Back-end 1 é uma API de gestão comercial e de contratos. A evolução planejada inclui funcionalidades relacionadas a faturamento e conferência de faturas de operadoras.

## 2. Direção arquitetural

A direção acordada é um **monólito modular**: uma aplicação e um processo de implantação, com módulos organizados por responsabilidade.

Essa escolha evita a complexidade operacional prematura de microserviços, sem abandonar separação de responsabilidades.

## 3. Organização inicial do código

Pacote-base:

`com.santos.contract.management`

Estrutura inicial:

```text
com.santos.contract.management
├── business
├── data
├── presentation
└── ContractManagementApplication.java
```

Responsabilidades pretendidas:

- `presentation`: entrada HTTP, controllers, DTOs de entrada/saída e tratamento de requisições.
- `business`: regras de negócio, validações e casos de uso.
- `data`: persistência, repositórios e integração com o banco de dados.

A classe principal Spring Boot permanece no pacote-base para que o component scan alcance os subpacotes.

## 4. Fluxo esperado de uma requisição

```text
Cliente HTTP
    |
    v
Presentation (Controller)
    |
    v
Business (regra de negócio / caso de uso)
    |
    v
Data (repositório / persistência)
    |
    v
PostgreSQL
```

A camada de apresentação não deve concentrar regras de negócio nem executar SQL diretamente.

## 5. Tecnologias previstas

- Java 25
- Spring Boot 4.2.0
- Maven
- Spring MVC
- Spring Data JPA / Hibernate (dependência a confirmar no `pom.xml`)
- PostgreSQL 16
- Git

## 6. Princípios técnicos

- Separação de responsabilidades.
- Validação de entrada e regras de negócio.
- Uso de transações quando uma operação envolver múltiplas alterações relacionadas.
- Atenção à consistência, concorrência e idempotência.
- Auditoria de operações relevantes.
- Testes automatizados.
- Credenciais fora do controle de versão.

## 7. Estado

Este documento registra a direção arquitetural inicial. Detalhes de módulos, entidades, relacionamentos e contratos de API devem ser atualizados conforme forem implementados e validados.
