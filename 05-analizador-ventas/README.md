# Analizador de ventas por consola

Quinto proyecto de la ruta Java. Permite registrar operaciones de venta y generar un resumen agrupado por producto.

## Funciones

- Registrar el nombre del producto, cantidad vendida y precio unitario.
- Listar las ventas introducidas.
- Agrupar ventas por producto sin distinguir mayúsculas y minúsculas.
- Calcular unidades y facturación de cada producto.
- Mostrar la facturación total y el producto con mayor facturación.
- Validar cantidades e importes; se acepta coma o punto decimal.

## Requisitos y ejecución

Necesitas JDK 11 o posterior. Desde esta carpeta:

```bash
javac -d out src/Main.java src/Venta.java
java -cp out Main
```

## Conceptos que practicarás

- Modelar una venta con una clase (`Venta`).
- Guardar objetos en `ArrayList<Venta>`.
- Agrupar datos con `Map` y `LinkedHashMap`.
- Usar `BigDecimal` para importes monetarios.
- Crear resúmenes acumulados por clave y buscar el producto con mayor facturación.
- Separar la lógica en métodos y validar entradas.

## Limitación y reto

Los registros se guardan en memoria y se pierden al salir. Como reto, añade una opción para exportar el informe a un archivo CSV y permitir filtrar por nombre de producto.
