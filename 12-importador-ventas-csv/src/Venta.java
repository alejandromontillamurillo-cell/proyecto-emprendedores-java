import java.math.BigDecimal;

/** Una venta leída de un archivo de importación. */
public class Venta {
    private final String producto;
    private final int cantidad;
    private final BigDecimal precioUnitario;

    public Venta(String producto, int cantidad, BigDecimal precioUnitario) {
        if (producto == null || producto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto está vacío.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        if (precioUnitario == null || precioUnitario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
        this.producto = producto.trim();
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }

    public BigDecimal getImporte() {
        return precioUnitario.multiply(BigDecimal.valueOf(cantidad));
    }
}
