# 22 — Control de garantías de productos

## Objetivo

Ayudar a un pequeño negocio a registrar productos vendidos y consultar cuándo termina la garantía de cada uno. Permite buscar por número de serie y encontrar las coberturas que vencen dentro de los próximos 30 días.

La información se mantiene en memoria y se pierde al cerrar el programa. El cálculo de la fecha de fin es orientativo; las condiciones legales de una garantía pueden depender del producto y la normativa aplicable.

## Conceptos practicados

- Modelado y validación de productos con garantía.
- `HashMap` para búsquedas por clave y detección de números de serie duplicados.
- Normalización de texto para búsquedas sin distinguir mayúsculas.
- Fechas con `LocalDate`, `plusMonths` y cálculo de intervalos.
- Filtrado y ordenación de colecciones con Streams.
- `Optional` y pruebas ejecutables con Java estándar.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.
- No requiere librerías externas.

## Compilar y ejecutar

Desde la carpeta `22-control-garantias-productos`:

```bash
mkdir -p out
javac --release 11 -d out src/*.java
java -cp out Main
```

Registra el número de serie, nombre del producto, fecha de compra (`AAAA-MM-DD`) y duración de garantía en meses. El día calculado como fecha final cuenta como vigente. La lista se ordena por fecha de vencimiento y la búsqueda por serie ignora espacios exteriores y mayúsculas.

## Ejecutar las pruebas

Con el código compilado en `out`:

```bash
javac --release 11 -cp out -d out test/*.java
java -cp out GestorGarantiasTest
```

## Reto opcional

Guarda y recupera los productos desde un CSV usando `Files`. Al cargarlo, informa qué filas tienen datos inválidos o números de serie duplicados, sin detener la importación de las filas restantes.
