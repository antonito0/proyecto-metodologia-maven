# Gestor de torneos deportivos

Aplicación Java (Maven) para organizar torneos deportivos: equipos, jugadores, calendario de partidos, resultados y clasificación.

## Necesidad que resuelve

Los organizadores de un torneo amateur suelen llevar equipos, partidos y resultados en hojas sueltas. Esta aplicación centraliza esos datos y permite guardarlos y cargarlos en formato JSON.

## Tecnologías

- Java 17
- Maven (empaquetado como *fat jar* con `maven-shade-plugin`)
- Jackson (`jackson-databind`): conversión de objetos Java a JSON y viceversa
- JUnit 5 para las pruebas
- GitHub Actions para la integración continua

## Estructura

```
pom.xml
src/main/java/es/metodologia/torneos/
    Main.java                 punto de entrada
    modelo/                   Equipo, Jugador, Partido, Torneo
src/test/java/es/metodologia/torneos/modelo/
.github/workflows/ci.yml      workflow de GitHub Actions
```

## Requisitos

- JDK 17 o superior
- Maven 3.9 o superior

## Compilar, probar y empaquetar

```bash
mvn clean verify
```

Genera el JAR ejecutable (incluye Jackson) en `target/gestor-torneos.jar`.

## Ejecutar

```bash
java -jar target/gestor-torneos.jar
```

## Integración continua

El workflow `.github/workflows/ci.yml` se ejecuta en cada `push` y en cada Pull Request hacia `main`. Descarga el código, configura Java 17, resuelve dependencias, compila, ejecuta las pruebas, empaqueta, comprueba que existe `target/gestor-torneos.jar` y que contiene Jackson, ejecuta el JAR y lo sube como artefacto descargable. Si el proyecto no compila, el workflow falla.

## Autores

Proyecto realizado en pareja para Metodología de la Programación.
