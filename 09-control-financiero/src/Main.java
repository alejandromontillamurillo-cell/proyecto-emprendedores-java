import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.stream.Collectors;

/** Controla ingresos y gastos y genera un resumen financiero con Streams. */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final List<Movimiento> MOVIMIENTOS = new ArrayList<>();

    public static void main(String[] args) {
        boolean continuar = true;
        System.out.println("=== CONTROL FINANCIERO ===");

        while (continuar) {
            mostrarMenu();
            String opcion = SCANNER.nextLine().trim();
            switch (opcion) {
                case "1":
                    registrarMovimiento(TipoMovimiento.INGRESO);
                    break;
                case "2":
                    registrarMovimiento(TipoMovimiento.GASTO);
                    break;
                case "3":
                    listarMovimientos();
                    break;
                case "4":
                    mostrarInforme();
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
        System.out.println("1. Registrar ingreso");
        System.out.println("2. Registrar gasto");
        System.out.println("3. Ver movimientos");
        System.out.println("4. Ver informe financiero");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void registrarMovimiento(TipoMovimiento tipo) {
        System.out.print("Descripción: ");
        String descripcion = SCANNER.nextLine().trim();
        if (descripcion.isEmpty()) {
            System.out.println("La descripción no puede estar vacía.");
            return;
        }

        System.out.print("Categoría (por ejemplo, ventas, alquiler, suministros): ");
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
            System.out.println("Importe no válido. Ejemplo: 125,50.");
            return;
        }
        if (importe.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("El importe debe ser mayor que cero.");
            return;
        }

        MOVIMIENTOS.add(new Movimiento(tipo, descripcion, categoria, importe));
        System.out.println(tipo + " registrado correctamente.");
    }

    private static void listarMovimientos() {
        if (MOVIMIENTOS.isEmpty()) {
            System.out.println("Todavía no hay movimientos.");
            return;
        }
        System.out.println("\n--- Movimientos ---");
        MOVIMIENTOS.forEach(System.out::println);
    }

    private static void mostrarInforme() {
        BigDecimal ingresos = sumarPorTipo(TipoMovimiento.INGRESO);
        BigDecimal gastos = sumarPorTipo(TipoMovimiento.GASTO);
        BigDecimal balance = ingresos.subtract(gastos);

        System.out.println("\n--- Resumen financiero ---");
        System.out.println("Ingresos: " + ingresos.toPlainString());
        System.out.println("Gastos: " + gastos.toPlainString());
        System.out.println("Balance: " + balance.toPlainString());

        Map<String, BigDecimal> gastosPorCategoria = MOVIMIENTOS.stream()
                .filter(movimiento -> movimiento.getTipo() == TipoMovimiento.GASTO)
                .collect(Collectors.groupingBy(
                        Movimiento::getCategoria,
                        TreeMap::new,
                        Collectors.reducing(BigDecimal.ZERO, Movimiento::getImporte, BigDecimal::add)
                ));

        if (gastosPorCategoria.isEmpty()) {
            System.out.println("No hay gastos para agrupar por categoría.");
            return;
        }

        System.out.println("Gastos por categoría:");
        gastosPorCategoria.forEach((categoria, total) ->
                System.out.println("- " + categoria + ": " + total.toPlainString()));
    }

    private static BigDecimal sumarPorTipo(TipoMovimiento tipo) {
        return MOVIMIENTOS.stream()
                .filter(movimiento -> movimiento.getTipo() == tipo)
                .map(Movimiento::getImporte)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
