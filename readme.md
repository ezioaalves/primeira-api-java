# Minha Primeira API com Spring Boot

Este projeto é uma aplicação simples desenvolvida com Spring Boot como parte de uma atividade acadêmica. O objetivo é demonstrar a criação de endpoints REST básicos.

**Aluno:** Ézio de Araújo Alves

---

## 🎯 Objetivo da Aplicação

O objetivo principal desta aplicação é criar dois endpoints web:
1. Um endpoint que retorna uma mensagem de boas-vindas genérica.
2. Um endpoint que retorna uma mensagem de boas-vindas personalizada, recebendo um nome como parâmetro na URL.

A aplicação foi desenvolvida sem a necessidade de um banco de dados.

---

## 🚀 Como Executar Localmente

Para executar este projeto em sua máquina local, siga os passos abaixo:

**Pré-requisitos:**
* JDK 21
* Maven

**Passos:**
1. Clone este repositório para sua máquina.
2. Abra um terminal na pasta raiz do projeto.
3. Execute o seguinte comando para iniciar a aplicação:
   ```bash
   ./mvnw spring-boot:run```
4. A aplicação estará rodando em http://localhost:8080.

---

## Endpoints Criados

A aplicacao expoem os seguintes endpoints:

### 1. Mensagem de Boas-Vindas

* **URL:** `/boas-vindas`
* **Metodo:** GET
* **Descricao:** Retorna uma mensagem de boas-vindas padrao.
* **Exemplo de Resposta:** "Seja muito bem-vindo(a) a minha primeira aplicacao Spring!"
* **URL de Teste:** http://localhost:8080/boas-vindas

### 2. Mensagem Personalizada

* **URL:** `/aluno/{nome}`
* **Metodo:** GET
* **Descricao:** Retorna uma mensagem de boas-vindas personalizada para o nome fornecido na URL.
* **Exemplo de Resposta (para a URL /aluno/Maria):** "Ola, Maria! Seja bem-vindo(a)!"
* **URL de Teste:** http://localhost:8080/aluno/SEU-NOME