import java.time.LocalDateTime;

/** Incidencia comunicada por un cliente o miembro del equipo. */
public class Incidencia {
    private final int id;
    private final String titulo;
    private final String descripcion;
    private final Prioridad prioridad;
    private final LocalDateTime fechaCreacion;
    private EstadoIncidencia estado;

    public Incidencia(int id, String titulo, String descripcion, Prioridad prioridad) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador debe ser mayor que cero.");
        }
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
        if (prioridad == null) {
            throw new IllegalArgumentException("La prioridad es obligatoria.");
        }
        this.id = id;
        this.titulo = titulo.trim();
        this.descripcion = descripcion.trim();
        this.prioridad = prioridad;
        this.fechaCreacion = LocalDateTime.now();
        this.estado = EstadoIncidencia.ABIERTA;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public Prioridad getPrioridad() { return prioridad; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public EstadoIncidencia getEstado() { return estado; }

    /** Aplica únicamente los pasos válidos del flujo de atención. */
    public void cambiarEstado(EstadoIncidencia nuevoEstado) {
        if (nuevoEstado == null) {
            throw new IllegalArgumentException("El nuevo estado es obligatorio.");
        }

        boolean transicionPermitida = estado == EstadoIncidencia.ABIERTA
                && nuevoEstado == EstadoIncidencia.EN_PROGRESO
                || estado == EstadoIncidencia.EN_PROGRESO
                && nuevoEstado == EstadoIncidencia.RESUELTA;
        if (!transicionPermitida) {
            throw new IllegalStateException("No se puede cambiar de " + estado + " a " + nuevoEstado + ".");
        }
        estado = nuevoEstado;
    }
}
