import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Interfaz de consola del control de hábitos. */
public class Main {
    public static void main(String[] args) {
        GestorHabitos gestor = new GestorHabitos();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            System.out.println("=== CONTROL DE HÁBITOS ===");
            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();
                switch (opcion) {
                    case "1": crear(scanner, gestor); break;
                    case "2": listar(gestor.listar()); break;
                    case "3": marcar(scanner, gestor); break;
                    case "4": resumen(scanner, gestor); break;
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
        System.out.println("\n1. Crear hábito");
        System.out.println("2. Ver hábitos");
        System.out.println("3. Marcar hábito completado");
        System.out.println("4. Ver resumen de los últimos 7 días");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void crear(Scanner scanner, GestorHabitos gestor) {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();
        try {
            Habito habito = gestor.crear(nombre, descripcion);
            System.out.println("Hábito creado con ID " + habito.getId() + ".");
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo crear: " + e.getMessage());
        }
    }

    private static void listar(List<Habito> habitos) {
        if (habitos.isEmpty()) {
            System.out.println("Todavía no hay hábitos.");
            return;
        }
        System.out.println("\n--- Hábitos ---");
        for (Habito habito : habitos) {
            LocalDate ultima = habito.getUltimaFechaCompletada();
            System.out.println("ID " + habito.getId() + " | " + habito.getNombre()
                    + " | última vez: " + (ultima == null ? "nunca" : ultima));
            System.out.println("  " + habito.getDescripcion());
        }
    }

    private static void marcar(Scanner scanner, GestorHabitos gestor) {
        System.out.print("ID del hábito: ");
        String textoId = scanner.nextLine().trim();
        System.out.print("Fecha (AAAA-MM-DD; vacío para hoy): ");
        String textoFecha = scanner.nextLine().trim();
        try {
            int id = Integer.parseInt(textoId);
            LocalDate fecha = textoFecha.isEmpty() ? LocalDate.now() : LocalDate.parse(textoFecha);
            gestor.marcarCompletado(id, fecha);
            System.out.println("Hábito marcado para " + fecha + ".");
        } catch (NumberFormatException e) {
            System.out.println("El identificador debe ser un número entero.");
        } catch (DateTimeParseException e) {
            System.out.println("La fecha debe tener el formato AAAA-MM-DD.");
        } catch (NoSuchElementException | IllegalArgumentException e) {
            System.out.println("No se pudo marcar: " + e.getMessage());
        }
    }

    private static void resumen(Scanner scanner, GestorHabitos gestor) {
        System.out.print("Fecha de referencia (AAAA-MM-DD; vacío para hoy): ");
        String textoFecha = scanner.nextLine().trim();
        try {
            LocalDate fecha = textoFecha.isEmpty() ? LocalDate.now() : LocalDate.parse(textoFecha);
            List<Habito> habitos = gestor.listar();
            if (habitos.isEmpty()) {
                System.out.println("Todavía no hay hábitos.");
                return;
            }
            System.out.println("\n--- Últimos 7 días hasta " + fecha + " ---");
            for (Habito habito : habitos) {
                System.out.println(habito.getNombre() + " | " + habito.contarUltimosSieteDias(fecha)
                        + "/7 días | racha actual: " + habito.rachaActual(fecha));
            }
        } catch (DateTimeParseException e) {
            System.out.println("La fecha debe tener el formato AAAA-MM-DD.");
        }
    }
}
