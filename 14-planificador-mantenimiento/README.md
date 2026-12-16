# 14 — Planificador de mantenimiento

## Objetivo

Llevar un calendario preventivo de los equipos de un pequeño negocio. Para cada equipo se registra la fecha de su última revisión y cada cuántos días debe revisarse. El programa calcula la siguiente fecha, ordena la agenda y señala revisiones atrasadas o previstas para los próximos siete días.

## Conceptos practicados

- Modelado de clases y validación con `IllegalArgumentException`.
- Fechas con `LocalDate`, `plusDays` y `ChronoUnit`.
- Enumeraciones para clasificar revisiones atrasadas, próximas o al día.
- Ordenación con `Comparator` y `thenComparing`.
- Filtrado de colecciones y separación entre modelo, lógica y consola.
- Parseo de fechas y manejo de `DateTimeParseException`.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.

## Compilar y ejecutar

Desde la carpeta `14-planificador-mantenimiento`:

```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

Introduce la fecha de la última revisión en formato ISO `AAAA-MM-DD`, por ejemplo `2026-12-20`, y la periodicidad como un número entero de días.

## Uso

Registra varios equipos y consulta la agenda completa o solo las revisiones atrasadas y las que vencen dentro de los próximos siete días. Los datos se mantienen en memoria mientras la aplicación está abierta.

## Reto opcional

Guarda los equipos en un archivo para conservar la agenda entre ejecuciones. Añade pruebas para fechas límite: una revisión que vence hoy, otra que vence dentro de siete días y otra que venció ayer.
