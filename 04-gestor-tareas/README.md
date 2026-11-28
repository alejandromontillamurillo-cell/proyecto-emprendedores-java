# Gestor de tareas con persistencia

Cuarto proyecto de la ruta Java. Es una aplicación de consola para crear y administrar tareas, que conserva los datos en un archivo local para recuperarlos en la siguiente ejecución.

## Funciones

- Añadir tareas con identificador único.
- Ver tareas y su estado (pendiente o completada).
- Marcar una tarea como completada.
- Eliminar una tarea por ID.
- Guardar los cambios en `data/tareas.txt` después de cada operación.
- Leer los datos al arrancar e ignorar filas con formato inválido.

## Requisitos y ejecución

Necesitas JDK 11 o posterior. Desde esta carpeta, compila y ejecuta:

```bash
javac -d out src/Main.java src/Tarea.java src/AlmacenTareas.java
java -cp out Main
```

El archivo `data/tareas.txt` se crea dentro del directorio actual desde el que ejecutes `java`.

## Conceptos que practicarás

- Separar responsabilidades entre programa, modelo (`Tarea`) y almacenamiento (`AlmacenTareas`).
- Trabajar con `ArrayList` y objetos.
- Leer y escribir archivos UTF-8 con `Files` y `Path`.
- Usar `IOException` y `try/catch`.
- Convertir los datos de texto a tipos (`int` y `boolean`) y validar filas.

## Formato de almacenamiento

Cada línea del archivo sigue el formato `id|completada|descripción`. Por ejemplo:

```text
1|false|Preparar presupuesto
2|true|Llamar a un proveedor
```

## Limitación y reto

El archivo es texto plano; no sincroniza datos entre equipos ni protege información sensible. Reto: añade prioridad y fecha límite, conservando compatibilidad con tareas antiguas del archivo.
