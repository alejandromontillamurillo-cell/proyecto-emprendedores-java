# 15 — Gestor de incidencias

## Objetivo

Registrar avisos de errores o solicitudes de soporte de un pequeño negocio, priorizarlos y seguir su atención hasta resolverlos. Desde la consola se pueden crear incidencias, consultar todas ordenadas por prioridad, ver las pendientes y avanzar su estado.

Los datos se guardan en memoria: desaparecen al cerrar el programa.

## Conceptos practicados

- Modelado con clases y enumeraciones para prioridad y estado.
- Validación de texto e identificadores.
- Colecciones (`ArrayList`, `List`) y consultas con Streams.
- Búsqueda con `Optional` y ordenación con `Comparator`.
- Reglas de transición: `ABIERTA → EN_PROGRESO → RESUELTA`.
- Entrada de consola, manejo de errores y pruebas Java sin dependencias.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola; no se necesitan librerías externas.

## Compilar y ejecutar

Desde la carpeta `15-gestor-incidencias`:

```bash
mkdir -p out
javac --release 11 -d out src/*.java
java -cp out Main
```

Elige una opción del menú. Al registrar una incidencia, introduce prioridad `BAJA`, `MEDIA` o `ALTA`. Una incidencia solo puede pasar de `ABIERTA` a `EN_PROGRESO` y después a `RESUELTA`.

## Ejecutar las pruebas

Con el código fuente ya compilado en `out`:

```bash
javac --release 11 -cp out -d out test/*.java
java -cp out GestorIncidenciasTest
```

## Reto opcional

Añade persistencia en un archivo CSV para conservar las incidencias al cerrar el programa. Considera cómo guardar y recuperar comas o saltos de línea en las descripciones y cómo conservar la secuencia del siguiente identificador.
