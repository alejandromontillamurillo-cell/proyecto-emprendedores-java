# 10 — Calculadora de presupuestos

## Objetivo

Preparar presupuestos para un negocio a partir de varias líneas de productos o servicios. La aplicación calcula subtotal, descuento, base imponible, IVA y total, redondeando los importes a dos decimales.

## Conceptos practicados

- Separación entre interfaz de consola, modelo y lógica de negocio.
- Clases inmutables y validación con `IllegalArgumentException`.
- Colecciones y Streams para sumar importes.
- `BigDecimal`, `RoundingMode` y redondeo monetario.
- Pruebas ejecutables con Java estándar, sin frameworks ni dependencias externas.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.

## Compilar y ejecutar

Desde la carpeta `10-calculadora-presupuestos`:

```bash
mkdir -p out
javac -d out src/*.java test/*.java
java -cp out Main
```

Para ejecutar las pruebas:

```bash
java -cp out CalculadoraPresupuestoTest
```

Las pruebas terminan con error si un resultado no coincide; si todo está correcto, muestran `Pruebas superadas: 4`.

## Uso

Introduce uno o más conceptos con su precio y cantidad. Después, escribe el porcentaje de descuento y el tipo de IVA entre 0 y 100. Los importes aceptan coma o punto decimal, por ejemplo `19,95`.

## Reto opcional

Añade una opción para guardar el presupuesto en un archivo CSV y otra para cargarlo. Amplía las pruebas para verificar el redondeo de fracciones de céntimo y un descuento del 100 %.
