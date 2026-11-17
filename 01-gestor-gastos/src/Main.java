import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Gestor sencillo de gastos para practicar Java por consola.
 * Los datos se guardan sólo mientras el programa está abierto.
 */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final List<Gasto> GASTOS = new ArrayList<>();
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        boolean continuar = true;

        System.out.println("=== GESTOR DE GASTOS ===");

        while (continuar) {
            mostrarMenu();
            String opcion = SCANNER.nextLine().trim();

            switch (opcion) {
                case "1":
                    agregarGasto();
                    break;
                case "2":
                    listarGastos();
                    break;
                case "3":
                    mostrarTotal();
                    break;
                case "4":
                    eliminarGasto();
                    break;
                case "0":
                    continuar = false;
                    System.out.println("¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida. Elige una opción del menú.");
            }
        }

        SCANNER.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("1. Añadir un gasto");
        System.out.println("2. Ver todos los gastos");
        System.out.println("3. Ver el total gastado");
        System.out.println("4. Eliminar un gasto");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void agregarGasto() {
        System.out.print("Descripción del gasto: ");
        String descripcion = SCANNER.nextLine().trim();
        if (descripcion.isEmpty()) {
            System.out.println("La descripción no puede estar vacía.");
            return;
        }

        System.out.print("Categoría (por ejemplo, comida, transporte, ocio): ");
        String categoria = SCANNER.nextLine().trim();
        if (categoria.isEmpty()) {
            System.out.println("La categoría no puede estar vacía.");
            return;
        }

        System.out.print("Importe: ");
        String textoImporte = SCANNER.nextLine().trim().replace(',', '.');
        BigDecimal importe;
        try {
            importe = new BigDecimal(textoImporte);
        } catch (NumberFormatException e) {
            System.out.println("Importe no válido. Escribe un número, por ejemplo 12,50.");
            return;
        }

        if (importe.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("El importe debe ser mayor que cero.");
            return;
        }

        Gasto gasto = new Gasto(descripcion, categoria, importe, LocalDate.now());
        GASTOS.add(gasto);
        System.out.println("Gasto añadido correctamente.");
    }

    private static void listarGastos() {
        if (GASTOS.isEmpty()) {
            System.out.println("Todavía no has añadido ningún gasto.");
            return;
        }

        System.out.println("\n--- Tus gastos ---");
        for (int i = 0; i < GASTOS.size(); i++) {
            System.out.println((i + 1) + ". " + GASTOS.get(i));
        }
    }

    private static void mostrarTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Gasto gasto : GASTOS) {
            total = total.add(gasto.getImporte());
        }
        System.out.println("Total gastado: " + total.toPlainString());
    }

    private static void eliminarGasto() {
        if (GASTOS.isEmpty()) {
            System.out.println("No hay gastos que eliminar.");
            return;
        }

        listarGastos();
        System.out.print("Número del gasto que quieres eliminar (0 para cancelar): ");
        String textoNumero = SCANNER.nextLine().trim();
        int numero;
        try {
            numero = Integer.parseInt(textoNumero);
        } catch (NumberFormatException e) {
            System.out.println("Escribe un número de la lista.");
            return;
        }

        if (numero == 0) {
            System.out.println("Eliminación cancelada.");
            return;
        }
        if (numero < 1 || numero > GASTOS.size()) {
            System.out.println("Ese número no corresponde a ningún gasto.");
            return;
        }

        Gasto eliminado = GASTOS.remove(numero - 1);
        System.out.println("Gasto eliminado: " + eliminado.getDescripcion());
    }

    /** Representa un gasto individual. */
    private static class Gasto {
        private final String descripcion;
        private final String categoria;
        private final BigDecimal importe;
        private final LocalDate fecha;

        private Gasto(String descripcion, String categoria, BigDecimal importe, LocalDate fecha) {
            this.descripcion = descripcion;
            this.categoria = categoria;
            this.importe = importe;
            this.fecha = fecha;
        }

        private String getDescripcion() {
            return descripcion;
        }

        private BigDecimal getImporte() {
            return importe;
        }

        @Override
        public String toString() {
            return fecha.format(FORMATO_FECHA) + " | " + categoria + " | " + descripcion
                    + " | " + importe.toPlainString();
        }
    }
}
