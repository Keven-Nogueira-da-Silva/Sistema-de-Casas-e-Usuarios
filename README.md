# Sistema de Casas e Usuários

> Projeto: Sistema de gerenciamento de casas e usuários

---

## Descrição

Aplicação backend desenvolvida em **Java + Spring Boot** para gerenciar casas, usuários e permissões. Fornece API REST com operações CRUD, relacionamentos (Casa ↔ Usuário), autenticação/autorização mínima e filtros por campos relevantes. Ideal para portfólios e como base para um sistema maior de gerenciamento imobiliário.

---

## Tabela de Conteúdos

* [Funcionalidades](#funcionalidades)
* [Tecnologias](#tecnologias)
* [Modelagem / Entidades](#modelagem--entidades)
* [Pré-requisitos](#pré-requisitos)
* [Instalação e Execução](#instalação-e-execução)
* [Variáveis de Ambiente](#variáveis-de-ambiente)
* [Endpoints Principais (exemplos)](#endpoints-principais-exemplos)
* [Scripts úteis / Git](#scripts-úteis--git)
* [Contribuição](#contribuição)
* [Licença](#licença)
* [Contato](#contato)

---

## Funcionalidades

* CRUD completo para **Casas** e **Usuários**
* Relação ManyToOne: cada casa pode ter um ou mais usuários associados (ou vice-versa dependendo do modelo)
* Validações básicas (ex.: e-mail único)
* Filtragem por campos (ex.: nome da casa, cidade, e-mail do usuário)
* Paginação e ordenação em endpoints listagem
* Exemplo de autenticação (token básico / JWT) — opcional
* Base para testes unitários e de integração

---

## Tecnologias

* Java 17+ (recomendado)
* Spring Boot
* Spring Data JPA
* Spring Web (REST)
* (Opcional) Spring Security + JWT
* Banco: H2 (desenvolvimento), MySQL/PostgreSQL (produção)
* Maven ou Gradle

---

## Modelagem / Entidades (resumo)

### Casa

* id: Long
* nome: String
* endereco: String
* cidade: String
* proprietarioId: Long (ou relacionamento com Usuário)
* createdAt / updatedAt

### Usuario

* id: Long
* nome: String
* email: String (único)
* senha: String (armazenar apenas hashed)
* role: ROLE_USER | ROLE_ADMIN
* casas: List<Casa> (dependendo do relacionamento)

> Observação: ajuste a modelagem conforme a regra de negócio (por exemplo, se uma casa tem 1 proprietário, use `@ManyToOne` em `Casa` apontando para `Usuario`).

---

## Pré-requisitos

* JDK 17+
* Maven ou Gradle
* Git
* (Opcional) Docker / Docker Compose

---

## Instalação e Execução

1. Clone o repositório:

```bash
git clone https://github.com/SEU_USUARIO/NOME_DO_REPO.git
cd NOME_DO_REPO
```

2. Ajuste as variáveis de ambiente (veja abaixo) ou `application.yml` / `application.properties`.

3. Executar com Maven:

```bash
mvn clean spring-boot:run
```

Ou buildar e executar o JAR:

```bash
mvn clean package
java -jar target/nome-do-artifact.jar
```

4. Acesse a API em `http://localhost:8080` (por padrão)

---

## Variáveis de Ambiente (exemplos)

* `SPRING_DATASOURCE_URL=jdbc:h2:mem:testdb` (ou `jdbc:mysql://localhost:3306/dbname`)
* `SPRING_DATASOURCE_USERNAME=sa`
* `SPRING_DATASOURCE_PASSWORD=`
* `SPRING_PROFILES_ACTIVE=dev`
* `JWT_SECRET=seu-segredo-jwt` (se usar JWT)

---

## Endpoints Principais (exemplos)

> Base: `http://localhost:8080/api`

### Casas

* `GET /casas` — listar casas (suporta filtros, paginação)
* `GET /casas/{id}` — obter casa por id
* `POST /casas` — criar casa
* `PUT /casas/{id}` — atualizar casa
* `DELETE /casas/{id}` — deletar casa

**Exemplo cURL — criar casa**

```bash
curl -X POST http://localhost:8080/api/casas \
  -H "Content-Type: application/json" \
  -d '{"nome":"Casa A","endereco":"Rua A, 123","cidade":"Duque de Caxias"}'
```

### Usuários

* `GET /usuarios`
* `GET /usuarios/{id}`
* `POST /usuarios` — criar usuário
* `PUT /usuarios/{id}`
* `DELETE /usuarios/{id}`

**Exemplo cURL — criar usuário**

```bash
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{"nome":"Keven","email":"keven@example.com","senha":"senha123"}'
```

> Se usar autenticação, adicione cabeçalho `Authorization: Bearer <token>` nos endpoints protegidos.

---

## Scripts úteis / Git

* Inicializar repositório do zero (cuidado: apaga histórico local):

```bash
rm -rf .git
git init
git add .
git commit -m "Primeiro commit"
git branch -M main
git remote add origin https://github.com/SEU_USUARIO/NOME_DO_REPO.git
git push -f origin main
```

* Forçar o repositório local a ficar igual ao remoto (descarta alterações locais):

```bash
git fetch --all
git reset --hard origin/main
git clean -fd
```

---

## Testes

* Escreva testes unitários com JUnit e Mockito.
* Para rodar testes com Maven:

```bash
mvn test
```

---

## Contribuição

1. Fork no repositório
2. Crie uma branch: `git checkout -b feature/nome-da-feature`
3. Faça commits claros e atômicos
4. Abra um Pull Request descrevendo as mudanças

---






