# 18 — Gestor de recetas

## Objetivo

Crear un pequeño recetario para un negocio de comida. Cada receta incluye sus raciones originales y una lista de ingredientes con cantidad y unidad. El programa permite listar recetas, buscar por ingrediente y recalcular las cantidades para servir a más o menos personas.

Los datos se mantienen en memoria mientras la aplicación está abierta.

## Conceptos practicados

- Composición de clases (`Receta` contiene `Ingrediente`).
- Validación y listas inmutables para proteger los datos del modelo.
- `ArrayList`, `Optional`, Streams y búsqueda sin distinguir mayúsculas.
- Cálculos decimales con `BigDecimal` y redondeo controlado.
- Entrada de consola y conversión de cantidades con punto o coma decimal.
- Pruebas Java estándar, sin dependencias externas.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.
- No requiere librerías externas.

## Compilar y ejecutar

Desde la carpeta `18-gestor-recetas`:

```bash
mkdir -p out
javac --release 11 -d out src/*.java
java -cp out Main
```

Al crear una receta, indica un nombre, el número de raciones y sus ingredientes. Después puedes buscar por parte del nombre de un ingrediente o escalar la receta introduciendo su ID y las nuevas raciones. Las cantidades se redondean a tres decimales.

## Ejecutar las pruebas

Con el código ya compilado en `out`:

```bash
javac --release 11 -cp out -d out test/*.java
java -cp out GestorRecetasTest
```

## Reto opcional

Añade un precio de compra a cada ingrediente y calcula el costo total de la receta y el costo por ración. Conserva `BigDecimal` y escribe pruebas para cantidades fraccionarias y redondeo.
