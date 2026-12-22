import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Interfaz de consola del control de consumo eléctrico. */
public class Main {
    public static void main(String[] args) {
        ControlConsumo control = new ControlConsumo();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            System.out.println("=== CONTROL DE CONSUMO ELÉCTRICO ===");
            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();
                switch (opcion) {
                    case "1": registrar(scanner, control); break;
                    case "2": mostrarLecturas(control.listar()); break;
                    case "3": calcular(scanner, control); break;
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
        System.out.println("\n1. Registrar lectura del contador");
        System.out.println("2. Ver lecturas (más recientes primero)");
        System.out.println("3. Calcular consumo entre dos lecturas");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void registrar(Scanner scanner, ControlConsumo control) {
        try {
            System.out.print("Fecha de lectura (AAAA-MM-DD): ");
            LocalDate fecha = LocalDate.parse(scanner.nextLine().trim());
            System.out.print("Contador acumulado en kWh: ");
            BigDecimal acumulado = new BigDecimal(scanner.nextLine().trim().replace(',', '.'));
            control.registrar(new LecturaContador(fecha, acumulado));
            System.out.println("Lectura registrada para " + fecha + ".");
        } catch (DateTimeParseException e) {
            System.out.println("La fecha debe tener el formato AAAA-MM-DD.");
        } catch (NumberFormatException e) {
            System.out.println("La lectura debe ser un número decimal, por ejemplo 1250.75.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("No se pudo registrar: " + e.getMessage());
        }
    }

    private static void calcular(Scanner scanner, ControlConsumo control) {
        try {
            System.out.print("Fecha inicial (AAAA-MM-DD): ");
            LocalDate desde = LocalDate.parse(scanner.nextLine().trim());
            System.out.print("Fecha final (AAAA-MM-DD): ");
            LocalDate hasta = LocalDate.parse(scanner.nextLine().trim());
            BigDecimal consumo = control.consumoEntre(desde, hasta);
            System.out.println("Consumo entre " + desde + " y " + hasta + ": "
                    + consumo.toPlainString() + " kWh.");
        } catch (DateTimeParseException e) {
            System.out.println("La fecha debe tener el formato AAAA-MM-DD.");
        } catch (IllegalArgumentException | NoSuchElementException e) {
            System.out.println("No se pudo calcular: " + e.getMessage());
        }
    }

    private static void mostrarLecturas(List<LecturaContador> lecturas) {
        if (lecturas.isEmpty()) {
            System.out.println("No hay lecturas registradas.");
            return;
        }
        System.out.println("\n--- Lecturas acumuladas ---");
        for (LecturaContador lectura : lecturas) {
            System.out.println(lectura.getFecha() + " | "
                    + lectura.getKilovatiosHoraAcumulados().toPlainString() + " kWh");
        }
    }
}
