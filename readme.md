# 🗓️ Tá Agendado

Projeto **Tá Agendado** — sistema em desenvolvimento para gerenciamento de agendamentos e empresas.  
Atualmente em construção 🏗️.

---

## 🚀 Tecnologias

- Java 21 (JDK 21)  
- Spring Boot 3  
- Maven  
- MySQL  
- Docker / Docker Compose  

---

## ⚙️ Requisitos

- [JDK 21](https://adoptium.net/)  
- [Maven](https://maven.apache.org/)  
- [Docker](https://www.docker.com/)  

---

## ▶️ Como rodar

### 🐳 Com Docker
```bash
docker compose up
```
### 💻 Localmente (usando o MySQL do Docker e Powershell do Windows)
```bash
docker compose up -d mysql
mvn spring-boot:run "-Dspring-boot.run.profiles=local"
```
