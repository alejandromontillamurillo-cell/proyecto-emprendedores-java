import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Equipo del negocio con periodicidad de revisión preventiva. */
public class Equipo {
    private final String nombre;
    private final LocalDate ultimaRevision;
    private final int periodicidadDias;

    public Equipo(String nombre, LocalDate ultimaRevision, int periodicidadDias) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del equipo no puede estar vacío.");
        }
        if (ultimaRevision == null) {
            throw new IllegalArgumentException("La fecha de última revisión es obligatoria.");
        }
        if (periodicidadDias <= 0) {
            throw new IllegalArgumentException("La periodicidad debe ser mayor que cero.");
        }
        this.nombre = nombre.trim();
        this.ultimaRevision = ultimaRevision;
        this.periodicidadDias = periodicidadDias;
    }

    public String getNombre() { return nombre; }
    public LocalDate getUltimaRevision() { return ultimaRevision; }
    public int getPeriodicidadDias() { return periodicidadDias; }

    public LocalDate getProximaRevision() {
        return ultimaRevision.plusDays(periodicidadDias);
    }

    public EstadoRevision getEstado(LocalDate fechaReferencia) {
        if (getProximaRevision().isBefore(fechaReferencia)) {
            return EstadoRevision.ATRASADA;
        }
        if (!getProximaRevision().isAfter(fechaReferencia.plusDays(7))) {
            return EstadoRevision.PROXIMA;
        }
        return EstadoRevision.AL_DIA;
    }

    public long diasHastaRevision(LocalDate fechaReferencia) {
        return ChronoUnit.DAYS.between(fechaReferencia, getProximaRevision());
    }
}
