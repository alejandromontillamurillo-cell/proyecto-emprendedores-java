import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/** Interfaz de consola para la cola de atención. */
public class Main {
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) {
        ColaAtencion cola = new ColaAtencion();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            System.out.println("=== COLA DE ATENCIÓN ===");
            while (continuar) {
                mostrarMenu();
                switch (scanner.nextLine().trim()) {
                    case "1": registrar(scanner, cola); break;
                    case "2": llamarSiguiente(cola); break;
                    case "3": mostrarPendientes(cola.listarPendientes()); break;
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
        System.out.println("\n1. Registrar cliente");
        System.out.println("2. Llamar al siguiente turno");
        System.out.println("3. Ver cola de espera");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void registrar(Scanner scanner, ColaAtencion cola) {
        try {
            System.out.print("Nombre del cliente: ");
            String nombre = scanner.nextLine();
            System.out.print("Motivo de la visita: ");
            String motivo = scanner.nextLine();
            Turno turno = cola.registrar(nombre, motivo);
            System.out.println("Turno " + turno.getId() + " registrado para "
                    + turno.getNombreCliente() + ".");
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo registrar: " + e.getMessage());
        }
    }

    private static void llamarSiguiente(ColaAtencion cola) {
        Optional<Turno> turno = cola.llamarSiguiente();
        if (turno.isPresent()) {
            System.out.println("Siguiente: turno " + turno.get().getId() + " — "
                    + turno.get().getNombreCliente() + " (" + turno.get().getMotivo() + ").");
        } else {
            System.out.println("No hay clientes pendientes.");
        }
    }

    private static void mostrarPendientes(List<Turno> turnos) {
        if (turnos.isEmpty()) {
            System.out.println("La cola está vacía.");
            return;
        }
        System.out.println("\n--- Clientes en espera ---");
        for (Turno turno : turnos) {
            System.out.println("Turno " + turno.getId() + " | " + turno.getNombreCliente()
                    + " | " + turno.getMotivo() + " | "
                    + turno.getFechaRegistro().format(FORMATO_FECHA));
        }
        System.out.println("Total pendientes: " + turnos.size());
    }
}
