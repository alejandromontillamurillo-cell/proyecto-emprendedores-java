# 23 — Gestor de préstamo de equipos

## Objetivo

Controlar el préstamo de equipos de un pequeño negocio, como proyectores, herramientas o cámaras. El programa registra el inventario, asigna un ID a cada préstamo, evita prestar un equipo que ya está en uso y permite registrar devoluciones y consultar préstamos vencidos.

La información se conserva en memoria y se pierde al cerrar la aplicación.

## Conceptos practicados

- Modelado de inventario, responsables y préstamos.
- `HashMap` para indexar equipos y préstamos.
- Validación de códigos únicos y reglas de negocio.
- Transiciones de estado al devolver un equipo.
- Fechas con `LocalDate`, filtros y ordenación con Streams.
- Pruebas ejecutables con Java estándar, sin dependencias externas.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.
- No requiere librerías externas.

## Compilar y ejecutar

Desde la carpeta `23-gestor-prestamo-equipos`:

```bash
mkdir -p out
javac --release 11 -d out src/*.java
java -cp out Main
```

Primero registra los equipos del inventario. Después podrás prestar un equipo indicando responsable, fecha de inicio y fecha límite (`AAAA-MM-DD`), y registrar la devolución con su ID. Un préstamo se considera vencido el día posterior a su fecha límite; los equipos devueltos dejan de contarse como vencidos.

## Ejecutar las pruebas

Con el código compilado en `out`:

```bash
javac --release 11 -cp out -d out test/*.java
java -cp out GestorPrestamosTest
```

## Reto opcional

Persiste el inventario y el historial de préstamos en CSV. Al reiniciar, recupera los equipos actualmente prestados y valida que no haya préstamos activos simultáneos para el mismo código.
