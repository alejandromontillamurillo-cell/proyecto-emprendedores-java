# Agenda de contactos por consola

Segundo proyecto de la ruta Java. Permite guardar y gestionar contactos mientras el programa está abierto.

## Funciones

- Añadir un contacto con nombre, teléfono y correo.
- Listar los contactos numerados.
- Buscar coincidencias por nombre (no distingue mayúsculas de minúsculas).
- Eliminar un contacto por su número en la lista.
- Validar campos vacíos y entradas numéricas incorrectas.

## Requisitos y ejecución

Necesitas JDK 11 o posterior. Desde esta carpeta:

```bash
javac -d out src/Main.java src/Contacto.java
java -cp out Main
```

## Conceptos que practicarás

- Crear una clase de modelo (`Contacto`) con campos privados y getters.
- Instanciar objetos con `new` y un constructor.
- Guardar objetos en `ArrayList<Contacto>`.
- Recorrer listas con un bucle `for-each` y con índices.
- Buscar texto sin distinguir mayúsculas/minúsculas.
- Separar responsabilidades en métodos y clases.
- Gestionar errores al convertir texto a número con `try/catch`.

## Limitación y reto

La agenda se guarda sólo en memoria y se borra al cerrar. Como reto, añade persistencia en un archivo y evita guardar dos contactos con el mismo correo.
