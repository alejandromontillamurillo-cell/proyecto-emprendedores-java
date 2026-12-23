# 21 — Cola de atención a clientes

## Objetivo

Organizar la espera de clientes de un pequeño negocio. El programa registra a cada persona con un motivo de visita, asigna un número de turno y permite llamar al siguiente respetando el orden de llegada.

Los turnos se conservan en memoria mientras la aplicación está abierta; al cerrarla, se reinicia la cola.

## Conceptos practicados

- Modelado de clases y validación de datos obligatorios.
- Interfaz `Queue` e implementación `ArrayDeque` para una cola FIFO.
- Generación de identificadores consecutivos.
- `Optional` para representar que no hay turnos pendientes.
- Copias defensivas y listas inmodificables.
- Pruebas ejecutables con Java estándar, sin librerías externas.

## Requisitos

- JDK 11 o posterior.
- Terminal o consola.
- No requiere dependencias externas.

## Compilar y ejecutar

Desde la carpeta `21-cola-atencion-clientes`:

```bash
mkdir -p out
javac --release 11 -d out src/*.java
java -cp out Main
```

Elige «Registrar cliente» para añadir una persona y su motivo. «Llamar al siguiente turno» atiende al cliente que lleva más tiempo esperando; «Ver cola de espera» muestra los turnos en orden de llegada.

## Ejecutar las pruebas

Con el código compilado en `out`:

```bash
javac --release 11 -cp out -d out test/*.java
java -cp out ColaAtencionTest
```

## Reto opcional

Añade una opción para cancelar un turno por su número sin alterar el orden de los demás. Evita duplicar identificadores y agrega pruebas para cancelar el primero, uno intermedio y uno inexistente.
