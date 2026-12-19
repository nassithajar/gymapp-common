# 💪 GymApp — Common Module

Shared Java library for **GymApp**, a multiplatform training platform (Android, desktop and web) built as a DAM team project at CIFP Elorrieta-Errekamari.

This module holds the common domain model used across the GymApp clients, so every platform speaks the same language.

## 🧩 What's inside

Domain models in `org.elorrieta.gymcommon.modelo`:

- `Usuario`, `Login`, `Registro`, `SesionActual` — users and authentication
- `Workout`, `Workouts`, `Ejercicio`, `Serie` — workout routines, exercises and sets
- `HistorialDTO` — training history transfer object
- `Respuesta` — standard API response wrapper

## 🛠️ Tech stack

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

- Java · Maven (packaged as a JAR, version 4.0.1)
- Logback for logging · JUnit tests

## ▶️ Build

```bash
mvn clean install
```

## 🔗 Related

- Shared workout data: [gymweb-json](https://github.com/nassithajar/gymweb-json)
- Author: [Hajar Nassit](https://github.com/nassithajar) — DAM student, Bilbao
