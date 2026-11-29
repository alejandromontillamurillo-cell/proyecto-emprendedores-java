import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/** Registra ventas de una tienda y calcula resúmenes por producto. */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final List<Venta> VENTAS = new ArrayList<>();

    public static void main(String[] args) {
        boolean continuar = true;
        System.out.println("=== REGISTRO Y RESUMEN DE VENTAS ===");

        while (continuar) {
            mostrarMenu();
            String opcion = SCANNER.nextLine().trim();
            switch (opcion) {
                case "1":
                    registrarVenta();
                    break;
                case "2":
                    listarVentas();
                    break;
                case "3":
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
        System.out.println("1. Registrar venta");
        System.out.println("2. Ver ventas");
        System.out.println("3. Ver informe por producto");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void registrarVenta() {
        System.out.print("Nombre del producto: ");
        String producto = SCANNER.nextLine().trim();
        if (producto.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        System.out.print("Unidades vendidas: ");
        Integer cantidad = leerEnteroPositivo();
        if (cantidad == null) {
            return;
        }

        System.out.print("Precio por unidad: ");
        BigDecimal precio = leerPrecioPositivo();
        if (precio == null) {
            return;
        }

        VENTAS.add(new Venta(producto, cantidad, precio));
        System.out.println("Venta registrada. Importe: "
                + precio.multiply(BigDecimal.valueOf(cantidad)).toPlainString());
    }

    private static void listarVentas() {
        if (VENTAS.isEmpty()) {
            System.out.println("Todavía no hay ventas registradas.");
            return;
        }
        System.out.println("\n--- Ventas ---");
        for (int i = 0; i < VENTAS.size(); i++) {
            System.out.println((i + 1) + ". " + VENTAS.get(i));
        }
    }

    private static void mostrarInforme() {
        if (VENTAS.isEmpty()) {
            System.out.println("No hay ventas para analizar.");
            return;
        }

        Map<String, ResumenProducto> resumenes = new LinkedHashMap<>();
        BigDecimal totalGeneral = BigDecimal.ZERO;
        for (Venta venta : VENTAS) {
            String clave = venta.getProducto().toLowerCase();
            ResumenProducto resumen = resumenes.get(clave);
            if (resumen == null) {
                resumen = new ResumenProducto(venta.getProducto());
                resumenes.put(clave, resumen);
            }
            resumen.agregar(venta);
            totalGeneral = totalGeneral.add(venta.getImporte());
        }

        System.out.println("\n--- Informe de ventas por producto ---");
        ResumenProducto lider = null;
        for (ResumenProducto resumen : resumenes.values()) {
            System.out.println(resumen);
            if (lider == null || resumen.getImporteTotal().compareTo(lider.getImporteTotal()) > 0) {
                lider = resumen;
            }
        }
        System.out.println("Importe total vendido: " + totalGeneral.toPlainString());
        System.out.println("Producto con mayor facturación: " + lider.getNombre());
    }

    private static Integer leerEnteroPositivo() {
        String texto = SCANNER.nextLine().trim();
        try {
            int valor = Integer.parseInt(texto);
            if (valor <= 0) {
                System.out.println("La cantidad debe ser mayor que cero.");
                return null;
            }
            return valor;
        } catch (NumberFormatException e) {
            System.out.println("Introduce una cantidad entera válida.");
            return null;
        }
    }

    private static BigDecimal leerPrecioPositivo() {
        String texto = SCANNER.nextLine().trim().replace(',', '.');
        try {
            BigDecimal valor = new BigDecimal(texto);
            if (valor.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("El precio debe ser mayor que cero.");
                return null;
            }
            return valor;
        } catch (NumberFormatException e) {
            System.out.println("Introduce un precio válido, por ejemplo 9,95.");
            return null;
        }
    }

    private static class ResumenProducto {
        private final String nombre;
        private int unidades;
        private BigDecimal importeTotal = BigDecimal.ZERO;

        private ResumenProducto(String nombre) {
            this.nombre = nombre;
        }

        private void agregar(Venta venta) {
            unidades += venta.getCantidad();
            importeTotal = importeTotal.add(venta.getImporte());
        }

        private String getNombre() {
            return nombre;
        }

        private BigDecimal getImporteTotal() {
            return importeTotal;
        }

        @Override
        public String toString() {
            return nombre + " | Unidades: " + unidades + " | Facturación: " + importeTotal.toPlainString();
        }
    }
}
