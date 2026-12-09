# RoQui_ec
E-Invoicing for Ecuador developed in Kotlin with Spring Boot 4
## Dependencies
- Java 25
- Gradle 9.9.3
- Spring Boot 4.2
- MariaDB
- PostgreSQL
## Libraries
- https://github.com/joguenco/RoQuiSigner
- https://github.com/joguenco/RoQuiPrinter
- https://github.com/joguenco/RoQuiClientSri
## Hot Reload
In one terminal run:
```
gradle compileKotlin --continuous --parallel --build-cache --configuration-cache
```
In second terminal run:
```
gradle bootRun
```
## Swagger UI
```
http://localhost:8080/docs
```
## Format source code
```
gradle ktfmtFormat
```
## Keycloak docker compose
```
docker-compose up
```
## Rebuild docker images
```
docker-compose up --build
```
## Run roqui-gui
Go to `roqui-gui` folder and run:
```
pnpm dev
```
## Users:
- manager: manager / m
- checker: checker / c
```
docker-compose down
```
## Email Server for Development
```
docker run --name mailhog -d -p 1025:1025 -p 8025:8025 mailhog/mailhog
```
