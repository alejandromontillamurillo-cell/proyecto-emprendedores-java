import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;

/** Pruebas ejecutables con Java estándar, sin dependencias externas. */
public class CalculadoraPresupuestoTest {
    public static void main(String[] args) {
        calculaSubtotalDescuentoIvaYTotal();
        calculaPresupuestoVacio();
        rechazaPorcentajeFueraDeRango();
        rechazaCantidadNoPositiva();
        System.out.println("Pruebas superadas: 4");
    }

    private static void calculaSubtotalDescuentoIvaYTotal() {
        CalculadoraPresupuesto calculadora = new CalculadoraPresupuesto();
        ResumenPresupuesto resultado = calculadora.calcular(Arrays.asList(
                new LineaPresupuesto("Asesoría", new BigDecimal("100.00"), 2),
                new LineaPresupuesto("Material", new BigDecimal("50.00"), 1)
        ), new BigDecimal("10"), new BigDecimal("21"));

        comprobar("250.00", resultado.getSubtotal(), "subtotal");
        comprobar("25.00", resultado.getDescuento(), "descuento");
        comprobar("225.00", resultado.getBaseImponible(), "base imponible");
        comprobar("47.25", resultado.getIva(), "IVA");
        comprobar("272.25", resultado.getTotal(), "total");
    }

    private static void calculaPresupuestoVacio() {
        ResumenPresupuesto resultado = new CalculadoraPresupuesto().calcular(
                Collections.emptyList(), BigDecimal.ZERO, new BigDecimal("21"));
        comprobar("0.00", resultado.getTotal(), "total sin líneas");
    }

    private static void rechazaPorcentajeFueraDeRango() {
        esperarError(() -> new CalculadoraPresupuesto().calcular(
                Collections.emptyList(), new BigDecimal("101"), BigDecimal.ZERO));
    }

    private static void rechazaCantidadNoPositiva() {
        esperarError(() -> new LineaPresupuesto("Servicio", new BigDecimal("10"), 0));
    }

    private static void comprobar(String esperado, BigDecimal real, String campo) {
        if (new BigDecimal(esperado).compareTo(real) != 0) {
            throw new AssertionError(campo + ": se esperaba " + esperado + " y se obtuvo " + real);
        }
    }

    private static void esperarError(Runnable accion) {
        try {
            accion.run();
            throw new AssertionError("Se esperaba IllegalArgumentException.");
        } catch (IllegalArgumentException esperado) {
            // Resultado esperado de esta prueba.
        }
    }
}
