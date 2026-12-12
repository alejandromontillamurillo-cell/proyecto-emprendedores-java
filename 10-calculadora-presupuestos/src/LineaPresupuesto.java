import java.math.BigDecimal;

/** Una línea de un presupuesto: concepto, precio unitario y cantidad. */
public class LineaPresupuesto {
    private final String concepto;
    private final BigDecimal precioUnitario;
    private final int cantidad;

    public LineaPresupuesto(String concepto, BigDecimal precioUnitario, int cantidad) {
        if (concepto == null || concepto.trim().isEmpty()) {
            throw new IllegalArgumentException("El concepto no puede estar vacío.");
        }
        if (precioUnitario == null || precioUnitario.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo ni nulo.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        this.concepto = concepto.trim();
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
    }

    public String getConcepto() {
        return concepto;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal getImporte() {
        return precioUnitario.multiply(BigDecimal.valueOf(cantidad));
    }
}
