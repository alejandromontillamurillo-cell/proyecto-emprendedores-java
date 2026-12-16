import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/** Interfaz de consola del planificador preventivo. */
public class Main {
    public static void main(String[] args) {
        PlanificadorMantenimiento planificador = new PlanificadorMantenimiento();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            System.out.println("=== PLANIFICADOR DE MANTENIMIENTO ===");
            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();
                switch (opcion) {
                    case "1":
                        registrarEquipo(scanner, planificador);
                        break;
                    case "2":
                        mostrarAgenda(planificador.obtenerAgendaOrdenada());
                        break;
                    case "3":
                        mostrarAgenda(planificador.obtenerRevisionesPendientes(LocalDate.now()));
                        break;
                    case "0":
                        continuar = false;
                        System.out.println("¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n1. Registrar equipo");
        System.out.println("2. Ver agenda completa");
        System.out.println("3. Ver revisiones atrasadas o próximas (7 días)");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void registrarEquipo(Scanner scanner, PlanificadorMantenimiento planificador) {
        System.out.print("Nombre del equipo: ");
        String nombre = scanner.nextLine();
        System.out.print("Fecha de última revisión (AAAA-MM-DD): ");
        String textoFecha = scanner.nextLine().trim();
        System.out.print("Periodicidad de revisión en días: ");
        String textoPeriodicidad = scanner.nextLine().trim();

        try {
            LocalDate ultimaRevision = LocalDate.parse(textoFecha);
            int periodicidadDias = Integer.parseInt(textoPeriodicidad);
            planificador.agregar(new Equipo(nombre, ultimaRevision, periodicidadDias));
            System.out.println("Equipo registrado. Próxima revisión: "
                    + ultimaRevision.plusDays(periodicidadDias));
        } catch (DateTimeParseException e) {
            System.out.println("Fecha no válida. Usa el formato AAAA-MM-DD, por ejemplo 2026-12-20.");
        } catch (NumberFormatException e) {
            System.out.println("La periodicidad debe ser un número entero de días.");
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo registrar: " + e.getMessage());
        }
    }

    private static void mostrarAgenda(List<Equipo> equipos) {
        if (equipos.isEmpty()) {
            System.out.println("No hay revisiones para mostrar.");
            return;
        }

        LocalDate hoy = LocalDate.now();
        System.out.println("\n--- Agenda ordenada por próxima revisión ---");
        for (Equipo equipo : equipos) {
            long dias = equipo.diasHastaRevision(hoy);
            String plazo;
            if (dias < 0) {
                plazo = "Atrasada " + Math.abs(dias) + " días";
            } else if (dias == 0) {
                plazo = "Vence hoy";
            } else {
                plazo = "En " + dias + " días";
            }
            System.out.println(equipo.getNombre() + " | Próxima revisión: "
                    + equipo.getProximaRevision() + " | " + equipo.getEstado(hoy) + " | " + plazo);
        }
    }
}
