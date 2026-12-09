import java.math.BigDecimal;

/** Representa un pedido de cliente y su estado dentro del negocio. */
public class Pedido {
    private final int id;
    private final String cliente;
    private final String descripcion;
    private final BigDecimal importe;
    private EstadoPedido estado;

    public Pedido(int id, String cliente, String descripcion, BigDecimal importe) {
        this.id = id;
        this.cliente = cliente;
        this.descripcion = descripcion;
        this.importe = importe;
        this.estado = EstadoPedido.PENDIENTE;
    }

    public int getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void cambiarEstado(EstadoPedido nuevoEstado) {
        if (nuevoEstado == null) {
            throw new IllegalArgumentException("El nuevo estado no puede ser nulo.");
        }
        if (!estado.permite(nuevoEstado)) {
            throw new IllegalStateException("No se permite pasar de " + estado + " a " + nuevoEstado + ".");
        }
        estado = nuevoEstado;
    }

    @Override
    public String toString() {
        return "ID " + id + " | " + cliente + " | " + descripcion + " | "
                + importe.toPlainString() + " | " + estado;
    }
}
