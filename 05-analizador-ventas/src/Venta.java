import java.math.BigDecimal;

/** Representa una operación de venta de un único producto. */
public class Venta {
    private final String producto;
    private final int cantidad;
    private final BigDecimal precioUnitario;

    public Venta(String producto, int cantidad, BigDecimal precioUnitario) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal getImporte() {
        return precioUnitario.multiply(BigDecimal.valueOf(cantidad));
    }

    @Override
    public String toString() {
        return producto + " | " + cantidad + " x " + precioUnitario.toPlainString()
                + " = " + getImporte().toPlainString();
    }
}
