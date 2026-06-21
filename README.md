# SGHSS - Gestão de Profissionais e Escalas de Atendimento

## Sobre o Projeto

Este projeto foi desenvolvido como atividade da disciplina de Projeto Multidisciplinar do curso de Análise e Desenvolvimento de Sistemas.

A aplicação consiste em uma API REST para gerenciamento de profissionais de saúde, especialidades, escalas de atendimento e períodos de indisponibilidade, simulando um módulo do Sistema de Gestão Hospitalar e de Serviços de Saúde (SGHSS) da instituição fictícia VidaPlus.

O objetivo do sistema é auxiliar no controle das equipes de saúde, permitindo organizar agendas, especialidades e disponibilidade dos profissionais.

---

## Tecnologias Utilizadas

* Java 21
* Spring Boot
* Spring Web
* Spring Data JPA
* H2 Database
* Gradle
* Postman
* IntelliJ IDEA

---

## Arquitetura do Projeto

O sistema foi desenvolvido seguindo a arquitetura em camadas:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
Banco de Dados
```

### Camadas

* **Controller:** recebe as requisições HTTP da API.
* **Service:** contém as regras de negócio.
* **Repository:** realiza a comunicação com o banco de dados.
* **Entity:** representa as tabelas do banco.

---

## Funcionalidades

### Profissionais

* Cadastrar profissional
* Listar profissionais
* Buscar profissional por ID
* Atualizar profissional
* Excluir profissional

### Especialidades

* Cadastrar especialidade
* Listar especialidades
* Buscar especialidade por ID
* Atualizar especialidade
* Excluir especialidade

### Relacionamento Profissional x Especialidade

* Vincular profissional a uma especialidade
* Relacionamento Many-to-Many

### Escalas

* Cadastrar escala para um profissional
* Consultar escalas cadastradas
* Excluir escala

### Indisponibilidades

* Registrar período de indisponibilidade
* Consultar indisponibilidades
* Excluir indisponibilidade

---

## Modelo de Dados

Entidades principais:

* Profissional
* Especialidade
* Escala
* Indisponibilidade

Relacionamentos:

```text
Profissional N ↔ N Especialidade

Profissional 1 ↔ N Escala

Profissional 1 ↔ N Indisponibilidade
```

---

## Endpoints Principais

### Profissionais

```http
GET /profissionais
GET /profissionais/{id}
POST /profissionais
PUT /profissionais/{id}
DELETE /profissionais/{id}
```

### Especialidades

```http
GET /especialidades
GET /especialidades/{id}
POST /especialidades
PUT /especialidades/{id}
DELETE /especialidades/{id}
```

### Vínculo de Especialidades

```http
POST /profissionais/{profissionalId}/especialidades/{especialidadeId}
```

### Escalas

```http
GET /escalas
GET /escalas/{id}
POST /escalas/profissional/{profissionalId}
DELETE /escalas/{id}
```

### Indisponibilidades

```http
GET /indisponibilidades
GET /indisponibilidades/{id}
POST /indisponibilidades/profissional/{profissionalId}
DELETE /indisponibilidades/{id}
```

---

## Exemplo de Cadastro de Profissional

```json
{
  "nome": "Ana Souza",
  "cpf": "12345678900",
  "telefone": "19999999999",
  "email": "ana@vidaplus.com",
  "registroProfissional": "CRM12345",
  "tipoProfissional": "Médico",
  "ativo": true
}
```

---

## Testes

Os testes da API foram realizados utilizando o Postman, validando:

* Operações CRUD;
* Relacionamentos entre entidades;
* Persistência dos dados;
* Retornos JSON;
* Integração entre as camadas da aplicação.

---

## Estrutura do Projeto

```text
src
└── main
    ├── java
    │   └── com.vidaplus.gestao_escalas
    │       ├── controller
    │       ├── service
    │       ├── repository
    │       └── entity
    │
    └── resources
```

---

## Autor

Projeto desenvolvido para fins acadêmicos na disciplina de Projeto Multidisciplinar do curso de Análise e Desenvolvimento de Sistemas.
