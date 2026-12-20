import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/** Interfaz de consola del gestor de recetas. */
public class Main {
    public static void main(String[] args) {
        GestorRecetas gestor = new GestorRecetas();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            System.out.println("=== GESTOR DE RECETAS ===");
            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();
                switch (opcion) {
                    case "1": registrar(scanner, gestor); break;
                    case "2": mostrarRecetas(gestor.listar()); break;
                    case "3": buscar(scanner, gestor); break;
                    case "4": escalar(scanner, gestor); break;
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
        System.out.println("\n1. Añadir receta");
        System.out.println("2. Ver recetas");
        System.out.println("3. Buscar por ingrediente");
        System.out.println("4. Calcular ingredientes para otro número de raciones");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void registrar(Scanner scanner, GestorRecetas gestor) {
        try {
            System.out.print("Nombre de la receta: ");
            String nombre = scanner.nextLine();
            int raciones = leerEntero(scanner, "Raciones originales: ");
            int cantidad = leerEntero(scanner, "Número de ingredientes: ");
            if (cantidad <= 0) {
                throw new IllegalArgumentException("Debe añadirse al menos un ingrediente.");
            }

            List<Ingrediente> ingredientes = new ArrayList<>();
            for (int i = 1; i <= cantidad; i++) {
                System.out.println("Ingrediente " + i + ":");
                System.out.print("  Nombre: ");
                String nombreIngrediente = scanner.nextLine();
                BigDecimal cantidadIngrediente = leerDecimal(scanner, "  Cantidad: ");
                System.out.print("  Unidad (g, ml, unidad...): ");
                String unidad = scanner.nextLine();
                ingredientes.add(new Ingrediente(nombreIngrediente, cantidadIngrediente, unidad));
            }
            Receta receta = gestor.agregar(nombre, raciones, ingredientes);
            System.out.println("Receta #" + receta.getId() + " guardada.");
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo guardar: " + e.getMessage());
        }
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private static BigDecimal leerDecimal(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        String texto = scanner.nextLine().trim().replace(',', '.');
        return new BigDecimal(texto);
    }

    private static void buscar(Scanner scanner, GestorRecetas gestor) {
        System.out.print("Ingrediente que quieres encontrar: ");
        String texto = scanner.nextLine();
        try {
            mostrarRecetas(gestor.buscarPorIngrediente(texto));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void escalar(Scanner scanner, GestorRecetas gestor) {
        try {
            int id = leerEntero(scanner, "ID de la receta: ");
            int nuevasRaciones = leerEntero(scanner, "¿Para cuántas raciones?: ");
            Optional<Receta> resultado = gestor.buscarPorId(id);
            if (!resultado.isPresent()) {
                System.out.println("No existe una receta con ese ID.");
                return;
            }
            Receta receta = resultado.get();
            System.out.println("\nIngredientes para " + nuevasRaciones + " raciones de " + receta.getNombre() + ":");
            for (Ingrediente ingrediente : receta.ingredientesParaRaciones(nuevasRaciones)) {
                System.out.println("- " + ingrediente.getNombre() + ": "
                        + ingrediente.getCantidad().toPlainString() + " " + ingrediente.getUnidad());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo calcular: " + e.getMessage());
        }
    }

    private static void mostrarRecetas(List<Receta> recetas) {
        if (recetas.isEmpty()) {
            System.out.println("No se encontraron recetas.");
            return;
        }
        System.out.println("\n--- Recetas ---");
        for (Receta receta : recetas) {
            System.out.println("#" + receta.getId() + " | " + receta.getNombre()
                    + " | " + receta.getRaciones() + " raciones");
            for (Ingrediente ingrediente : receta.getIngredientes()) {
                System.out.println("  - " + ingrediente.getNombre() + ": "
                        + ingrediente.getCantidad().toPlainString() + " " + ingrediente.getUnidad());
            }
        }
    }
}
