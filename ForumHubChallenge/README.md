# 📚 Forum Hub API

API REST desenvolvida com **Spring Boot** para gerenciamento de tópicos de um fórum de discussão.

O projeto foi desenvolvido como parte do **Challenge Back-End da Alura**, com o objetivo de praticar a criação de APIs REST utilizando Java e o ecossistema Spring.

---

# 🚀 Tecnologias utilizadas

* Java 17
* Spring Boot
* Spring Data JPA
* Spring Security
* Flyway Migration
* MySQL
* Maven
* IntelliJ IDEA

---

# 🏗️ Arquitetura do Projeto

O projeto segue uma estrutura em camadas para facilitar manutenção e escalabilidade.

```
src/main/java/com/example/ForumHubChallenge

controller
domain
   ├── topico
   ├── usuario
   └── curso
repository
service
infra
```

Descrição das camadas:

| Camada     | Função                     |
| ---------- | -------------------------- |
| Controller | Recebe as requisições HTTP |
| Domain     | Contém as entidades e DTOs |
| Repository | Acesso ao banco de dados   |
| Service    | Regras de negócio          |
| Infra      | Configurações e segurança  |

---

# 🗄️ Banco de Dados

O banco de dados foi modelado com três entidades principais:

### Usuários

Responsáveis por criar tópicos no fórum.

### Cursos

Categoria do tópico.

### Tópicos

Conteúdo criado pelos usuários.

### Relacionamentos

```
Usuario 1:N Topico
Curso   1:N Topico
```

---

# 📂 Estrutura das Tabelas

### Tabela: usuarios

| Campo | Tipo    |
| ----- | ------- |
| id    | BIGINT  |
| nome  | VARCHAR |
| email | VARCHAR |
| senha | VARCHAR |

### Tabela: cursos

| Campo | Tipo    |
| ----- | ------- |
| id    | BIGINT  |
| nome  | VARCHAR |

### Tabela: topicos

| Campo        | Tipo     |
| ------------ | -------- |
| id           | BIGINT   |
| titulo       | VARCHAR  |
| mensagem     | TEXT     |
| data_criacao | DATETIME |
| estado       | VARCHAR  |
| autor_id     | BIGINT   |
| curso_id     | BIGINT   |

---

# ⚙️ Configuração do Projeto

### 1️⃣ Criar o banco de dados

```sql
CREATE DATABASE forumhub;
```

---

### 2️⃣ Configurar `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost/forumhub
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true

spring.flyway.enabled=true
spring.flyway.locations=classpath:db/migration
```

---

# ▶️ Executando o Projeto

1. Clonar o repositório

```
git clone https://github.com/seuusuario/forumhub.git
```

2. Abrir o projeto no **IntelliJ**

3. Executar a classe:

```
ForumHubChallengeApplication
```

O Spring Boot iniciará o servidor na porta:

```
http://localhost:8080
```

---

# 📡 Endpoints da API

### Criar tópico

```
POST /topicos
```

Exemplo JSON:

```json
{
  "titulo": "Erro no Spring",
  "mensagem": "Não consigo conectar ao banco",
  "estado": "ABERTO"
}
```

---

### Listar tópicos

```
GET /topicos
```

---

### Buscar tópico por ID

```
GET /topicos/{id}
```

---

### Atualizar tópico

```
PUT /topicos/{id}
```

---

### Deletar tópico

```
DELETE /topicos/{id}
```

---

# 🔐 Segurança

O projeto utiliza **Spring Security** para proteger os endpoints da API.

As requisições exigem autenticação para acesso.

---

# 🧪 Testando a API

A API pode ser testada utilizando ferramentas como:

* Postman
* Insomnia
* Thunder Client (VS Code)

---

# 📖 Migrações do Banco

As tabelas do banco são criadas automaticamente através do **Flyway**.

Arquivo de migration:

```
db/migration/V1__create_tables.sql
```

---
