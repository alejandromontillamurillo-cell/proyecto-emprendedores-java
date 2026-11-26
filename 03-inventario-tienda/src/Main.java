import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Inventario básico de productos para practicar Java orientado a objetos. */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final List<Producto> PRODUCTOS = new ArrayList<>();

    public static void main(String[] args) {
        boolean continuar = true;
        System.out.println("=== INVENTARIO DE TIENDA ===");

        while (continuar) {
            mostrarMenu();
            String opcion = SCANNER.nextLine().trim();
            switch (opcion) {
                case "1":
                    agregarProducto();
                    break;
                case "2":
                    listarProductos();
                    break;
                case "3":
                    buscarProducto();
                    break;
                case "4":
                    actualizarStock();
                    break;
                case "5":
                    mostrarValorInventario();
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
        System.out.println("1. Añadir producto");
        System.out.println("2. Ver todos los productos");
        System.out.println("3. Buscar producto por nombre");
        System.out.println("4. Actualizar unidades en stock");
        System.out.println("5. Calcular valor del inventario");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void agregarProducto() {
        System.out.print("Nombre del producto: ");
        String nombre = SCANNER.nextLine().trim();
        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        System.out.print("Precio por unidad: ");
        BigDecimal precio = leerImportePositivo();
        if (precio == null) {
            return;
        }

        System.out.print("Unidades iniciales en stock: ");
        Integer stock = leerEnteroNoNegativo();
        if (stock == null) {
            return;
        }

        PRODUCTOS.add(new Producto(nombre, precio, stock));
        System.out.println("Producto añadido correctamente.");
    }

    private static void listarProductos() {
        if (PRODUCTOS.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }

        System.out.println("\n--- Productos ---");
        for (int i = 0; i < PRODUCTOS.size(); i++) {
            System.out.println((i + 1) + ". " + PRODUCTOS.get(i));
        }
    }

    private static void buscarProducto() {
        if (PRODUCTOS.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }

        System.out.print("Nombre o parte del nombre: ");
        String consulta = SCANNER.nextLine().trim().toLowerCase();
        if (consulta.isEmpty()) {
            System.out.println("La búsqueda no puede estar vacía.");
            return;
        }

        int encontrados = 0;
        for (Producto producto : PRODUCTOS) {
            if (producto.getNombre().toLowerCase().contains(consulta)) {
                System.out.println(producto);
                encontrados++;
            }
        }
        if (encontrados == 0) {
            System.out.println("No se encontraron productos con ese nombre.");
        }
    }

    private static void actualizarStock() {
        if (PRODUCTOS.isEmpty()) {
            System.out.println("No hay productos cuyo stock actualizar.");
            return;
        }

        listarProductos();
        System.out.print("Número del producto (0 para cancelar): ");
        Integer numero = leerEnteroNoNegativo();
        if (numero == null) {
            return;
        }
        if (numero == 0) {
            System.out.println("Actualización cancelada.");
            return;
        }
        if (numero > PRODUCTOS.size()) {
            System.out.println("Ese número no corresponde a ningún producto.");
            return;
        }

        System.out.print("Nuevo número total de unidades: ");
        Integer nuevoStock = leerEnteroNoNegativo();
        if (nuevoStock == null) {
            return;
        }

        Producto producto = PRODUCTOS.get(numero - 1);
        producto.setStock(nuevoStock);
        System.out.println("Stock actualizado: " + producto.getNombre() + " tiene " + nuevoStock + " unidades.");
    }

    private static void mostrarValorInventario() {
        BigDecimal total = BigDecimal.ZERO;
        for (Producto producto : PRODUCTOS) {
            total = total.add(producto.getPrecio().multiply(BigDecimal.valueOf(producto.getStock())));
        }
        System.out.println("Valor total del inventario: " + total.toPlainString());
    }

    private static BigDecimal leerImportePositivo() {
        String texto = SCANNER.nextLine().trim().replace(',', '.');
        try {
            BigDecimal importe = new BigDecimal(texto);
            if (importe.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("El precio debe ser mayor que cero.");
                return null;
            }
            return importe;
        } catch (NumberFormatException e) {
            System.out.println("Precio no válido. Ejemplo: 3,50.");
            return null;
        }
    }

    private static Integer leerEnteroNoNegativo() {
        String texto = SCANNER.nextLine().trim();
        try {
            int numero = Integer.parseInt(texto);
            if (numero < 0) {
                System.out.println("El número no puede ser negativo.");
                return null;
            }
            return numero;
        } catch (NumberFormatException e) {
            System.out.println("Entrada no válida. Escribe un número entero.");
            return null;
        }
    }
}
