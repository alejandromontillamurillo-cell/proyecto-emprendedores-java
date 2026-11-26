# Inventario de tienda por consola

Tercer proyecto de la ruta Java. Permite gestionar un inventario sencillo durante la ejecución del programa.

## Funciones

- Añadir productos con nombre, precio y unidades iniciales.
- Mostrar todos los productos.
- Buscar productos por nombre o coincidencia parcial.
- Actualizar la cantidad total disponible de un producto.
- Calcular el valor total del inventario (precio por unidades).
- Validar importes y cantidades; acepta coma o punto decimal en el precio.

## Requisitos y ejecución

Necesitas JDK 11 o posterior. Desde esta carpeta:

```bash
javac -d out src/Main.java src/Producto.java
java -cp out Main
```

## Conceptos que practicarás

- Modelar datos con una clase `Producto`.
- Encapsulación: campos privados, getters y un setter para stock.
- Colecciones de objetos con `ArrayList<Producto>`.
- Recorridos, búsqueda y actualización de elementos.
- `BigDecimal` para precios y cálculos monetarios.
- Métodos auxiliares y control de entradas incorrectas.

## Limitación y retos

Los productos sólo se guardan en memoria y desaparecen al cerrar el programa. Como siguiente paso, intenta añadir una opción para eliminar un producto y guardar/cargar el inventario desde un archivo. También puedes impedir que se añadan dos productos con el mismo nombre.
