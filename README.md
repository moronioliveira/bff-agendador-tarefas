# 🧭 Agendador de Tarefas: visão geral do sistema (BFF)

Ecossistema de **microsserviços em Java 21 + Spring Boot** para cadastro de usuários, agendamento de tarefas e envio de lembretes por e-mail. Este repositório é a porta de entrada planejada do sistema (camada **BFF — Backend For Frontend**) e o ponto de partida para entender como as peças se conectam.

## Os 4 repositórios

| Serviço | Responsabilidade | Banco | Porta | Repositório |
|---|---|---|---|---|
| **usuario** | Cadastro, login e emissão do JWT | PostgreSQL | 8080 | [moronioliveira/usuario](https://github.com/moronioliveira/usuario) |
| **agendador-tarefas** | CRUD de tarefas agendadas e status | MongoDB | 8081 | [moronioliveira/agendador-tarefas](https://github.com/moronioliveira/agendador-tarefas) |
| **notificacao** | Envio de e-mail HTML de lembrete | — (sem estado) | 8082 | [moronioliveira/notificacao](https://github.com/moronioliveira/notificacao) |
| **bff-agendador-tarefas** (este) | Entrada única para o front-end | — | — | você está aqui |

## Arquitetura

```mermaid
flowchart LR
    FE([Front-end / Cliente]) --> BFF

    subgraph SIS["Ecossistema Agendador de Tarefas"]
        BFF["bff-agendador-tarefas<br/>(ponto de entrada · em construção)"]
        USR["usuario :8080<br/>login + JWT (HS256, 1h)<br/>BCrypt"]
        AGD["agendador-tarefas :8081<br/>CRUD de tarefas"]
        NOT["notificacao :8082<br/>e-mail via SMTP + Thymeleaf"]
    end

    BFF -.->|planejado| USR
    BFF -.->|planejado| AGD
    AGD -->|"OpenFeign: GET /usuario?email="| USR
    AGD -.->|"planejado: POST /email"| NOT

    USR --- PG[("PostgreSQL")]
    AGD --- MG[("MongoDB")]
    NOT --> SMTP[["Servidor SMTP"]]
```

Linha contínua = já implementado. Linha tracejada = planejado (ver "Estado atual").

### Fluxo principal: criar uma tarefa

```mermaid
sequenceDiagram
    autonumber
    actor C as Cliente
    participant U as usuario
    participant A as agendador-tarefas
    participant M as MongoDB

    C->>U: POST /usuario/login
    U-->>C: Bearer JWT (1h)
    C->>A: POST /tarefas + Bearer JWT
    A->>A: filtro JWT: valida assinatura e expiração
    A->>U: GET /usuario?email=... (Feign, repassa o token)
    U-->>A: dados do usuário
    A->>M: grava tarefa (emailUsuario do token, status PENDENTE)
    A-->>C: 200 TarefasDTO
```

## Decisões de arquitetura (e por quê)

| Decisão | Motivo |
|---|---|
| **Microsserviços por responsabilidade** | Identidade, agenda e e-mail mudam por razões diferentes e falham de formas diferentes. Separados, evoluem e escalam de forma independente. |
| **Persistência poliglota** | Usuário e endereços são relacionais, com integridade → **PostgreSQL**. Tarefas são documentos autocontidos → **MongoDB**. Cada dado no banco que o serve melhor. |
| **JWT stateless** | Nenhum serviço guarda sessão. Qualquer instância valida o token e lê o e-mail do dono direto dele. |
| **E-mail do dono vem do token, nunca do corpo** | Impede criar ou listar tarefas em nome de outra pessoa alterando o JSON. |
| **OpenFeign entre serviços** | Cliente HTTP declarativo: uma interface Java descreve a chamada, fácil de testar e de trocar por *service discovery*. |
| **Camadas `controller → business → infrastructure` + DTOs** | Regra de negócio isolada do HTTP; a entidade (e o hash da senha) nunca saem pela API. |
| **BFF como entrada única** | O front-end falaria com um único endereço, que agrega e protege os serviços internos. |
| **Gradle/Maven wrappers + GitHub Actions** | Qualquer pessoa builda igual; todo PR para `main` compila e roda os testes. |

## Estado atual (transparência)

- ✅ **usuario**: cadastro, login com JWT, endereços e telefones.
- ✅ **agendador-tarefas**: CRUD completo, autenticação JWT, integração Feign com `usuario`.
- ✅ **notificacao**: envio de e-mail HTML por endpoint.
- 🚧 **BFF (este repositório)**: projeto Spring Boot 4 / Java 21 com OpenFeign já configurado como dependência; **as rotas de agregação ainda não foram implementadas**. Hoje o cliente fala direto com `usuario` e `agendador-tarefas`.
- 🚧 Disparo automático do lembrete: `agendador-tarefas` ainda não chama `notificacao` sozinho (falta um job `@Scheduled`).
- ✅ Segredos (chave JWT, SMTP, senha do banco) fora do código, via variáveis de ambiente (`JWT_SECRET`, `DB_PASSWORD`, `MAIL_PASSWORD`…).
- 🚧 Testes automatizados de regra de negócio e `docker-compose` para subir tudo junto.

## Como rodar o ecossistema localmente

Pré-requisitos: **JDK 21**, **PostgreSQL**, **MongoDB** (ex.: via Docker) e uma conta SMTP (ou MailHog).

```bash
# bancos
docker run -d --name pg-usuario -p 5432:5432 -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=db_usuario postgres:16
docker run -d --name mongo-tarefas -p 27017:27017 mongo:7

export JWT_SECRET="uma-chave-com-no-minimo-32-caracteres-aqui"   # a MESMA para usuario e agendador
export DB_PASSWORD=postgres

# 1) serviço de usuário  -> :8080
git clone https://github.com/moronioliveira/usuario.git && cd usuario && ./gradlew bootRun

# 2) agendador de tarefas -> :8081   (em outro terminal)
git clone https://github.com/moronioliveira/agendador-tarefas.git && cd agendador-tarefas && ./gradlew bootRun

# 3) notificação -> :8082            (em outro terminal)
git clone https://github.com/moronioliveira/notificacao.git && cd notificacao && ./gradlew bootRun
```

Cada serviço tem no seu README a configuração e exemplos de `curl`. Para subir este BFF:

```bash
git clone https://github.com/moronioliveira/bff-agendador-tarefas.git
cd bff-agendador-tarefas
./mvnw spring-boot:run
```

## Stack

Java 21 · Spring Boot 4 · Spring Security + JWT · Spring Data JPA · Spring Data MongoDB · Spring Cloud OpenFeign · Spring Mail + Thymeleaf · PostgreSQL · MongoDB · Lombok · Gradle e Maven · GitHub Actions
