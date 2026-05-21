# Trabalho-Pratico-Individual-API-RESTful-com-Spring-Boot

## 📋 Descrição do Projeto

API RESTful desenvolvida com Spring Boot e PostgreSQL para o gerenciamento de uma biblioteca inclusiva, com foco em acessibilidade. O projeto foi desenvolvido como trabalho individual do Curso de Residência em TIC/Software (Serratec), na disciplina de Desenvolvimento de API RESTful. Todo o desenvolvimento foi registrado no repositório desde a criação do projeto pelo Spring Initializr (confira os primeiros commits) até o estado final completo. Para o docente Rômulo de Oliveira Lima.

**Aluno:** Bruno da Silva de Sousa Freitas

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3**
- **Spring Data JPA + Hibernate**
- **PostgreSQL**
- **Maven**
- **Bean Validation**
- **Swagger / OpenAPI**

- ## 📁 Estrutura do Projeto

  src/main/java/com/biblioteca/
  
  config/
  
  controller/
  
  dto
  
    /request/
  
    /response/
  
  entity/
  
  exception/
  
  repository/
  
  service/

## 🚀 Como Executar o Projeto

### Pré-requisitos

- JDK 17 ou superior
- PostgreSQL instalado
- Maven
- Postman instalado

- ### Configuração do Banco de Dados

1. Crie um banco de dados no PostgreSQL chamado `biblioteca_inclusiva`
2. Configure as credenciais no arquivo `src/main/resources/application.properties`

- application.properties
spring.datasource.url=jdbc:postgresql://localhost:5432/biblioteca_inclusiva
spring.datasource.username=postgres
spring.datasource.password=sua_senha

Executando a aplicação

Execute a classe BibliotecaInclusivaApplication diretamente pela IDE.

📌Endpoints Principais

Usuários

POST /usuarios - Criar

GET /usuarios - Listar todos

GET /usuarios/{id} - Buscar por ID

PUT /usuarios/{id} - Atualizar

DELETE /usuarios/{id} - Deletar

Livros

POST /livros - Criar

GET /livros - Listar todos

GET /livros/{id} - Buscar por ID

PUT /livros/{id} - Atualizar

DELETE /livros/{id} - Deletar

Categorias

POST /categorias - Criar

GET /categorias - Listar todos

GET /categorias/{id} - Buscar por ID

PUT /categorias/{id} - Atualizar

DELETE /categorias/{id} - Deletar

Empréstimos

POST /emprestimos - Criar

GET /emprestimos - Listar todos

GET /emprestimos/{id} - Buscar por ID

PATCH /emprestimos/{id}/devolucao - Atualizar devolução

DELETE /emprestimos/{id} - Deletar

📖Documentação

Acesse a documentação Swagger UI em:
http://localhost:8080/swagger-ui.html

Acesse a documentação api-docs em:
http://localhost:8080/v3/api-docs

⭐Funcionalidades Implementadas

✅CRUD completo para todas as entidades

✅Relacionamentos JPA (OneToOne, OneToMany, ManyToMany)

✅DTOs Request e Response

✅Bean Validation completa

✅Tratamento global de exceções (@ControllerAdvice)

✅Documentação com Swagger/OpenAPI

✅Uso correto de @JsonManagedReference e @JsonBackReference

✅Injeção de dependências via construtor

🗄️Banco de DadosPostgreSQL

Tabelas criadas automaticamente via spring.jpa.hibernate.ddl-auto=update

📞Contato

Aluno: Bruno da Silva de Sousa Freitas

GitHub: https://github.com/Brun0Fr3itas

<img width="750" height="600" alt="500" src="https://github.com/user-attachments/assets/663aa8a7-70f6-4439-8c3a-e5a637c0f257" />

fonte (https://http.cat/status/500)
