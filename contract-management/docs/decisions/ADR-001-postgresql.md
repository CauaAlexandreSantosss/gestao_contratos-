# ADR-001: Utilização do PostgreSQL

- **Status:** Aceita
- **Data:** 2026-12-22
- **Contexto:** Projeto Back-end 1

## Contexto

A aplicação precisa de um banco relacional para armazenar informações de gestão comercial e contratos. O projeto também pretende tratar consistência transacional, concorrência, auditoria e operações de faturamento no futuro.

## Decisão

Utilizar PostgreSQL como sistema gerenciador de banco de dados relacional.

O ambiente de desenvolvimento atual mantém o servidor PostgreSQL 16 em uma máquina Linux e a aplicação Java em uma máquina Windows, comunicando-se pela rede local.

## Consequências positivas

- Banco relacional com suporte a transações e restrições de integridade.
- Compatibilidade com o ecossistema Java/Spring por meio de JDBC e Hibernate.
- Recursos adequados para estudar concorrência, bloqueios e consistência de dados.

## Consequências e cuidados

- A conexão entre máquinas exige configuração de rede e autenticação.
- Credenciais devem ser protegidas e não podem ser versionadas.
- O acesso remoto deve ser restrito aos clientes necessários.
- A estrutura do banco e as migrações precisam ser versionadas à medida que forem criadas.

## Observações

Esta decisão registra a escolha tecnológica. Estratégias de migração de esquema, backup e restauração serão documentadas em etapas próprias.
