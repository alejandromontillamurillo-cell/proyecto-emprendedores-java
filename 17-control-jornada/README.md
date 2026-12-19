# 17 — Control de jornada

## Objetivo

Registrar la hora de entrada y salida de una persona cada día, consultar jornadas anteriores y calcular el total de horas trabajadas en la semana actual. Los registros se guardan en `data/jornadas.csv` y se recuperan al volver a ejecutar el programa.

Cada fecha admite una sola jornada. Las horas se introducen en formato `HH:mm` y deben corresponder al mismo día; una salida pendiente no se incluye en el total hasta completarla.

## Conceptos practicados

- Modelado inmutable y validación de una jornada.
- Fechas y horas con `LocalDate`, `LocalTime` y `Duration`.
- Persistencia en texto con `Files`, `Path` y UTF-8.
- Parseo, validación y recuperación de registros CSV.
- Colecciones ordenadas con `TreeMap`, intervalos inclusivos y Streams.
- Manejo de errores de entrada y pruebas aisladas con archivos temporales.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.
- Sin dependencias externas.

## Compilar y ejecutar

Desde la carpeta `17-control-jornada`:

```bash
mkdir -p out
javac --release 11 -d out src/*.java
java -cp out Main
```

Selecciona **Registrar entrada** y **Registrar salida** para completar una jornada. Al dejar la fecha vacía se usa hoy; al dejar la hora vacía se usa la hora local actual. El menú **Ver total de esta semana** suma las jornadas completas de lunes a hoy. El archivo CSV puede borrarse para reiniciar el ejemplo.

## Ejecutar las pruebas

Con el código ya compilado en `out`:

```bash
javac --release 11 -cp out -d out test/*.java
java -cp out GestorJornadasTest
```

## Reto opcional

Amplía el programa para registrar pausas de comida y descontarlas del total diario. Valida que cada pausa empiece y termine dentro de la jornada, y añade pruebas para límites y registros incompletos.
