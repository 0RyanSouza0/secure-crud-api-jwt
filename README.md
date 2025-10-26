# 🔐 Secure CRUD API with Spring Boot, JWT and Role-Based Access

Esta é uma API RESTful desenvolvida com **Spring Boot** que implementa:
- Autenticação via **JWT**
- Controle de acesso baseado em roles (`admin`, `user`)
- **CRUD de Usuários**
- **CRUD de Produtos**

Ideal para estudos, testes de autenticação e como base para sistemas com controle de permissões.

---

## 🚀 Tecnologias utilizadas

- Java 21+
- Spring Boot 3.x
- Spring Security
- JWT (JSON Web Token)
- Spring Data JPA
- H2 Database 
- Swagger/OpenAPI (documentação)
- Maven

---

## 📦 Funcionalidades

### 🧑‍💼 Autenticação e Autorização
- Registro de novos usuários
- Login e geração de token JWT
- Proteção de endpoints com base em roles
- Controle de acesso:  
  - `admin`: acesso total (CRUD completo)  
  - `user`: acesso restrito (ex: leitura apenas)

### 👤 CRUD de Usuários (`/api/users`)
- `GET /api/usuarios` — Listar todos (admin)
- `GET /api/usuarios/{id}` — Buscar por ID (admin)
- `POST /api/usuarios` — Criar usuário (admin)
- `PUT /api/usuarios/{id}` — Atualizar (admin)
- `DELETE /api/usuarios/{id}` — Remover (admin)

### 📦 CRUD de Produtos (`/api/products`)
- `GET /api/produtos` — Listar todos (admin,user)
- `GET /api/produtos/{id}` — Buscar por ID (admin)
- `POST /api/produtos` — Criar produto (admin)
- `PUT /api/produtos/{id}` — Atualizar (admin)
- `DELETE /api/produtos/{id}` — Remover (admin)

---

## 🧪 Como testar

### Requisitos:
- Java 17
- Maven 3+

### Rodar:
http://18.231.134.29:8080/swagger-ui/index.html
