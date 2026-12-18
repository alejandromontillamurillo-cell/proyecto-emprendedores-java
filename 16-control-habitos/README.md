# 16 — Control de hábitos

## Objetivo

Crear hábitos personales y llevar un registro de los días en que se completan. El programa permite consultar cuándo se hizo cada hábito por última vez y resumir cuántos días se cumplió durante los últimos siete días, además de mostrar una racha consecutiva.

Los datos se guardan en memoria y se pierden al cerrar el programa.

## Conceptos practicados

- Modelado de clases y validación de datos.
- Colecciones ordenadas (`TreeSet`) para evitar fechas repetidas.
- `ArrayList`, `Optional`, Streams y `Comparator`.
- Fechas con `LocalDate` y rangos inclusivos de fechas.
- Cálculos de ventanas semanales y rachas consecutivas.
- Pruebas automatizadas con Java estándar, sin librerías externas.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.
- No requiere dependencias externas.

## Compilar y ejecutar

Desde la carpeta `16-control-habitos`:

```bash
mkdir -p out
javac --release 11 -d out src/*.java
java -cp out Main
```

Para marcar un hábito, introduce su ID y una fecha `AAAA-MM-DD`; deja la fecha vacía para usar hoy. El resumen cuenta el día de referencia y los seis días anteriores. La racha considera como último día el día de referencia si el hábito se marcó; si no, permite mostrar la continuidad hasta ayer.

## Ejecutar las pruebas

Con el código ya compilado en `out`:

```bash
javac --release 11 -cp out -d out test/*.java
java -cp out GestorHabitosTest
```

## Reto opcional

Persiste los hábitos y sus fechas en un archivo para conservarlos entre ejecuciones. Al cargarlo, comprueba que cada fecha se restaure una sola vez y que los identificadores no se repitan.
