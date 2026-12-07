# 💊 Day Pharma — Sistema de Gestão Farmacêutica

Sistema Full Stack desenvolvido como desafio técnico, com o objetivo de gerenciar produtos farmacêuticos, controlar lotes e acompanhar as movimentações de estoque.

A aplicação oferece uma estrutura para gerenciamento de estoque, permitindo consultar produtos, acompanhar quantidades disponíveis, controlar validades e registrar entradas e saídas de mercadorias.

## 🚀 Tecnologias utilizadas

### Frontend
- Next.js 16
- React 19
- TypeScript

### Backend
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven

### Banco de dados
- MySQL

### Infraestrutura
- Docker

## 📋 Funcionalidades

- **Gerenciamento de produtos:** cadastro e consulta de produtos farmacêuticos.
- **Controle de lotes:** gerenciamento de lotes, quantidades, localizações e datas de validade.
- **Movimentações de estoque:** registro e acompanhamento de entradas e saídas.
- **Relacionamento entre entidades:** associação entre produtos, lotes e movimentações.
- **Persistência de dados:** armazenamento das informações em banco de dados MySQL.

## 🏗️ Arquitetura do projeto

O projeto está dividido em três serviços principais:

| Serviço | Tecnologia | Porta |
|---|---|---|
| Frontend | Next.js | 3000 |
| Backend | Spring Boot | 8080 |
| Database | MySQL | 3306 (internamente) |

### Estrutura de diretórios

```text
day-pharma-desafio/
│
├── backend/
│   ├── src/
│   ├── Dockerfile
│   └── .dockerignore
│
├── frontend/
│   ├── src/
│   ├── public/
│   ├── Dockerfile
│   └── .dockerignore
│
├── docker-compose.yml
├── .env.example
├── .gitignore
└── README.md
```

## ⚙️ Como executar o projeto

### 1. Clone o repositório

```bash
git clone https://github.com/GabrielSaRamos/day-pharma-desafio.git
```

### 2. Entre na pasta do projeto

```bash
cd day-pharma-desafio
```

### 3. Configure as variáveis de ambiente

Crie um arquivo `.env` na raiz do projeto, seguindo o exemplo:

```env
MYSQL_ROOT_PASSWORD=root
```

### 4. Execute a aplicação

Na raiz do projeto, execute:

```bash
docker compose up --build
```

### 5. Acesse a aplicação

Após a inicialização dos serviços:

| Serviço | Endereço |
|---|---|
| Frontend | http://localhost:3000 |
| Backend | http://localhost:8080 |
| MySQL | localhost:3307 |

### Encerrar a aplicação

Para interromper os containers:

```bash
docker compose down
```

## 🗄️ Banco de dados

O projeto utiliza MySQL 8.4 como sistema de gerenciamento de banco de dados.

O Hibernate é responsável pelo mapeamento objeto-relacional (ORM), enquanto o Spring Data JPA facilita as operações de persistência.

As principais entidades do sistema são:

- **Produto:** representa os produtos farmacêuticos.
- **Lote:** representa os lotes associados aos produtos.
- **Movimentação:** registra as operações de entrada e saída de estoque.

O projeto também utiliza arquivos JSON para inicialização dos dados, permitindo carregar informações previamente definidas durante a inicialização do backend.

## 🐳 Docker

A aplicação utiliza Docker Compose para orquestrar os três serviços.


## 👨‍💻 Desenvolvedor

**Gabriel Ramos**

Desenvolvedor Full Stack com foco em desenvolvimento de aplicações utilizando Java, Spring Boot, React e Next.js.
