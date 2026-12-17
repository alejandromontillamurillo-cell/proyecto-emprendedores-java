import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Punto de entrada de la aplicación de consola. */
public class Main {
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        GestorIncidencias gestor = new GestorIncidencias();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            System.out.println("=== GESTOR DE INCIDENCIAS ===");
            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();
                switch (opcion) {
                    case "1": registrar(scanner, gestor); break;
                    case "2": mostrar(gestor.listarTodas()); break;
                    case "3": mostrar(gestor.listarPendientes()); break;
                    case "4": cambiarEstado(scanner, gestor, EstadoIncidencia.EN_PROGRESO); break;
                    case "5": cambiarEstado(scanner, gestor, EstadoIncidencia.RESUELTA); break;
                    case "0":
                        continuar = false;
                        System.out.println("¡Hasta pronto!");
                        break;
                    default: System.out.println("Opción no válida.");
                }
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n1. Registrar incidencia");
        System.out.println("2. Ver todas (prioridad alta primero)");
        System.out.println("3. Ver pendientes");
        System.out.println("4. Marcar como EN_PROGRESO");
        System.out.println("5. Marcar como RESUELTA");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void registrar(Scanner scanner, GestorIncidencias gestor) {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();
        System.out.print("Prioridad (BAJA, MEDIA, ALTA): ");
        String textoPrioridad = scanner.nextLine().trim().toUpperCase(Locale.ROOT);

        try {
            Incidencia incidencia = gestor.registrar(titulo, descripcion, Prioridad.valueOf(textoPrioridad));
            System.out.println("Incidencia #" + incidencia.getId() + " registrada como ABIERTA.");
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo registrar: " + e.getMessage());
        }
    }

    private static void cambiarEstado(Scanner scanner, GestorIncidencias gestor,
                                      EstadoIncidencia nuevoEstado) {
        System.out.print("Identificador de la incidencia: ");
        String textoId = scanner.nextLine().trim();
        try {
            int id = Integer.parseInt(textoId);
            gestor.cambiarEstado(id, nuevoEstado);
            System.out.println("Incidencia #" + id + " actualizada a " + nuevoEstado + ".");
        } catch (NumberFormatException e) {
            System.out.println("El identificador debe ser un número entero.");
        } catch (IllegalStateException | NoSuchElementException e) {
            System.out.println("No se pudo actualizar: " + e.getMessage());
        }
    }

    private static void mostrar(List<Incidencia> incidencias) {
        if (incidencias.isEmpty()) {
            System.out.println("No hay incidencias para mostrar.");
            return;
        }
        System.out.println("\n--- Incidencias ---");
        for (Incidencia incidencia : incidencias) {
            System.out.println("#" + incidencia.getId() + " | " + incidencia.getPrioridad()
                    + " | " + incidencia.getEstado() + " | " + incidencia.getTitulo()
                    + " | " + incidencia.getFechaCreacion().format(FORMATO_FECHA));
            System.out.println("  " + incidencia.getDescripcion());
        }
    }
}
