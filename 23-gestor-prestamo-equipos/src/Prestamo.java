import java.time.LocalDate;

/** Préstamo de un equipo a una persona, con estado de devolución. */
public class Prestamo {
    private final int id;
    private final Equipo equipo;
    private final String responsable;
    private final LocalDate fechaInicio;
    private final LocalDate fechaLimite;
    private LocalDate fechaDevolucion;

    Prestamo(int id, Equipo equipo, String responsable, LocalDate fechaInicio, LocalDate fechaLimite) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo es obligatorio.");
        }
        if (responsable == null || responsable.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de quien recibe el equipo es obligatorio.");
        }
        if (fechaInicio == null || fechaLimite == null || fechaLimite.isBefore(fechaInicio)) {
            throw new IllegalArgumentException("La fecha límite no puede ser anterior al inicio.");
        }
        this.id = id;
        this.equipo = equipo;
        this.responsable = responsable.trim();
        this.fechaInicio = fechaInicio;
        this.fechaLimite = fechaLimite;
    }

    public int getId() { return id; }
    public Equipo getEquipo() { return equipo; }
    public String getResponsable() { return responsable; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaLimite() { return fechaLimite; }
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
    public boolean estaActivo() { return fechaDevolucion == null; }

    public boolean estaVencidoEn(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de consulta es obligatoria.");
        }
        return estaActivo() && fecha.isAfter(fechaLimite);
    }

    void registrarDevolucion(LocalDate fecha) {
        if (fecha == null || fecha.isBefore(fechaInicio)) {
            throw new IllegalArgumentException("La fecha de devolución no puede ser anterior al préstamo.");
        }
        if (!estaActivo()) {
            throw new IllegalStateException("Este préstamo ya está cerrado.");
        }
        fechaDevolucion = fecha;
    }
}
