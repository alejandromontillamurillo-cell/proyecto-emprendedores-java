import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.TreeMap;

/** Importa ventas de un archivo y presenta un resumen de facturación. */
public class Main {
    public static void main(String[] args) {
        Path archivo = args.length > 0 ? Paths.get(args[0]) : Paths.get("datos", "ventas.csv");
        try {
            ResultadoImportacion resultado = new LectorVentasCsv().leer(archivo);
            mostrarResultado(resultado);
        } catch (IOException e) {
            System.out.println("No se pudo leer " + archivo + ": " + e.getMessage());
            System.out.println("Comprueba que el archivo existe y que tienes permiso para leerlo.");
        }
    }

    private static void mostrarResultado(ResultadoImportacion resultado) {
        System.out.println("=== IMPORTADOR DE VENTAS ===");
        System.out.println("Ventas importadas: " + resultado.getVentas().size());
        System.out.println("Filas con errores: " + resultado.getErrores().size());

        if (!resultado.getErrores().isEmpty()) {
            System.out.println("\n--- Filas que requieren revisión ---");
            resultado.getErrores().forEach(System.out::println);
        }
        if (resultado.getVentas().isEmpty()) {
            System.out.println("No hay ventas válidas para resumir.");
            return;
        }

        Map<String, BigDecimal> facturacionPorProducto = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        Map<String, Integer> unidadesPorProducto = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        resultado.getVentas().forEach(venta -> {
            facturacionPorProducto.merge(venta.getProducto(), venta.getImporte(), BigDecimal::add);
            unidadesPorProducto.merge(venta.getProducto(), venta.getCantidad(), Integer::sum);
        });

        BigDecimal facturacionTotal = resultado.getVentas().stream()
                .map(Venta::getImporte)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("\n--- Facturación por producto ---");
        facturacionPorProducto.forEach((producto, importe) ->
                System.out.println(producto + " | Unidades: " + unidadesPorProducto.get(producto)
                        + " | Facturación: " + importe.toPlainString()));
        System.out.println("Facturación total: " + facturacionTotal.toPlainString());
    }
}
