# 13 — Generador de catálogo HTML

## Objetivo

Crear un catálogo de productos para un pequeño negocio. La aplicación solicita por consola nombre, categoría, descripción y precio de cada producto, y genera una página `catalogo.html` que se puede abrir en un navegador.

## Conceptos practicados

- Modelado de datos con una clase y validación de entradas.
- Colecciones `List` y `ArrayList`.
- Construcción de texto largo con `StringBuilder`.
- Generación de HTML y escape de caracteres especiales (`&`, `<`, `>`, comillas) para mostrar texto de forma segura.
- Escritura de archivos en UTF-8 con `Files.writeString` y `Path`.
- Manejo de importes con `BigDecimal` y errores de entrada.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.
- Navegador web para abrir el archivo generado.

## Compilar y ejecutar

Desde la carpeta `13-generador-catalogo-html`:

```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

Al terminar, abre `catalogo.html` en tu navegador. Si ejecutas el programa desde otra carpeta, el archivo se generará allí.

## Uso

Añade al menos un producto. El precio acepta punto o coma decimal, por ejemplo `19.95` o `19,95`. El catálogo incluye estilos básicos y escapa caracteres HTML en los campos de texto.

## Reto opcional

Añade un campo de URL de imagen a cada producto y muéstralo en la tarjeta. Valida que la URL use `https://` y escapa adecuadamente cualquier valor que se inserte en un atributo HTML.
