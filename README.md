# Ratatouille – Backend

Backend REST per l'applicazione Android Ratatouille, sviluppato con Java e Spring Boot. Gestisce le funzionalità dell'app e la persistenza dei dati MySQL.

## Tecnologie

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA / Hibernate
- MySQL
- Gradle
- Docker Compose

## Struttura

- `controller/`: endpoint REST
- `model/`: entità, DAO e repository
- `src/main/resources/application.properties`: configurazione Spring

## Configurazione

Copia `.env.example` in `.env` e imposta una password locale:

```bash
cp .env.example .env
```

Non pubblicare mai il file `.env`. Docker Compose legge le variabili `MYSQL_USER` e `MYSQL_PASSWORD`; la stessa password viene usata per il database MySQL e per la connessione del backend.

## Avvio

Con Docker e Docker Compose installati:

```bash
docker compose up --build
```

Il backend espone la porta `8070` sull'host; MySQL è raggiungibile sulla porta `3308`.

Per avviare il backend senza Docker, configura le variabili d'ambiente `MYSQL_HOST`, `MYSQL_PORT`, `MYSQL_DB_NAME`, `MYSQL_USER` e `MYSQL_PASSWORD`, quindi esegui:

```bash
./gradlew bootRun
```

## Client Android

Il client Android è disponibile nel repository [Ratatouille23-Client](https://github.com/Elideb99/Ratatouille23-Client).

> Progetto universitario dimostrativo. Per un deployment reale occorrono credenziali dedicate, configurazione sicura del database e HTTPS.
