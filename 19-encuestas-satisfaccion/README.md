# 19 — Encuestas de satisfacción

## Objetivo

Recoger valoraciones de clientes de un pequeño negocio para conocer cómo perciben el servicio. El programa registra una nota de 1 a 5 con un comentario opcional, muestra el promedio y la distribución de puntuaciones, y permite revisar las opiniones bajas.

Las respuestas se conservan en memoria mientras la aplicación está abierta. No se guardan datos personales.

## Conceptos practicados

- Modelado y validación de respuestas.
- Colecciones, Streams y ordenación por fecha e identificador.
- Agrupación y conteo con `Map`.
- Cálculo decimal del promedio con `BigDecimal`.
- Filtros para detectar valoraciones que requieren seguimiento.
- Pruebas ejecutables con Java estándar, sin dependencias.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.
- No requiere librerías externas.

## Compilar y ejecutar

Desde la carpeta `19-encuestas-satisfaccion`:

```bash
mkdir -p out
javac --release 11 -d out src/*.java
java -cp out Main
```

Registra varias respuestas con una puntuación entera de 1 a 5. El resumen presenta el promedio con dos decimales y cuántas respuestas recibió cada puntuación. La opción de opiniones bajas muestra las valoraciones de 1 o 2 estrellas.

## Ejecutar las pruebas

Con el código compilado en `out`:

```bash
javac --release 11 -cp out -d out test/*.java
java -cp out EncuestaSatisfaccionTest
```

## Reto opcional

Añade una categoría de servicio a cada respuesta y calcula el promedio por categoría. Conserva las categorías sin respuestas con un conteo cero y prueba también el caso de una encuesta vacía.
