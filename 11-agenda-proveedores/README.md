# 11 — Agenda de proveedores

## Objetivo

Administrar los datos de contacto básicos de proveedores de un negocio. La aplicación permite añadir, listar, buscar y eliminar proveedores, y conserva los cambios en un archivo local para que sigan disponibles al volver a ejecutar el programa.

## Conceptos practicados

- Modelado de datos con clases, campos `final` y validación en el constructor.
- Colecciones `List` y `ArrayList` y búsqueda con Streams.
- Persistencia sencilla con `Path`, `Files` y codificación UTF-8.
- Lectura y escritura de archivos y manejo de `IOException`.
- Separación entre la interfaz, el modelo y la clase repositorio.
- Validación básica de correo y prevención de proveedores duplicados.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.

## Compilar y ejecutar

Desde la carpeta `11-agenda-proveedores`:

```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

El archivo `datos/proveedores.txt` se crea automáticamente en la carpeta desde la que se ejecuta el programa. Cada línea contiene nombre, categoría y correo separados por punto y coma. Para mantener el formato sencillo, esos campos no pueden contener punto y coma ni saltos de línea.

## Uso

Añade algunos proveedores, cierra el programa y vuelve a abrirlo: los datos deben seguir ahí. Puedes buscar por texto en nombre, categoría o correo, y eliminar un registro usando su correo exacto.

## Reto opcional

Añade una opción para editar la categoría de un proveedor sin duplicar la lógica de lectura y escritura del archivo. Después, prueba qué ocurre si el archivo contiene una línea mal formada y mejora el mensaje de error para indicar cómo corregirla.
