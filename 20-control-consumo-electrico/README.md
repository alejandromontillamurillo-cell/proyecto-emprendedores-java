# 20 — Control de consumo eléctrico

## Objetivo

Registrar las lecturas acumuladas de un contador eléctrico y calcular cuánta energía se consumió entre dos fechas con lectura. Es una herramienta educativa para que un pequeño negocio pueda comparar periodos usando los datos de su contador.

Los datos se mantienen en memoria y se pierden al cerrar el programa. La aplicación no accede al contador ni sustituye la factura de la compañía eléctrica.

## Conceptos practicados

- Modelado de lecturas y validación con `BigDecimal`.
- Colecciones ordenadas con `TreeMap` y búsqueda por fecha.
- Comprobación de consistencia al insertar datos fuera de orden.
- Cálculo de diferencias sin usar `double`.
- Listas, Streams y ordenación cronológica inversa.
- Pruebas ejecutables con Java estándar, sin dependencias externas.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.
- No requiere librerías externas.

## Compilar y ejecutar

Desde la carpeta `20-control-consumo-electrico`:

```bash
mkdir -p out
javac --release 11 -d out src/*.java
java -cp out Main
```

Introduce lecturas acumuladas en kWh con fecha `AAAA-MM-DD`. Cada fecha puede registrarse una sola vez y el contador no puede retroceder respecto a las fechas anteriores o posteriores. Para calcular un consumo, ambas fechas deben tener una lectura registrada. Puedes usar punto o coma decimal.

## Ejecutar las pruebas

Con el código compilado en `out`:

```bash
javac --release 11 -cp out -d out test/*.java
java -cp out ControlConsumoTest
```

## Reto opcional

Guarda las lecturas en CSV y recupéralas al iniciar. Al cargar el archivo, valida fechas duplicadas y verifica que el contador siga una secuencia no decreciente aunque las filas no estén ordenadas.
