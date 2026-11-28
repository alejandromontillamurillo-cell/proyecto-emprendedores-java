import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Gestor de tareas de consola que conserva los datos en un archivo local. */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final AlmacenTareas ALMACEN = new AlmacenTareas();
    private static final List<Tarea> TAREAS = new ArrayList<>();
    private static int siguienteId = 1;

    public static void main(String[] args) {
        cargarTareas();
        boolean continuar = true;
        System.out.println("=== GESTOR DE TAREAS ===");

        while (continuar) {
            mostrarMenu();
            String opcion = SCANNER.nextLine().trim();
            switch (opcion) {
                case "1":
                    agregarTarea();
                    break;
                case "2":
                    listarTareas();
                    break;
                case "3":
                    completarTarea();
                    break;
                case "4":
                    eliminarTarea();
                    break;
                case "0":
                    continuar = false;
                    System.out.println("¡Hasta pronto! Tus tareas quedan guardadas.");
                    break;
                default:
                    System.out.println("Opción no válida. Elige una opción del menú.");
            }
        }
        SCANNER.close();
    }

    private static void cargarTareas() {
        try {
            TAREAS.addAll(ALMACEN.cargar());
            for (Tarea tarea : TAREAS) {
                if (tarea.getId() >= siguienteId) {
                    siguienteId = tarea.getId() + 1;
                }
            }
            System.out.println("Tareas cargadas: " + TAREAS.size());
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo de tareas: " + e.getMessage());
            System.out.println("Se iniciará una lista vacía.");
        }
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("1. Añadir tarea");
        System.out.println("2. Ver tareas");
        System.out.println("3. Marcar tarea como completada");
        System.out.println("4. Eliminar tarea");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void agregarTarea() {
        System.out.print("Describe la tarea: ");
        String descripcion = SCANNER.nextLine().trim();
        if (descripcion.isEmpty()) {
            System.out.println("La descripción no puede estar vacía.");
            return;
        }

        Tarea tarea = new Tarea(siguienteId, descripcion, false);
        TAREAS.add(tarea);
        siguienteId++;
        guardarTareas("Tarea añadida.");
    }

    private static void listarTareas() {
        if (TAREAS.isEmpty()) {
            System.out.println("No hay tareas guardadas.");
            return;
        }

        System.out.println("\n--- Mis tareas ---");
        for (Tarea tarea : TAREAS) {
            System.out.println(tarea);
        }
    }

    private static void completarTarea() {
        Tarea tarea = buscarPorIdSolicitado();
        if (tarea == null) {
            return;
        }
        if (tarea.isCompletada()) {
            System.out.println("Esa tarea ya estaba completada.");
            return;
        }
        tarea.marcarCompletada();
        guardarTareas("Tarea marcada como completada.");
    }

    private static void eliminarTarea() {
        Tarea tarea = buscarPorIdSolicitado();
        if (tarea == null) {
            return;
        }
        TAREAS.remove(tarea);
        guardarTareas("Tarea eliminada.");
    }

    private static Tarea buscarPorIdSolicitado() {
        if (TAREAS.isEmpty()) {
            System.out.println("No hay tareas guardadas.");
            return null;
        }
        listarTareas();
        System.out.print("Introduce el ID de la tarea (0 para cancelar): ");
        String texto = SCANNER.nextLine().trim();
        int id;
        try {
            id = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            System.out.println("El ID debe ser un número entero.");
            return null;
        }
        if (id == 0) {
            System.out.println("Operación cancelada.");
            return null;
        }

        for (Tarea tarea : TAREAS) {
            if (tarea.getId() == id) {
                return tarea;
            }
        }
        System.out.println("No existe una tarea con ese ID.");
        return null;
    }

    private static void guardarTareas(String mensajeExito) {
        try {
            ALMACEN.guardar(TAREAS);
            System.out.println(mensajeExito + " Los cambios se guardaron en data/tareas.txt.");
        } catch (IOException e) {
            System.out.println("No se pudieron guardar los cambios: " + e.getMessage());
        }
    }
}
