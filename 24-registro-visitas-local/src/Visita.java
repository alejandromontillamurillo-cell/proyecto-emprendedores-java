import java.time.Duration;
import java.time.LocalDateTime;

/** Registro de entrada y, cuando corresponda, salida de una visita. */
public class Visita {
    private final int id;
    private final String nombreVisitante;
    private final String motivo;
    private final LocalDateTime fechaHoraEntrada;
    private LocalDateTime fechaHoraSalida;

    Visita(int id, String nombreVisitante, String motivo, LocalDateTime fechaHoraEntrada) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID de visita debe ser positivo.");
        }
        if (nombreVisitante == null || nombreVisitante.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del visitante es obligatorio.");
        }
        if (motivo == null || motivo.trim().isEmpty()) {
            throw new IllegalArgumentException("El motivo de la visita es obligatorio.");
        }
        if (fechaHoraEntrada == null) {
            throw new IllegalArgumentException("La fecha y hora de entrada son obligatorias.");
        }
        this.id = id;
        this.nombreVisitante = nombreVisitante.trim();
        this.motivo = motivo.trim();
        this.fechaHoraEntrada = fechaHoraEntrada;
    }

    public int getId() { return id; }
    public String getNombreVisitante() { return nombreVisitante; }
    public String getMotivo() { return motivo; }
    public LocalDateTime getFechaHoraEntrada() { return fechaHoraEntrada; }
    public LocalDateTime getFechaHoraSalida() { return fechaHoraSalida; }
    public boolean estaDentro() { return fechaHoraSalida == null; }

    public Duration getDuracion() {
        if (estaDentro()) {
            throw new IllegalStateException("La visita sigue abierta; no hay duración final.");
        }
        return Duration.between(fechaHoraEntrada, fechaHoraSalida);
    }

    void registrarSalida(LocalDateTime fechaHora) {
        if (!estaDentro()) {
            throw new IllegalStateException("La visita ya tiene registrada una salida.");
        }
        if (fechaHora == null || fechaHora.isBefore(fechaHoraEntrada)) {
            throw new IllegalArgumentException("La salida no puede ser anterior a la entrada.");
        }
        fechaHoraSalida = fechaHora;
    }
}
