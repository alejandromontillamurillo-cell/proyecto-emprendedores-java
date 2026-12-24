import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/** Interfaz de consola del control de garantías. */
public class Main {
    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        GestorGarantias gestor = new GestorGarantias();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            System.out.println("=== CONTROL DE GARANTÍAS ===");
            while (continuar) {
                mostrarMenu();
                switch (scanner.nextLine().trim()) {
                    case "1": registrar(scanner, gestor); break;
                    case "2": mostrar(gestor.listarPorVencimiento()); break;
                    case "3": mostrar(gestor.proximasAVencer(LocalDate.now(), 30)); break;
                    case "4": buscar(scanner, gestor); break;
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
        System.out.println("\n1. Registrar producto");
        System.out.println("2. Ver productos por fecha de fin de garantía");
        System.out.println("3. Ver garantías que vencen en los próximos 30 días");
        System.out.println("4. Buscar por número de serie");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void registrar(Scanner scanner, GestorGarantias gestor) {
        try {
            System.out.print("Número de serie: ");
            String serie = scanner.nextLine();
            System.out.print("Nombre del producto: ");
            String nombre = scanner.nextLine();
            System.out.print("Fecha de compra (AAAA-MM-DD): ");
            LocalDate compra = LocalDate.parse(scanner.nextLine().trim());
            System.out.print("Duración de garantía en meses: ");
            int meses = Integer.parseInt(scanner.nextLine().trim());
            GarantiaProducto garantia = new GarantiaProducto(serie, nombre, compra, meses);
            gestor.agregar(garantia);
            System.out.println("Producto registrado. La garantía finaliza el "
                    + garantia.getFechaFinGarantia() + ".");
        } catch (DateTimeParseException e) {
            System.out.println("La fecha debe tener el formato AAAA-MM-DD.");
        } catch (NumberFormatException e) {
            System.out.println("La duración debe ser un número entero de meses.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("No se pudo registrar: " + e.getMessage());
        }
    }

    private static void buscar(Scanner scanner, GestorGarantias gestor) {
        try {
            System.out.print("Número de serie: ");
            Optional<GarantiaProducto> resultado = gestor.buscarPorNumeroSerie(scanner.nextLine());
            if (resultado.isPresent()) {
                mostrarGarantia(resultado.get());
            } else {
                System.out.println("No se encontró ese número de serie.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo buscar: " + e.getMessage());
        }
    }

    private static void mostrar(List<GarantiaProducto> productos) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos que mostrar.");
            return;
        }
        System.out.println("\n--- Garantías ---");
        for (GarantiaProducto producto : productos) {
            mostrarGarantia(producto);
        }
    }

    private static void mostrarGarantia(GarantiaProducto producto) {
        System.out.println(producto.getNumeroSerie() + " | " + producto.getNombreProducto()
                + " | compra: " + producto.getFechaCompra().format(FECHA)
                + " | fin: " + producto.getFechaFinGarantia().format(FECHA)
                + " | " + producto.getMesesGarantia() + " meses");
    }
}
