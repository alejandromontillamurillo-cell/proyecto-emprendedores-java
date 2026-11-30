# Agenda de citas por consola

Sexto proyecto de la ruta Java. Permite reservar, consultar y cancelar citas para un pequeño negocio.

## Funciones

- Reservar una cita indicando cliente, servicio y fecha/hora.
- Ver las citas ordenadas cronológicamente.
- Cancelar una cita mediante su ID.
- Rechazar citas pasadas y horarios que se solapen; cada cita dura 60 minutos.
- Validar fechas con el formato `dd/MM/yyyy HH:mm`.

## Requisitos y ejecución

Necesitas JDK 11 o posterior. Desde esta carpeta:

```bash
javac -d out src/Main.java src/Cita.java
java -cp out Main
```

## Conceptos que practicarás

- Modelar citas con una clase propia.
- Usar `LocalDateTime` y `DateTimeFormatter` para manejar fechas.
- Parsear entradas y capturar `DateTimeParseException`.
- Ordenar una copia de una lista con `Comparator`.
- Aplicar reglas de negocio para detectar solapamientos de intervalos.
- Mantener separados los datos guardados y la vista ordenada.

## Limitación y reto

Las citas están en memoria y se pierden al cerrar el programa. Como reto, guarda y carga las citas desde un archivo. Después, permite configurar la duración de cada servicio en vez de usar 60 minutos para todos.
