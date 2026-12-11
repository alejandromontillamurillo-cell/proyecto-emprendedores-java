# 09 — Control financiero por categorías

## Objetivo

Crear una aplicación de consola para registrar ingresos y gastos de un pequeño negocio y generar un resumen que muestre ingresos, gastos, balance y gastos agrupados por categoría.

## Conceptos practicados

- Clases, objetos y encapsulación.
- Enumeraciones (`enum`) para representar ingresos y gastos.
- `ArrayList` y la interfaz `List`.
- Streams: `filter`, `map`, `reduce` y `collect`.
- Agrupación con `Collectors.groupingBy` y acumulación con `Collectors.reducing`.
- `BigDecimal` para manejar importes monetarios.
- Validación de entradas y manejo de `NumberFormatException`.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.

## Compilar y ejecutar

Desde la carpeta `09-control-financiero`, ejecuta:

```bash
javac -d out src/*.java
java -cp out Main
```

En Windows, estos comandos también funcionan desde PowerShell o CMD si `javac` y `java` están en el `PATH`.

## Uso

Elige una opción para registrar un ingreso o gasto, ver los movimientos o consultar el informe. Los importes pueden escribirse con punto o coma decimal, por ejemplo `125.50` o `125,50`. Los datos se conservan en memoria mientras el programa está abierto.

## Retos

1. Añade la opción de borrar un movimiento por su número y vuelve a calcular el informe.
2. Muestra los gastos por categoría ordenados de mayor a menor importe.
3. Añade un filtro de informe por mes; puedes incorporar una fecha a `Movimiento` y practicar `LocalDate`.
4. Guarda y carga los movimientos desde un archivo CSV para conservarlos al cerrar el programa.
