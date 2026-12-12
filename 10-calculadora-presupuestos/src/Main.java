import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Aplicación de consola para preparar un presupuesto. */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        List<LineaPresupuesto> lineas = new ArrayList<>();
        System.out.println("=== CALCULADORA DE PRESUPUESTOS ===");
        boolean agregarOtra = true;
        while (agregarOtra) {
            agregarLinea(lineas);
            if (!lineas.isEmpty()) {
                System.out.print("¿Quieres añadir otra línea? (s/n): ");
                agregarOtra = SCANNER.nextLine().trim().equalsIgnoreCase("s");
            }
        }

        BigDecimal descuento = leerPorcentaje("Porcentaje de descuento (0-100): ");
        BigDecimal iva = leerPorcentaje("Porcentaje de IVA (0-100): ");
        ResumenPresupuesto resumen = new CalculadoraPresupuesto().calcular(lineas, descuento, iva);
        mostrarResumen(lineas, resumen);
        SCANNER.close();
    }

    private static void agregarLinea(List<LineaPresupuesto> lineas) {
        while (true) {
            try {
                System.out.print("Concepto: ");
                String concepto = SCANNER.nextLine().trim();
                BigDecimal precio = leerDecimal("Precio unitario: ");
                int cantidad = leerEnteroPositivo("Cantidad: ");
                lineas.add(new LineaPresupuesto(concepto, precio, cantidad));
                return;
            } catch (IllegalArgumentException e) {
                System.out.println("Dato no válido: " + e.getMessage() + " Inténtalo de nuevo.");
            }
        }
    }

    private static BigDecimal leerPorcentaje(String mensaje) {
        while (true) {
            BigDecimal valor = leerDecimal(mensaje);
            if (valor.compareTo(BigDecimal.ZERO) >= 0 && valor.compareTo(new BigDecimal("100")) <= 0) {
                return valor;
            }
            System.out.println("El porcentaje debe estar entre 0 y 100.");
        }
    }

    private static BigDecimal leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = SCANNER.nextLine().trim().replace(',', '.');
            try {
                BigDecimal valor = new BigDecimal(texto);
                if (valor.compareTo(BigDecimal.ZERO) < 0) {
                    System.out.println("Introduce un valor no negativo.");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Número no válido. Ejemplo: 19,95.");
            }
        }
    }

    private static int leerEnteroPositivo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int cantidad = Integer.parseInt(SCANNER.nextLine().trim());
                if (cantidad > 0) {
                    return cantidad;
                }
            } catch (NumberFormatException ignored) {
                // Se muestra un mensaje común para entradas no numéricas o fuera de rango.
            }
            System.out.println("La cantidad debe ser un número entero mayor que cero.");
        }
    }

    private static void mostrarResumen(List<LineaPresupuesto> lineas, ResumenPresupuesto resumen) {
        System.out.println("\n--- Presupuesto ---");
        for (LineaPresupuesto linea : lineas) {
            System.out.println(linea.getConcepto() + " x " + linea.getCantidad()
                    + " = " + linea.getImporte().toPlainString());
        }
        System.out.println("Subtotal:       " + resumen.getSubtotal().toPlainString());
        System.out.println("Descuento:     -" + resumen.getDescuento().toPlainString());
        System.out.println("Base imponible: " + resumen.getBaseImponible().toPlainString());
        System.out.println("IVA:           +" + resumen.getIva().toPlainString());
        System.out.println("TOTAL:          " + resumen.getTotal().toPlainString());
    }
}
