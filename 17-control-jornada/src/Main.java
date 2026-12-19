import java.io.IOException;
import java.nio.file.Paths;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Punto de entrada del control de jornada. */
public class Main {
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            try {
                GestorJornadas gestor = new GestorJornadas(Paths.get("data", "jornadas.csv"));
                ejecutar(scanner, gestor);
            } catch (IOException e) {
                System.out.println("No se pudo cargar o guardar el archivo de jornadas: " + e.getMessage());
            }
        }
    }

    private static void ejecutar(Scanner scanner, GestorJornadas gestor) {
        boolean continuar = true;
        System.out.println("=== CONTROL DE JORNADA ===");
        while (continuar) {
            mostrarMenu();
            String opcion = scanner.nextLine().trim();
            switch (opcion) {
                case "1": ficharEntrada(scanner, gestor); break;
                case "2": ficharSalida(scanner, gestor); break;
                case "3": mostrarJornadas(gestor.listar()); break;
                case "4": mostrarResumenSemanal(gestor); break;
                case "0":
                    continuar = false;
                    System.out.println("¡Hasta pronto!");
                    break;
                default: System.out.println("Opción no válida.");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n1. Registrar entrada");
        System.out.println("2. Registrar salida");
        System.out.println("3. Ver jornadas registradas");
        System.out.println("4. Ver total de esta semana");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void ficharEntrada(Scanner scanner, GestorJornadas gestor) {
        try {
            LocalDate fecha = leerFecha(scanner);
            LocalTime hora = leerHora(scanner, "Hora de entrada");
            gestor.registrarEntrada(fecha, hora);
            System.out.println("Entrada registrada para " + fecha + " a las " + hora.format(FORMATO_HORA) + ".");
        } catch (DateTimeParseException e) {
            System.out.println("Fecha u hora no válidas. Usa AAAA-MM-DD y HH:mm.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("No se pudo registrar: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("No se pudo guardar el registro: " + e.getMessage());
        }
    }

    private static void ficharSalida(Scanner scanner, GestorJornadas gestor) {
        try {
            LocalDate fecha = leerFecha(scanner);
            LocalTime hora = leerHora(scanner, "Hora de salida");
            gestor.registrarSalida(fecha, hora);
            System.out.println("Salida registrada para " + fecha + " a las " + hora.format(FORMATO_HORA) + ".");
        } catch (DateTimeParseException e) {
            System.out.println("Fecha u hora no válidas. Usa AAAA-MM-DD y HH:mm.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("No se pudo registrar: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("No se pudo guardar el registro: " + e.getMessage());
        }
    }

    private static LocalDate leerFecha(Scanner scanner) {
        System.out.print("Fecha (AAAA-MM-DD; vacío para hoy): ");
        String texto = scanner.nextLine().trim();
        return texto.isEmpty() ? LocalDate.now() : LocalDate.parse(texto);
    }

    private static LocalTime leerHora(Scanner scanner, String mensaje) {
        System.out.print(mensaje + " (HH:mm; vacío para la hora actual): ");
        String texto = scanner.nextLine().trim();
        return texto.isEmpty() ? LocalTime.now().withSecond(0).withNano(0) : LocalTime.parse(texto);
    }

    private static void mostrarJornadas(List<JornadaLaboral> jornadas) {
        if (jornadas.isEmpty()) {
            System.out.println("No hay jornadas registradas.");
            return;
        }
        System.out.println("\n--- Jornadas (más recientes primero) ---");
        for (JornadaLaboral jornada : jornadas) {
            String salida = jornada.getSalida() == null
                    ? "pendiente" : jornada.getSalida().format(FORMATO_HORA);
            String duracion = jornada.estaCompleta()
                    ? formatearMinutos(jornada.getMinutosTrabajados()) : "pendiente";
            System.out.println(jornada.getFecha() + " | entrada "
                    + jornada.getEntrada().format(FORMATO_HORA) + " | salida " + salida
                    + " | duración " + duracion);
        }
    }

    private static void mostrarResumenSemanal(GestorJornadas gestor) {
        LocalDate hoy = LocalDate.now();
        LocalDate lunes = hoy.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        long minutos = gestor.totalMinutos(lunes, hoy);
        System.out.println("Total de jornadas completas desde " + lunes + " hasta " + hoy
                + ": " + formatearMinutos(minutos));
    }

    private static String formatearMinutos(long minutos) {
        return (minutos / 60) + " h " + String.format("%02d", minutos % 60) + " min";
    }
}
