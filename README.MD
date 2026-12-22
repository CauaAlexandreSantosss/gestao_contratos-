# Gestão de Contratos

API REST para gestão comercial e administração de contratos, desenvolvida como projeto de portfólio backend.

O projeto tem como objetivo centralizar informações de clientes, operadoras, planos e contratos, oferecendo uma base para evoluir posteriormente para módulos de faturamento e conferência de faturas.

> **Status:** Em desenvolvimento.

## Objetivos

- Desenvolver uma API REST utilizando Java e Spring Boot.
- Aplicar princípios de arquitetura em camadas e separação de responsabilidades.
- Implementar persistência de dados com PostgreSQL.
- Trabalhar com integridade referencial, transações e consistência dos dados.
- Desenvolver regras de negócio relacionadas à gestão de contratos.
- Evoluir a aplicação com testes automatizados, auditoria e controle de concorrência.

## Tecnologias

| Tecnologia | Finalidade |
|---|---|
| Java 25 | Linguagem principal |
| Spring Boot 4.2.1 | Framework backend |
| Spring Web MVC | Construção da API REST |
| Spring Data JPA | Persistência e acesso a dados |
| Hibernate | ORM |
| PostgreSQL 16 | Banco de dados relacional |
| Maven | Gerenciamento de dependências |
| Git | Versionamento |

## Arquitetura

A aplicação utiliza a abordagem de **monólito modular**, organizada em três camadas principais:

```text
src/
├── main/
│   ├── java/com/santos/contract/management/
│   │   ├── presentation/
│   │   ├── business/
│   │   ├── data/
│   │   └── ContractManagementApplication.java
│   │
│   └── resources/
│       └── application.properties
│
└── test/
```

### Responsabilidades

- **Presentation:** recebe requisições HTTP, valida entradas e disponibiliza os endpoints.
- **Business:** concentra as regras de negócio e os processos da aplicação.
- **Data:** gerencia a persistência e o acesso ao banco de dados.

A separação busca reduzir o acoplamento e facilitar a manutenção e evolução do sistema.

## Domínio da aplicação

O domínio está direcionado à gestão comercial e contratual, contemplando:

- Clientes.
- Operadoras.
- Planos.
- Contratos.
- Solicitações contratuais.
- Auditoria de operações.

A implementação será evoluída gradualmente, conforme as etapas de desenvolvimento.

## Configuração do ambiente

### Pré-requisitos

- Java JDK 25.
- Maven ou Maven Wrapper.
- PostgreSQL 16.
- Git.

### Clonar o repositório

```bash
git clone https://github.com/CauaAlexandreSantosss/gestao_contratos-.git
cd gestao_contratos-/contract-management
```

### Configurar o banco de dados

Crie o banco PostgreSQL e configure as variáveis de ambiente utilizadas pela aplicação:

```text
DB_URL=jdbc:postgresql://<POSTGRESQL_HOST>:5432/gestao_contratos
DB_USERNAME=<DATABASE_USER>
DB_PASSWORD=<DATABASE_PASSWORD>
```

Não versione senhas ou credenciais reais no repositório.

### Executar os testes

No Windows:

```powershell
.\mvnw.cmd clean test
```

No Linux:

```bash
./mvnw clean test
```

### Executar a aplicação

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux:

```bash
./mvnw spring-boot:run
```

## Documentação

A documentação técnica e as decisões de arquitetura estão disponíveis na pasta `docs/`.

```text
docs/
├── architecture/
├── database/
├── decisions/
└── development-log/
```

## Próximas etapas

- [ ] Finalizar configuração da conexão PostgreSQL.
- [ ] Definir e implementar o modelo de dados.
- [ ] Implementar entidades e relacionamentos.
- [ ] Desenvolver os primeiros endpoints REST.
- [ ] Implementar validações e tratamento global de exceções.
- [ ] Adicionar testes unitários e de integração.
- [ ] Implementar transações e auditoria.
- [ ] Evoluir para os módulos de faturamento e conferência de faturas.

## Autor

Desenvolvido como projeto de estudo e portfólio, com foco em desenvolvimento backend, arquitetura de software, bancos de dados relacionais e engenharia de APIs.