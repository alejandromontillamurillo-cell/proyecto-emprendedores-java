# Gestor de gastos por consola

Primer proyecto Java para practicar fundamentos de programación mediante una aplicación de consola.

## Funciones

- Añadir un gasto con descripción, categoría e importe.
- Mostrar los gastos guardados en la sesión, con su fecha.
- Calcular el total gastado.
- Eliminar un gasto por su número en la lista.
- Validar descripciones, categorías, importes y opciones del menú.

## Requisitos

- JDK 11 o posterior.
- No necesita librerías externas.

## Ejecutar

Desde esta carpeta, compila y ejecuta:

```bash
javac -d out src/Main.java
java -cp out Main
```

En Windows también puedes ejecutar esos dos comandos desde PowerShell o CMD si `javac` y `java` están disponibles en el PATH.

## Lo que practicarás

- Clases y objetos: cada gasto es un objeto `Gasto`.
- Métodos para separar las tareas del programa.
- `ArrayList` para almacenar gastos durante la ejecución.
- Bucles y `switch` para el menú.
- Excepciones para gestionar entradas no numéricas.
- `BigDecimal` para representar importes monetarios sin los errores de precisión típicos de `double`.
- `LocalDate` para guardar la fecha del gasto.

## Limitación actual

Los gastos se guardan sólo en memoria: al cerrar el programa se pierden. Una mejora posterior será guardarlos en un archivo para conservarlos entre ejecuciones.
