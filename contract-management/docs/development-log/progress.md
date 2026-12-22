# Histórico de desenvolvimento

## 2026-12-22 — Preparação da conexão PostgreSQL

### Ambiente

- Aplicação Java/Spring Boot em Windows.
- PostgreSQL 16 em Linux.
- Linux: `ip`.
- Windows: `ip`.
- PostgreSQL: porta `5432`.

### Atividades concluídas

1. Confirmada a versão Java 25 e execução bem-sucedida de `mvnw.cmd clean test` em etapa anterior.
2. Identificados os arquivos de configuração do PostgreSQL:
   - `/etc/postgresql/16/main/postgresql.conf`
   - `/etc/postgresql/16/main/pg_hba.conf`
3. Configurado `listen_addresses` para `localhost,ip`.
4. Adicionada regra temporária ao `pg_hba.conf` para permitir o IP Windows `ip` usando `scram-sha-256`.
5. Reiniciado o cluster PostgreSQL 16.
6. Confirmado que o PostgreSQL escuta na interface local e na interface de rede.
7. Confirmado que o pgAdmin voltou a conectar localmente.
8. Executado no Windows `Test-NetConnection ip -Port 5432`, com `TcpTestSucceeded : True`.

### Conceitos estudados

- Diferença entre `localhost` (`127.0.0.1`) e endereço IPv4 da rede local.
- ICMP e TCP.
- RTT (*Round-Trip Time*).
- Porta TCP e estado `LISTEN`.
- Responsabilidades de `postgresql.conf` e `pg_hba.conf`.
- Diferença entre conectividade TCP e autenticação no PostgreSQL.


### Observação

O teste `TcpTestSucceeded : True` confirma apenas o estabelecimento da conexão TCP. Ainda não comprova autenticação, existência do banco, permissões ou funcionamento da integração Spring Boot/PostgreSQL.
