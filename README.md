# 🛡️ API de Mitigação de Apostas Online
Projeto acadêmico da disciplina **Arquitetura Orientada a Serviços e Web Services (SOA)**, FIAP.

A aplicação expõe serviços REST para **denúncia, análise e bloqueio de sites de apostas ilegais**, contemplando modelagem, persistência em banco de dados Oracle e documentação com Swagger.

## Desenvolvido por:
- Eric de Carvalho Rodrigues - rm550249
- Victoria Franceschini Pizza - rm550609

---

## 📌 Funcionalidades
- **Cidadão**
    - Denunciar sites de apostas ilegais.
    - Consultar status de denúncias.
- **Analista**
    - Revisar denúncias pendentes.
    - Classificar sites por risco.
- **Público**
    - Acessar lista de sites bloqueados.

---

## 🏗️ Tecnologias utilizadas
- **Java 21**
- **Spring Boot 3.3.6**
- **Spring Web / Spring Data JPA**
- **Oracle Database 19c (SQL Developer)**
- **Hibernate Validation**
- **Springdoc OpenAPI 2.5.0 (Swagger UI)**

 <p align="center">
  <img src="https://img.shields.io/badge/Java-21-blue?logo=openjdk&logoColor=white" alt="Java"/>
  <img src="https://img.shields.io/badge/Spring_Boot-3.3.6-green?logo=springboot&logoColor=white" alt="Spring Boot"/>
  <img src="https://img.shields.io/badge/Oracle-Database-red?logo=oracle&logoColor=white" alt="Oracle DB"/>
</p>


---

## ⚙️ Configuração do ambiente

### Pré-requisitos
- Java 21+
- Maven 3.9+
- Oracle Database (FIAP cloud)

---

### Configuração do banco (`application.yml`)
```yaml
spring:
  datasource:
    url: jdbc:oracle:thin:@oracle.fiap.com.br:1521:ORCL
    username: rm550249
    password: 231204
    driver-class-name: oracle.jdbc.OracleDriver

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true

server:
  port: 8080
```
---

### Rodando o Projeto

```yaml

# Clonar o repositório
git clone https://github.com/seu-usuario/seu-repo.git
cd sprint

# Compilar e rodar
./mvnw clean spring-boot:run
```
---
### Denunciar site
POST /api/citizen/reports
Content-Type: application/json
---

### Exemplo de requisição

```yaml
{
"domain": "site-apostas123.com",
"descricao": "Site promovendo apostas ilegais",
"emailContato": "usuario@teste.com"
}
```
---

### Consultar denúncias pendentes
GET /api/analyst/sites/pending

---
### Exemplo de resposta

```yaml

[
  {
    "id": 1,
    "domain": "site-apostas123.com",
    "status": "PENDENTE",
    "riskScore": null
  }
]
```
---
### Revisar denúncia

```yaml
POST /api/analyst/sites/review
Content-Type: application/json
```
---
### Lista de sites bloqueados
```yaml
GET /api/public/blocklist
```
---
### Exemplo de resposta

```yaml
[
  {
    "domain": "site-apostas123.com",
    "status": "BLOQUEADO",
    "updatedAt": "2025-09-21T10:22:00Z"
  }
]
```
