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
    modelo/                   Equipo, Jugador, Partido, Torneo, FilaClasificacion
    persistencia/             TorneoJson (guardar y cargar el torneo en JSON)
src/test/java/es/metodologia/torneos/    pruebas unitarias (JUnit 5)
.github/workflows/ci.yml      workflow de GitHub Actions
```

## Reglas del torneo

- **Calendario:** todos contra todos, una vuelta. Con N equipos hay N·(N-1)/2 partidos, todos sin resultado al principio.
- **Resultados:** se registran sobre un partido que ya existe. No se admiten goles negativos, un equipo contra sí mismo, un partido inexistente ni uno ya jugado.
- **Clasificación:** 3 puntos por victoria, 1 por empate y 0 por derrota. Solo cuentan los partidos jugados. Desempate: diferencia de goles, goles a favor y nombre.
- **Persistencia:** el torneo se guarda y se carga en `torneo.json` con Jackson.

## Requisitos

- JDK 17 o superior
- Maven 3.9 o superior

## Compilar, probar y empaquetar

```bash
mvn clean verify
```

Genera el JAR ejecutable (incluye Jackson) en `target/gestor-torneos.jar`.

## Ejecutar
Al ejecutarlo, el programa hace una demostración automática: crea un torneo de 4 equipos, genera el calendario, registra varios resultados, muestra un error controlado, imprime la clasificación y guarda el torneo en `torneo.json`, que vuelve a cargar para comprobarlo.

```bash
java -jar target/gestor-torneos.jar
```

## Dependencia externa: Jackson

Se usa `jackson-databind` para convertir el torneo a JSON y recuperarlo (clase `TorneoJson`). Así el estado del torneo se puede guardar en un archivo y cargarlo después.

## Descargar el JAR desde GitHub

En la pestaña **Actions**, abre la última ejecución del workflow CI y descarga el artefacto `gestor-torneos-jar` (viene en un `.zip`). Dentro está `gestor-torneos.jar`, que se ejecuta con `java -jar gestor-torneos.jar`.

## Integración continua

El workflow `.github/workflows/ci.yml` se ejecuta en cada `push` y en cada Pull Request hacia `main`. Descarga el código, configura Java 17, resuelve dependencias, compila, ejecuta las pruebas, empaqueta, comprueba que existe `target/gestor-torneos.jar` y que contiene Jackson, ejecuta el JAR y lo sube como artefacto descargable. Si el proyecto no compila, el workflow falla.

## Autores

Proyecto realizado por Unai Ibarguren (@antonito0) e Iker Carrillo (@cj2339) para Metodología de la Programación.
