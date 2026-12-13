# GameStore API

Register games, customers and purchases in a digital game store.

## Run locally

Use Java 21 and Maven 3.9. Run `mvn spring-boot:run` on port 8080.

POST /games with title and cents. POST /customers?name=Alex. POST /purchases with game and customer IDs. GET /store returns the register. Records are kept in memory for this local demo.

## Project structure

Domain records and the application service have no Spring dependencies. Wiring creates the service once for the web adapters. The service currently stores data in process.

## Verification

Run `mvn package` with Java 21.
