# Instruções para a Equipe de Front-end

Bem-vindos ao projeto **Smartdoc**! A arquitetura do projeto foi atualizada, e agora este repositório atua estritamente como uma API REST em Java/Spring Boot.

Abaixo estão as instruções e informações necessárias para integrar o front-end (que agora reside em um repositório separado) com o nosso back-end.

## 1. URL Base da API e Porta Padrão
Por padrão, ao executar o back-end localmente, a API estará rodando na seguinte porta:
**http://localhost:8080**

(Lembre-se de adicionar o prefixo das rotas, como `/api/...`, dependendo do endpoint que você deseja acessar).

## 2. Configurações de CORS
O CORS foi configurado para ser totalmente permissivo no ambiente local, de modo a não bloquear o desenvolvimento de vocês. 

- **Origens Liberadas (Localhost):**
  - `http://localhost:5173`
  - `http://localhost:3000`
  - `http://localhost:4200`
  - `http://localhost:8081`

- **Métodos Liberados:** `GET`, `POST`, `PUT`, `DELETE`, `OPTIONS`, `PATCH`
- **Headers Liberados:** Todos (`*`)
- **Requisições Pre-flight (`OPTIONS`):** Estão liberadas globalmente e não exigem token JWT, facilitando as chamadas dos navegadores.

## 3. Swagger UI (Contrato da API)
Nós adicionamos o Swagger (via springdoc-openapi) para que vocês possam visualizar de forma interativa todos os endpoints, mapeamentos de rotas, payloads de requisição e respostas esperadas (JSONs).

Quando o back-end estiver rodando, acesse:
👉 **[Swagger UI - http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)**

Caso precisem do JSON puro com as especificações OpenAPI:
👉 **[OpenAPI JSON - http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)**

---

Qualquer dúvida adicional sobre os contratos ou comportamentos da API, verifiquem o Swagger ou entrem em contato com a equipe de back-end. Bom desenvolvimento!
