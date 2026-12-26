import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Interfaz de consola del registro de visitas. */
public class Main {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) {
        ControlVisitas control = new ControlVisitas();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            System.out.println("=== REGISTRO DE VISITAS ===");
            while (continuar) {
                mostrarMenu();
                switch (scanner.nextLine().trim()) {
                    case "1": registrarEntrada(scanner, control); break;
                    case "2": registrarSalida(scanner, control); break;
                    case "3": mostrarPresentes(control.listarDentro()); break;
                    case "4":
                        System.out.println("Entradas de hoy: "
                                + control.contarEntradasEn(LocalDate.now()));
                        break;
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
        System.out.println("\n1. Registrar entrada");
        System.out.println("2. Registrar salida por ID");
        System.out.println("3. Ver personas que siguen dentro");
        System.out.println("4. Contar entradas de hoy");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void registrarEntrada(Scanner scanner, ControlVisitas control) {
        try {
            System.out.print("Nombre del visitante: ");
            String nombre = scanner.nextLine();
            System.out.print("Motivo de la visita: ");
            String motivo = scanner.nextLine();
            Visita visita = control.registrarEntrada(nombre, motivo, LocalDateTime.now());
            System.out.println("Entrada registrada con ID " + visita.getId() + " a las "
                    + visita.getFechaHoraEntrada().format(FORMATO) + ".");
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo registrar: " + e.getMessage());
        }
    }

    private static void registrarSalida(Scanner scanner, ControlVisitas control) {
        try {
            System.out.print("ID de la visita: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            Visita visita = control.registrarSalida(id, LocalDateTime.now());
            System.out.println("Salida registrada para " + visita.getNombreVisitante() + ".");
        } catch (NumberFormatException e) {
            System.out.println("El ID debe ser un número entero.");
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException e) {
            System.out.println("No se pudo registrar la salida: " + e.getMessage());
        }
    }

    private static void mostrarPresentes(List<Visita> visitas) {
        if (visitas.isEmpty()) {
            System.out.println("No hay visitantes dentro del local.");
            return;
        }
        System.out.println("\n--- Visitantes dentro ---");
        for (Visita visita : visitas) {
            System.out.println("ID " + visita.getId() + " | " + visita.getNombreVisitante()
                    + " | " + visita.getMotivo() + " | entrada: "
                    + visita.getFechaHoraEntrada().format(FORMATO));
        }
        System.out.println("Total dentro: " + visitas.size());
    }
}
