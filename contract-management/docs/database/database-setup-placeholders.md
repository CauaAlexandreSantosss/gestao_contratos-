# Configuração do PostgreSQL

Este documento descreve a configuração de desenvolvimento usada pelo projeto `contract-management` para conectar uma aplicação executada em uma máquina Windows a um PostgreSQL hospedado em uma máquina Linux.

> **Importante:** os endereços abaixo são placeholders. Substitua-os pelos endereços da sua própria rede local. Não publique IPs privados da sua rede, senhas ou credenciais reais sem necessidade.

## 1. Ambiente

| Item | Valor |
|---|---|
| Sistema operacional do banco | Linux |
| Sistema operacional da aplicação | Windows |
| PostgreSQL | 16 |
| Porta padrão | `5432` |
| Banco de dados | `gestao_contratos` |
| Usuário da aplicação | `contract_app` |
| IP da máquina PostgreSQL | `<POSTGRESQL_LAN_IP>` |
| IP da máquina da aplicação | `<APPLICATION_MACHINE_IP>` |

## 2. Arquivos de configuração

No Ubuntu/Debian com PostgreSQL 16, os arquivos normalmente ficam em:

- `/etc/postgresql/16/main/postgresql.conf`
- `/etc/postgresql/16/main/pg_hba.conf`

Os caminhos podem variar conforme a distribuição e a instalação.

## 3. Configurar o endereço de escuta

No arquivo `postgresql.conf`, configure `listen_addresses` para aceitar conexões locais e da interface de rede apropriada:

```ini
listen_addresses = 'localhost,<POSTGRESQL_LAN_IP>'
```

Substitua `<POSTGRESQL_LAN_IP>` pelo endereço LAN da máquina que hospeda o PostgreSQL.

Essa configuração define em quais interfaces de rede o servidor PostgreSQL aceitará conexões. Não use `'*'` sem entender e restringir adequadamente a exposição do serviço.

Após alterar a configuração, reinicie o serviço. Em sistemas com `pg_ctlcluster`, por exemplo:

```bash
sudo pg_ctlcluster 16 main restart
```

Verifique se o PostgreSQL está escutando na porta esperada:

```bash
sudo ss -lntp | grep 5432
```

## 4. Autorizar a máquina da aplicação

No arquivo `pg_hba.conf`, autorize somente o banco, o usuário e o endereço da máquina que executa a aplicação:

```ini
host    gestao_contratos    contract_app    <APPLICATION_MACHINE_IP>/32    scram-sha-256
```

Substitua `<APPLICATION_MACHINE_IP>` pelo endereço LAN da máquina Windows.

A regra limita a conexão:
- ao banco `gestao_contratos`;
- ao usuário `contract_app`;
- ao endereço específico da máquina da aplicação;
- à autenticação SCRAM-SHA-256.

Evite regras amplas como `0.0.0.0/0` ou permissões desnecessárias para todos os bancos e usuários.

Depois de alterar `pg_hba.conf`, recarregue a configuração:

```bash
sudo systemctl reload postgresql
```

## 5. Verificar conectividade a partir do Windows

No PowerShell da máquina que executa a aplicação:

```powershell
Test-NetConnection <POSTGRESQL_LAN_IP> -Port 5432
```

O resultado `TcpTestSucceeded : True` indica que foi possível estabelecer uma conexão TCP com o endereço e a porta. Isso **não** comprova, por si só, que o usuário, a senha ou o banco estejam corretos.

## 6. Configuração da aplicação Spring Boot

Mantenha os dados de conexão fora do código-fonte e forneça-os por variáveis de ambiente:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

Exemplo de valores locais para variáveis de ambiente:

```text
DB_URL=jdbc:postgresql://<POSTGRESQL_LAN_IP>:5432/gestao_contratos
DB_USERNAME=contract_app
DB_PASSWORD=<LOCAL_SECRET>
```

Não substitua `<LOCAL_SECRET>` por uma senha real em arquivos versionados. Não envie senhas, tokens ou arquivos locais de configuração ao Git.

## 7. Segurança e versionamento

- Não use o usuário administrativo `postgres` como usuário da aplicação.
- Conceda à aplicação somente as permissões necessárias.
- Não publique senhas, tokens, chaves ou arquivos `.env`.
- Evite publicar endereços e detalhes desnecessários da rede local.
- Se uma credencial real for exposta, troque-a; apagar o texto do arquivo não invalida uma credencial já divulgada.
- Revise o histórico do Git antes de publicar o repositório.

## 8. Checklist

- [ ] PostgreSQL está em execução.
- [ ] `listen_addresses` inclui a interface de rede necessária.
- [ ] `pg_hba.conf` permite somente o banco, usuário e IP necessários.
- [ ] A porta `5432` está acessível pela máquina da aplicação.
- [ ] O usuário `contract_app` existe e possui senha configurada.
- [ ] O banco `gestao_contratos` existe e tem as permissões necessárias.
- [ ] A aplicação utiliza variáveis de ambiente para as credenciais.
- [ ] Nenhum segredo ou IP privado real foi incluído na documentação pública.
