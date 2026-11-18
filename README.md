# Gestor de gastos por consola (Java)

Aplicación de consola para registrar y consultar gastos durante la ejecución. Proyecto formativo que practica modelado sencillo, validación de entradas y operaciones con importes.

## Funcionalidades

- Añadir gastos con descripción, categoría e importe.
- Mostrar gastos con su fecha.
- Calcular el total.
- Eliminar un gasto por posición.
- Validar entradas y controlar importes no válidos.

## Tecnologías y conceptos

Java, `ArrayList`, clases y métodos, `BigDecimal` para importes monetarios y `LocalDate` para fechas. No requiere bibliotecas externas.

## Requisitos y ejecución

JDK 11 o posterior. Desde `01-gestor-gastos/`:

```bash
javac -d out src/Main.java
java -cp out Main
```

## Limitación conocida

Los datos se guardan en memoria mientras el programa está abierto; al salir se pierden. La persistencia en archivo queda como posible mejora.

> Este repositorio se mantiene privado; su documentación no cambia la visibilidad ni comparte el código públicamente.
