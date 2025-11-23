Adão Yuri Ferreira da Silva: RM559223

João Vitor Lopes Santana: RM560781

Link YouTube: 

https://youtu.be/PMiN_iNOp8E

ou

https://www.youtube.com/watch?v=PMiN_iNOp8E



# 🛡️ WorkSafe API — Spring Boot + PostgreSQL

A **WorkSafe API** é uma aplicação backend desenvolvida em **Java 17**, utilizando **Spring Boot 3**, **JPA/Hibernate**, e **PostgreSQL**, com o objetivo de gerenciar usuários e permitir operações completas de CRUD para fins de demonstração acadêmica (Global Solution – FIAP).

Este projeto faz parte da trilha de **DevOps**, demonstrando:
- Configuração de ambiente
- Deploy e execução em VM Linux
- Conexão com banco PostgreSQL
- Evidência de persistência dos dados
- Operações CRUD via `curl`
- Organização de repositório GitHub

---

##  Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.2.2**
- **Spring Web**
- **Spring Data JPA**
- **PostgreSQL**
- **Hibernate**
- **Maven**
- **VM Linux (Azure)**
- **CMD / Git Bash / Curl**
- **IntelliJ IDEA**

---

##  Banco de Dados — PostgreSQL

### Configuração no `application.properties`:

- spring.datasource.url=jdbc:postgresql://localhost:5432/worksafe_db
- spring.datasource.username=postgres
- spring.datasource.password=postgres123
- spring.jpa.hibernate.ddl-auto=update
- spring.jpa.show-sql=true

### API Endpoints — CRUD Completo
🟢 CREATE — Criar Usuário
CMD (Windows)

curl -i -X POST http://localhost:8080/api/users ^
-H "Content-Type: application/json" ^
-d "{\"name\":\"Yuri\",\"email\":\"yuri@example.com\",\"position\":\"Analista\",\"workMode\":\"remote\"}"

🔵 READ — Listar Usuários

curl http://localhost:8080/api/users

🔵 READ — Buscar por ID

curl http://localhost:8080/api/users/1

🟡 UPDATE — Atualizar Usuário

curl -i -X PUT http://localhost:8080/api/users/1 ^
-H "Content-Type: application/json" ^
-d "{\"name\":\"Yuri Atualizado\",\"email\":\"yuri@example.com\",\"position\":\"Senior\",\"workMode\":\"hybrid\"}"

🔴 DELETE — Remover Usuário

curl -i -X DELETE http://localhost:8080/api/users/1

### Rodar com Maven

mvn clean spring-boot:run


