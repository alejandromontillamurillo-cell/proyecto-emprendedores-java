import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/** Interfaz de consola del gestor de préstamos. */
public class Main {
    public static void main(String[] args) {
        GestorPrestamos gestor = new GestorPrestamos();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            System.out.println("=== PRÉSTAMOS DE EQUIPOS ===");
            while (continuar) {
                mostrarMenu();
                switch (scanner.nextLine().trim()) {
                    case "1": registrarEquipo(scanner, gestor); break;
                    case "2": prestar(scanner, gestor); break;
                    case "3": devolver(scanner, gestor); break;
                    case "4": mostrar(gestor.listarActivos(), "Préstamos activos"); break;
                    case "5": mostrar(gestor.listarVencidos(LocalDate.now()), "Préstamos vencidos a día de hoy"); break;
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
        System.out.println("\n1. Registrar equipo en inventario");
        System.out.println("2. Prestar equipo");
        System.out.println("3. Registrar devolución");
        System.out.println("4. Ver préstamos activos");
        System.out.println("5. Ver préstamos vencidos");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void registrarEquipo(Scanner scanner, GestorPrestamos gestor) {
        try {
            System.out.print("Código del equipo: ");
            String codigo = scanner.nextLine();
            System.out.print("Nombre del equipo: ");
            String nombre = scanner.nextLine();
            gestor.registrarEquipo(new Equipo(codigo, nombre));
            System.out.println("Equipo registrado.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("No se pudo registrar: " + e.getMessage());
        }
    }

    private static void prestar(Scanner scanner, GestorPrestamos gestor) {
        try {
            System.out.print("Código del equipo: ");
            String codigo = scanner.nextLine();
            System.out.print("Persona responsable: ");
            String responsable = scanner.nextLine();
            System.out.print("Fecha de inicio (AAAA-MM-DD): ");
            LocalDate inicio = LocalDate.parse(scanner.nextLine().trim());
            System.out.print("Fecha límite (AAAA-MM-DD): ");
            LocalDate limite = LocalDate.parse(scanner.nextLine().trim());
            Prestamo prestamo = gestor.prestar(codigo, responsable, inicio, limite);
            System.out.println("Préstamo " + prestamo.getId() + " registrado para "
                    + prestamo.getEquipo().getNombre() + ".");
        } catch (DateTimeParseException e) {
            System.out.println("Las fechas deben tener el formato AAAA-MM-DD.");
        } catch (IllegalArgumentException | IllegalStateException | java.util.NoSuchElementException e) {
            System.out.println("No se pudo prestar: " + e.getMessage());
        }
    }

    private static void devolver(Scanner scanner, GestorPrestamos gestor) {
        try {
            System.out.print("ID del préstamo: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Fecha de devolución (AAAA-MM-DD): ");
            LocalDate fecha = LocalDate.parse(scanner.nextLine().trim());
            Prestamo prestamo = gestor.devolver(id, fecha);
            System.out.println("Devolución registrada para " + prestamo.getEquipo().getNombre() + ".");
        } catch (DateTimeParseException | NumberFormatException e) {
            System.out.println("Revisa el ID y usa fechas con formato AAAA-MM-DD.");
        } catch (IllegalArgumentException | IllegalStateException | java.util.NoSuchElementException e) {
            System.out.println("No se pudo registrar la devolución: " + e.getMessage());
        }
    }

    private static void mostrar(List<Prestamo> prestamos, String titulo) {
        System.out.println("\n--- " + titulo + " ---");
        if (prestamos.isEmpty()) {
            System.out.println("No hay préstamos que mostrar.");
            return;
        }
        for (Prestamo prestamo : prestamos) {
            System.out.println("ID " + prestamo.getId() + " | "
                    + prestamo.getEquipo().getCodigo() + " — " + prestamo.getEquipo().getNombre()
                    + " | responsable: " + prestamo.getResponsable()
                    + " | inicio: " + prestamo.getFechaInicio()
                    + " | límite: " + prestamo.getFechaLimite());
        }
    }
}
