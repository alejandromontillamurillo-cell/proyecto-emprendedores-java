import java.time.LocalDateTime;

/** Representa a una persona que espera ser atendida. */
public class Turno {
    private final int id;
    private final String nombreCliente;
    private final String motivo;
    private final LocalDateTime fechaRegistro;

    public Turno(int id, String nombreCliente, String motivo, LocalDateTime fechaRegistro) {
        if (id <= 0) {
            throw new IllegalArgumentException("El número de turno debe ser positivo.");
        }
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        if (motivo == null || motivo.trim().isEmpty()) {
            throw new IllegalArgumentException("El motivo de la visita es obligatorio.");
        }
        if (fechaRegistro == null) {
            throw new IllegalArgumentException("La fecha de registro es obligatoria.");
        }
        this.id = id;
        this.nombreCliente = nombreCliente.trim();
        this.motivo = motivo.trim();
        this.fechaRegistro = fechaRegistro;
    }

    public int getId() { return id; }
    public String getNombreCliente() { return nombreCliente; }
    public String getMotivo() { return motivo; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
}
