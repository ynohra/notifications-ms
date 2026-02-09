# API de Agendamento de Notificações 

API REST desenvolvida em **Java 21** + **Spring Boot** para gerenciamento e agendamento de comunicações futuras.

Este projeto implementa uma estrutura robusta para registrar, consultar e cancelar agendamentos de envio de mensagens por múltiplos canais, com arquitetura preparada para futura implementação do envio real.

## 📌 Objetivo

Construir uma API capaz de:

- Registrar solicitações de envio futuro de comunicação

- Persistir os dados em banco relacional

- Permitir consulta do status do agendamento

- Permitir cancelamento

- Preparar a estrutura para processamento assíncrono futuro

## Arquitetura da Aplicação

O projeto segue o padrão Layered Architecture (Arquitetura em Camadas), promovendo separação de responsabilidades e manutenção facilitada.

```
src/main/java
│
├── config        → Configurações da aplicação
├── controller    → Camada de exposição REST
├── dto           → Objetos de transferência de dados
├── entity        → Entidades JPA (mapeamento do banco)
├── repository    → Acesso a dados (Spring Data JPA)
├── service       → Regras de negócio
└── scheduler     → Processamento agendado automático

```

🔹 Controller

Responsável por expor os endpoints REST e orquestrar as chamadas para a camada de serviço.

🔹 Service

Contém as regras de negócio, validações e controle de status do ciclo de vida da comunicação.

🔹 Repository

Interface de persistência utilizando Spring Data JPA para abstração do acesso ao banco.

🔹 Entity

Modelagem da tabela de agendamentos, incluindo controle de status e tipo de comunicação.

🔹 Scheduler

Executa verificações periódicas para identificar comunicações cuja data de envio foi atingida.

---

## Modelo de Domínio

A entidade principal contém os seguintes campos:

- `id`

- `dataHoraEnvio`

- `destinatario`

- `mensagem`

- `tipoComunicacao`

- `status`

### Enum Tipo de Comunicação

- EMAIL

- SMS

- PUSH

- WHATSAPP

### Enum Status

- PENDING

- SUCCESS

- ERROR

- CANCELED

O controle de status permite rastreabilidade e futura integração com serviços externos.

---

## Fluxo da Aplicação

**1.** Cliente envia requisição para agendar comunicação.

**2.** Controller recebe os dados.

**3.** Service aplica validações e define status inicial.

**4.** Repository persiste no banco.

**5.** Scheduler verifica periodicamente registros elegíveis para envio.

Futuramente, será possível integrar a camada de envio real e atualizar o status automaticamente.

---

## 🛠 Stack Tecnológica

| Tecnologia        | Finalidade                          |
|------------------|--------------------------------------|
| Java 21          | Linguagem principal                  |
| Spring Boot      | Estrutura da aplicação               |
| Spring Data JPA  | Persistência de dados                |
| Spring Scheduler | Processamento agendado automático    |
| MySQL            | Banco de dados relacional            |
| Docker           | Padronização do ambiente             |

---

## Banco relacional MySQL.

O modelo foi projetado considerando:

Controle de ciclo de vida da comunicação

Evolução futura sem necessidade de migração estrutural

Compatibilidade com possíveis integrações assíncronas

---

🐳 Execução com Docker
Subir o banco
```
docker-compose up -d
```

Executar aplicação
```
./mvnw spring-boot:run
```

Aplicação disponível em:
```
http://localhost:8080
```

📡 Endpoints
Criar Agendamento
```
POST /agendamentos
```

Body:
```
{
  "dataHoraEnvio": "2026-02-10T15:00:00",
  "destinatario": "usuario@email.com",
  "mensagem": "Seu boleto vencerá em 5 dias",
  "tipoComunicacao": "EMAIL"
}
```

Consultar Agendamento
```
GET /agendamentos/{id}
```

Cancelar Agendamento
```
DELETE /agendamentos/{id}
```

## Scheduler

O Spring Scheduler executa periodicamente uma rotina que:

- Busca comunicações com status AGENDADO

- Verifica se a data de envio foi atingida

- Permite futura integração com serviço de envio

- Atualiza o status conforme resultado do processamento

- Essa abordagem prepara o sistema para evolução sem alterar sua arquitetura principal.

## Testes

A aplicação contém testes unitários organizados por camada, garantindo:

- Validação das regras de negócio

- Segurança contra regressões

- Confiabilidade
  

Executar testes:
```
./mvnw test
```

## Decisões Técnicas

✔ Uso de Java + Spring Boot

Escolhido por robustez, maturidade no mercado e ampla adoção em sistemas corporativos.

✔ Banco Relacional (MySQL)

Adequado para controle estruturado de dados e rastreabilidade do ciclo de vida da comunicação.

✔ Separação em Camadas

Facilita manutenção, testes e evolução do sistema.

✔ Uso de Scheduler

Permite processamento automático de eventos baseados em tempo.

✔ Preparação para Escalabilidade

--- 

📄 Licença

MIT License


👩‍💻 Autor


Yasmin Nohra

Estudante de Engenharia de Software
