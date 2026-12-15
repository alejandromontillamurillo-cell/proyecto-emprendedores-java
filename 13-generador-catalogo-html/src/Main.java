import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Recoge productos por consola y genera un catálogo HTML local. */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            List<ProductoCatalogo> productos = recogerProductos(scanner);
            String documento = new GeneradorCatalogoHtml().generar(productos);
            Path destino = Paths.get("catalogo.html");
            Files.writeString(destino, documento, StandardCharsets.UTF_8);
            System.out.println("Catálogo creado: " + destino.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("No se pudo guardar el catálogo: " + e.getMessage());
        }
    }

    private static List<ProductoCatalogo> recogerProductos(Scanner scanner) {
        List<ProductoCatalogo> productos = new ArrayList<>();
        boolean agregarOtro = true;
        System.out.println("=== GENERADOR DE CATÁLOGO ===");

        while (agregarOtro) {
            while (true) {
                try {
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Categoría: ");
                    String categoria = scanner.nextLine();
                    System.out.print("Descripción: ");
                    String descripcion = scanner.nextLine();
                    System.out.print("Precio (por ejemplo 19,95): ");
                    BigDecimal precio = new BigDecimal(scanner.nextLine().trim().replace(',', '.'));
                    productos.add(new ProductoCatalogo(nombre, categoria, descripcion, precio));
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("El precio debe ser un número válido. Vuelve a introducir el producto.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Dato no válido: " + e.getMessage() + " Vuelve a intentarlo.");
                }
            }

            System.out.print("¿Quieres añadir otro producto? (s/n): ");
            agregarOtro = scanner.nextLine().trim().equalsIgnoreCase("s");
        }
        return productos;
    }
}
