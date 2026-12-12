import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/** Contiene las reglas de negocio para calcular un presupuesto. */
public class CalculadoraPresupuesto {
    private static final int ESCALA_MONETARIA = 2;
    private static final BigDecimal CIEN = new BigDecimal("100");

    public ResumenPresupuesto calcular(List<LineaPresupuesto> lineas,
                                       BigDecimal porcentajeDescuento,
                                       BigDecimal porcentajeIva) {
        if (lineas == null || porcentajeDescuento == null || porcentajeIva == null) {
            throw new IllegalArgumentException("Los datos del cálculo no pueden ser nulos.");
        }
        validarPorcentaje("descuento", porcentajeDescuento);
        validarPorcentaje("IVA", porcentajeIva);

        BigDecimal subtotal = lineas.stream()
                .map(LineaPresupuesto::getImporte)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(ESCALA_MONETARIA, RoundingMode.HALF_UP);
        BigDecimal descuento = porcentaje(subtotal, porcentajeDescuento);
        BigDecimal baseImponible = subtotal.subtract(descuento);
        BigDecimal iva = porcentaje(baseImponible, porcentajeIva);
        BigDecimal total = baseImponible.add(iva).setScale(ESCALA_MONETARIA, RoundingMode.HALF_UP);

        return new ResumenPresupuesto(subtotal, descuento, baseImponible, iva, total);
    }

    private BigDecimal porcentaje(BigDecimal importe, BigDecimal porcentaje) {
        return importe.multiply(porcentaje)
                .divide(CIEN, ESCALA_MONETARIA, RoundingMode.HALF_UP);
    }

    private void validarPorcentaje(String nombre, BigDecimal porcentaje) {
        if (porcentaje.compareTo(BigDecimal.ZERO) < 0 || porcentaje.compareTo(CIEN) > 0) {
            throw new IllegalArgumentException("El porcentaje de " + nombre + " debe estar entre 0 y 100.");
        }
    }
}
