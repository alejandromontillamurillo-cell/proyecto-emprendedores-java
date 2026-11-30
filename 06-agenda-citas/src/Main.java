import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/** Agenda sencilla de citas para practicar fechas, listas y reglas de negocio. */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final List<Cita> CITAS = new ArrayList<>();
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm")
            .withResolverStyle(ResolverStyle.STRICT);
    private static final int DURACION_MINUTOS = 60;
    private static int siguienteId = 1;

    public static void main(String[] args) {
        boolean continuar = true;
        System.out.println("=== AGENDA DE CITAS ===");

        while (continuar) {
            mostrarMenu();
            String opcion = SCANNER.nextLine().trim();
            switch (opcion) {
                case "1":
                    reservarCita();
                    break;
                case "2":
                    listarCitas();
                    break;
                case "3":
                    cancelarCita();
                    break;
                case "0":
                    continuar = false;
                    System.out.println("¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        SCANNER.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("1. Reservar cita");
        System.out.println("2. Ver citas próximas");
        System.out.println("3. Cancelar cita");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void reservarCita() {
        System.out.print("Nombre del cliente: ");
        String cliente = SCANNER.nextLine().trim();
        if (cliente.isEmpty()) {
            System.out.println("El nombre del cliente no puede estar vacío.");
            return;
        }

        System.out.print("Motivo o servicio: ");
        String motivo = SCANNER.nextLine().trim();
        if (motivo.isEmpty()) {
            System.out.println("El motivo no puede estar vacío.");
            return;
        }

        System.out.print("Fecha y hora (dd/MM/yyyy HH:mm): ");
        String textoFecha = SCANNER.nextLine().trim();
        LocalDateTime fechaHora;
        try {
            fechaHora = LocalDateTime.parse(textoFecha, FORMATO);
        } catch (DateTimeParseException e) {
            System.out.println("Fecha no válida. Ejemplo: 04/12/2026 14:30.");
            return;
        }

        if (!fechaHora.isAfter(LocalDateTime.now())) {
            System.out.println("La cita debe ser en una fecha y hora futuras.");
            return;
        }

        if (haySolapamiento(fechaHora)) {
            System.out.println("Ese horario se solapa con otra cita. Cada cita dura una hora.");
            return;
        }

        Cita cita = new Cita(siguienteId, cliente, motivo, fechaHora);
        CITAS.add(cita);
        siguienteId++;
        System.out.println("Cita reservada: " + cita);
    }

    private static boolean haySolapamiento(LocalDateTime inicioNuevo) {
        LocalDateTime finNuevo = inicioNuevo.plusMinutes(DURACION_MINUTOS);
        for (Cita existente : CITAS) {
            LocalDateTime inicioExistente = existente.getFechaHora();
            LocalDateTime finExistente = inicioExistente.plusMinutes(DURACION_MINUTOS);
            boolean empiezaAntesDeQueAcabeLaExistente = inicioNuevo.isBefore(finExistente);
            boolean acabaDespuesDeQueEmpieceLaExistente = finNuevo.isAfter(inicioExistente);
            if (empiezaAntesDeQueAcabeLaExistente && acabaDespuesDeQueEmpieceLaExistente) {
                return true;
            }
        }
        return false;
    }

    private static void listarCitas() {
        if (CITAS.isEmpty()) {
            System.out.println("No hay citas reservadas.");
            return;
        }

        List<Cita> ordenadas = new ArrayList<>(CITAS);
        ordenadas.sort(Comparator.comparing(Cita::getFechaHora));
        System.out.println("\n--- Citas reservadas ---");
        for (Cita cita : ordenadas) {
            System.out.println(cita);
        }
    }

    private static void cancelarCita() {
        if (CITAS.isEmpty()) {
            System.out.println("No hay citas que cancelar.");
            return;
        }

        listarCitas();
        System.out.print("Introduce el ID de la cita (0 para volver): ");
        String textoId = SCANNER.nextLine().trim();
        int id;
        try {
            id = Integer.parseInt(textoId);
        } catch (NumberFormatException e) {
            System.out.println("El ID debe ser un número entero.");
            return;
        }
        if (id == 0) {
            System.out.println("Cancelación anulada.");
            return;
        }

        for (int i = 0; i < CITAS.size(); i++) {
            if (CITAS.get(i).getId() == id) {
                Cita eliminada = CITAS.remove(i);
                System.out.println("Cita cancelada: " + eliminada.getCliente() + " — "
                        + eliminada.getFechaHora().format(FORMATO));
                return;
            }
        }
        System.out.println("No se encontró una cita con ese ID.");
    }
}
