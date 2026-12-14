# 12 — Importador de ventas desde CSV

## Objetivo

Importar ventas desde un archivo delimitado, continuar procesando aunque algunas filas estén mal formadas y generar un resumen de unidades e ingresos por producto. A diferencia del analizador de ventas anterior, este proyecto no captura operaciones una a una por consola: recibe un archivo externo y comunica los errores de cada fila.

## Conceptos practicados

- Lectura de archivos UTF-8 con `Path` y `Files`.
- Parseo de texto delimitado y conversión segura a `int` y `BigDecimal`.
- Validación de datos y manejo de errores por fila sin detener toda la importación.
- Separación entre modelo, lector de archivo, resultado de importación y consola.
- Agrupación con `Map`, `TreeMap` y `merge`; agrupación de nombres sin distinguir mayúsculas.
- Streams para calcular la facturación total.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.

## Compilar y ejecutar

Desde la carpeta `12-importador-ventas-csv`:

```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

Por defecto, el programa lee `datos/ventas.csv` relativo a la carpeta actual. También puedes indicar otra ruta como argumento:

```bash
java -cp out Main datos/ventas.csv
```

## Formato de entrada

La primera fila puede contener la cabecera `producto;cantidad;precio_unitario`. Cada fila de datos lleva esos tres campos en ese orden, separados por punto y coma. El precio admite coma o punto decimal. Para mantener simple el formato de este ejercicio, el nombre del producto no puede contener punto y coma.

El archivo de ejemplo incluye una fila deliberadamente inválida: el programa la señala y aun así procesa el resto de las ventas.

## Reto opcional

Añade una opción para exportar el resumen agrupado a otro archivo CSV y permite que el usuario elija el separador (coma o punto y coma), gestionando correctamente los nombres de producto que incluyan el separador elegido.
