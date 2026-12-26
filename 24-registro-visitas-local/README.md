# 24 — Registro de visitas al local

## Objetivo

Llevar un registro sencillo de las personas que entran en una oficina o negocio. La aplicación asigna un ID, registra el motivo, permite cerrar la visita indicando la salida, muestra quiénes siguen dentro y cuenta las entradas del día.

Los datos se mantienen en memoria y se pierden al cerrar el programa. Evita registrar información personal innecesaria; para un uso real, adapta el sistema a las normas de privacidad aplicables.

## Conceptos practicados

- Modelado de visitas con estados de entrada y salida.
- `LinkedHashMap` para conservar el historial en orden de registro.
- IDs consecutivos y validación de transiciones.
- Fechas con `LocalDateTime` y duraciones con `Duration`.
- Filtrado de visitas abiertas y conteo por fecha con Streams.
- Copias defensivas y pruebas ejecutables con Java estándar.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.
- No requiere librerías externas.

## Compilar y ejecutar

Desde la carpeta `24-registro-visitas-local`:

```bash
mkdir -p out
javac --release 11 -d out src/*.java
java -cp out Main
```

Registra entradas con el nombre y motivo, y guarda la salida usando el ID asignado. La opción de personas dentro solo muestra visitas que todavía no tienen salida registrada; el conteo de hoy incluye todas las entradas del día.

## Ejecutar las pruebas

Con el código compilado en `out`:

```bash
javac --release 11 -cp out -d out test/*.java
java -cp out ControlVisitasTest
```

## Reto opcional

Persiste las visitas cerradas en CSV con `Files`, y al iniciar muestra las visitas que quedaron abiertas. Añade pruebas para importar filas inválidas sin detener la carga completa.
