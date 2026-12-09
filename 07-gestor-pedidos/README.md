# Gestor de pedidos por consola

Séptimo proyecto de la ruta Java. Permite registrar pedidos de clientes y seguir su progreso desde que se reciben hasta su entrega.

## Funciones

- Crear pedidos con cliente, descripción e importe.
- Listar pedidos y consultar su estado.
- Cambiar el estado siguiendo el flujo permitido.
- Ver un resumen de pedidos activos, entregados y cancelados.
- Evitar transiciones inválidas (por ejemplo, no se puede entregar un pedido pendiente).

## Requisitos y ejecución

Necesitas JDK 11 o posterior. Desde esta carpeta:

```bash
javac -d out src/Main.java src/Pedido.java src/EstadoPedido.java
java -cp out Main
```

## Flujo de estados

- `PENDIENTE` → `PREPARANDO` o `CANCELADO`
- `PREPARANDO` → `ENVIADO` o `CANCELADO`
- `ENVIADO` → `ENTREGADO`
- `ENTREGADO` y `CANCELADO` son estados finales.

## Conceptos que practicarás

- `enum` para representar un conjunto fijo de estados.
- Encapsulación y métodos de dominio en `Pedido`.
- Reglas de transición y excepciones de estado inválido.
- Colecciones de objetos con `ArrayList`.
- Cálculos monetarios con `BigDecimal` y validación de entradas.

## Limitación y reto

Los pedidos sólo se guardan en memoria. Como reto, añade persistencia en archivo y una búsqueda de pedidos por nombre del cliente sin distinguir mayúsculas.
