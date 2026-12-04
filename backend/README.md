# Documentação da API — Desafio Day Pharma

## Tecnologias

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL

## URL base

```text
http://localhost:8080
```

## Endpoints

### 1. Produtos

#### Listar produtos

```http
GET /api/produtos
```

Retorna a lista de produtos cadastrados.

#### Pesquisar produtos

```http
GET /api/produtos/pesquisar?nome={nome}&codigo={codigo}
```

#### Produtos com estoque baixo

```http
GET /api/produtos/estoque-baixo
```

Retorna os produtos cuja quantidade total em estoque está abaixo do estoque mínimo configurado.

---

### 2. Lotes

#### Listar lotes

```http
GET /api/lotes
```

Retorna todos os lotes cadastrados, incluindo suas informações de produto, validade, localização e quantidade.

#### Filtrar lotes por localização

```http
GET /api/lotes/localizacao?localizacao={localizacao}
```

Retorna os lotes armazenados em uma localização específica.

#### Pesquisar lotes

```http
GET /api/lotes/pesquisar?lote={lote}
```

Permite pesquisar lotes pelo identificador do lote.


```http
GET /api/lotes/proximos-vencimento?dias={dias}
```

Retorna os lotes próximos do vencimento dentro do período informado.

---

### 3. Movimentações

#### Listar movimentações

```http
GET /api/movimentacoes
```

Retorna o histórico de movimentações de estoque.

#### Registrar movimentação

```http
POST /api/movimentacoes
```

Registra uma entrada ou saída de estoque.

```http
POST /api/movimentacoes?loteId=1&tipo=ENTRADA&quantidade=50&observacao=Reposicao
```

## Validações

A API possui validações para garantir a integridade das operações de estoque:

- Impede movimentações com quantidade inválida.
- Impede saídas superiores ao estoque disponível.
- Verifica a existência do lote antes de registrar uma movimentação.
- Atualiza o estoque conforme o tipo de movimentação.

## Executando a API

Crie banco de dados MySQL `day_pharma`

A API ficará disponível em:

```text
http://localhost:8080
```

---
