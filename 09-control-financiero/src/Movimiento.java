import java.math.BigDecimal;

/** Representa un ingreso o gasto del negocio. */
public class Movimiento {
    private final TipoMovimiento tipo;
    private final String descripcion;
    private final String categoria;
    private final BigDecimal importe;

    public Movimiento(TipoMovimiento tipo, String descripcion, String categoria, BigDecimal importe) {
        if (tipo == null || descripcion == null || categoria == null || importe == null) {
            throw new IllegalArgumentException("Los datos del movimiento no pueden ser nulos.");
        }
        if (descripcion.trim().isEmpty() || categoria.trim().isEmpty()
                || importe.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Descripción, categoría e importe deben ser válidos.");
        }
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.importe = importe;
    }

    public TipoMovimiento getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    @Override
    public String toString() {
        return tipo + " | " + categoria + " | " + descripcion + " | " + importe.toPlainString();
    }
}
