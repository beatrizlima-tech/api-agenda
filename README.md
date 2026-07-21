# 📅 Agenda API

![Java](https://img.shields.io/badge/Java-25-red?style=for-the-badge\&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.0-green?style=for-the-badge\&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue?style=for-the-badge\&logo=postgresql)
![Docker](https://img.shields.io/badge/Docker-Container-2496ED?style=for-the-badge\&logo=docker)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-85EA2D?style=for-the-badge\&logo=swagger)
![License](https://img.shields.io/badge/license-MIT-lightgrey?style=for-the-badge)

---

## 📌 Sobre o projeto

A **Agenda API** é uma aplicação backend desenvolvida com **Java**, **Spring Boot** e **PostgreSQL** para o gerenciamento de categorias e tarefas de uma agenda.

O projeto utiliza arquitetura em camadas, separando as responsabilidades entre controllers, services, repositories, entidades e DTOs.

A API também está sendo preparada para integração com o frontend **Web Agenda**, desenvolvido em Angular.

---

## 🚀 Tecnologias utilizadas

* Java 25
* Spring Boot 4.1
* Spring Web
* Spring Data JPA
* Bean Validation
* PostgreSQL
* Docker
* Docker Compose
* PgAdmin
* Maven
* Swagger / OpenAPI
* Lombok

---

## 🏗️ Arquitetura do projeto

O projeto está organizado nas seguintes camadas:

```text
src/main/java/br/com/cotiinformatica/api_agenda
│
├── controllers
│   └── Recebem e respondem às requisições HTTP
│
├── dtos
│   └── Representam os dados de entrada e saída da API
│
├── entities
│   └── Representam as tabelas do banco de dados
│
├── handlers
│   └── Realizam o tratamento global de exceções
│
├── repositories
│   └── Realizam a comunicação com o banco de dados
│
└── services
    └── Contêm as regras de negócio da aplicação
```

---

## ✅ Funcionalidades implementadas

### Categorias

* Cadastro de categorias
* Atualização de categorias
* Exclusão de categorias
* Consulta de todas as categorias
* Consulta de categoria por ID
* Validação do nome da categoria
* Tratamento de categoria não encontrada
* Conversão entre entidade e DTO
* Persistência dos dados no PostgreSQL

### Estrutura de tarefas

* Entidade de tarefa
* Repository para tarefas
* Enum para definição de prioridade
* Estrutura preparada para implementação do CRUD

---

## 🧾 DTOs

Os DTOs de categoria foram desenvolvidos utilizando `record`, garantindo uma estrutura mais simples e imutável para a transferência de dados.

### CategoriaRequest

Responsável por receber os dados enviados para cadastro ou atualização de uma categoria.

Validações:

* O nome é obrigatório
* O nome deve possuir no mínimo 6 caracteres

Exemplo:

```json
{
  "nome": "Estudos"
}
```

### CategoriaResponse

Responsável por retornar os dados da categoria:

```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "nome": "Estudos"
}
```

---

## 🌐 Endpoints de categorias

URL base:

```text
/api/v1/categorias
```

| Método   | Endpoint                  | Descrição                      |
| -------- | ------------------------- | ------------------------------ |
| `POST`   | `/api/v1/categorias`      | Cadastra uma categoria         |
| `GET`    | `/api/v1/categorias`      | Consulta todas as categorias   |
| `GET`    | `/api/v1/categorias/{id}` | Consulta uma categoria pelo ID |
| `PUT`    | `/api/v1/categorias/{id}` | Atualiza uma categoria         |
| `DELETE` | `/api/v1/categorias/{id}` | Exclui uma categoria           |

---

## ⚠️ Tratamento de erros

A API possui um tratamento global de exceções por meio da classe `GlobalExceptionHandler`.

Atualmente são tratados:

* Erros de validação dos campos
* Tentativas de consultar categorias inexistentes
* Tentativas de atualizar categorias inexistentes
* Tentativas de excluir categorias inexistentes

Exemplo de erro de validação:

```json
{
  "nome": "Por favor, informe no mínimo 6 caracteres."
}
```

Exemplo de categoria não encontrada:

```json
{
  "error": "Categoria não encontrada."
}
```

---

## 🐳 Executando o banco com Docker

O projeto possui uma configuração do Docker Compose para executar:

* PostgreSQL
* PgAdmin

Para iniciar os containers, execute:

```bash
docker-compose up -d
```

Para verificar os containers em execução:

```bash
docker ps
```

Para encerrar os containers:

```bash
docker-compose down
```

---

## ▶️ Como executar o projeto

### 1. Clone o repositório

```bash
git clone https://github.com/beatrizlima-tech/api-agenda.git
```

### 2. Acesse a pasta do projeto

```bash
cd api-agenda
```

### 3. Inicie os containers

```bash
docker-compose up -d
```

### 4. Verifique a configuração do banco de dados

Confira as configurações presentes em:

```text
src/main/resources/application.properties
```

ou:

```text
src/main/resources/application.yml
```

### 5. Execute a aplicação

No Windows:

```bash
.\mvnw.cmd spring-boot:run
```

Também é possível executar o projeto diretamente pela IDE.

A API ficará disponível em:

```text
http://localhost:8083
```

---

## 📚 Documentação da API

Após iniciar a aplicação, a documentação do Swagger poderá ser acessada em:

```text
http://localhost:8083/swagger-ui.html
```

Caso a rota acima não seja localizada, utilize:

```text
http://localhost:8083/swagger-ui/index.html
```

---

## 🔜 Próximas etapas

* Implementar o CRUD completo de tarefas
* Criar DTOs de entrada e saída para tarefas
* Implementar validações de tarefas
* Relacionar tarefas e categorias
* Filtrar tarefas por prioridade
* Implementar autenticação com JWT
* Capturar o ID do usuário autenticado pelo token
* Integrar a API com o frontend Web Agenda
* Criar testes automatizados

---

## 👩‍💻 Autora

Desenvolvido por **Beatriz Lima de Oliveira**.

GitHub:
https://github.com/beatrizlima-tech
