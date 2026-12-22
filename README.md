# GameStore API

Register games, customers and purchases in a digital game store.

## Run locally

Use Java 21 and Maven 3.9. Run `mvn spring-boot:run` on port 8080.

POST /games with title and cents. POST /customers?name=Alex. POST /purchases with game and customer IDs. GET /store returns the register. Records are kept in memory for this local demo.

## Project structure

Domain records and the application service have no Spring dependencies. Wiring creates the service once for the web adapters. The service currently stores data in process.

## Verification

Run `mvn package` with Java 21.

<!-- fluxo -->
## Compra de jogos

Cadastre um jogo e um cliente. Use os identificadores devolvidos para criar a compra e consultar a loja.

### Regras de negócio

- O título do jogo deve conter texto e o preço em centavos não pode ser negativo. O cliente precisa ter nome.
- A compra exige que ambos os IDs existam. Quando um deles está ausente, a operação retorna 404.

### Fluxo HTTP verificado

| Etapa | Ação | Requisição | HTTP |
| ---: | --- | --- | ---: |
| 1 | Cadastrar jogo | `POST /games` | 200 |
| 2 | Cadastrar cliente | `POST /customers?name=Ana` | 200 |
| 3 | Registrar compra | `POST /purchases` | 200 |
| 4 | Consultar loja | `GET /store` | 200 |

### Swagger e exemplos

O [contrato OpenAPI](docs/fluxo/openapi.json) reúne as operações do exemplo e as respostas da execução local em `http://127.0.0.1:8080`.

<details>
<summary>Abrir o contrato no Swagger UI local</summary>

Na raiz do repositório, execute o comando abaixo e abra [o Swagger UI](http://127.0.0.1:8091). O contêiner serve a documentação. Inicie a aplicação separadamente para consultar as rotas. As chamadas pelo navegador dependem das permissões de origem da API.

```sh
docker run --rm -p 127.0.0.1:8091:8080 \
  -v "$PWD/docs/fluxo:/exemplos:ro" \
  -e SWAGGER_JSON=/exemplos/openapi.json swaggerapi/swagger-ui
```

</details>

**1. Swagger UI com as operações de compra de jogos**

![Swagger UI com as operações de compra de jogos](docs/fluxo/1.png)

**2. Cadastrar jogo no Swagger UI**

![Cadastrar jogo no Swagger UI](docs/fluxo/2.png)
<!-- /fluxo -->
