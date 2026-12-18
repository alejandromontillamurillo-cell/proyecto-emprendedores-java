import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.NavigableSet;
import java.util.TreeSet;

/** Hábito que conserva las fechas en que se marcó como realizado. */
public class Habito {
    private final int id;
    private final String nombre;
    private final String descripcion;
    private final NavigableSet<LocalDate> fechasCompletadas = new TreeSet<>();

    public Habito(int id, String nombre, String descripcion) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador debe ser mayor que cero.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.descripcion = descripcion.trim();
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }

    public boolean marcarCompletado(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }
        return fechasCompletadas.add(fecha);
    }

    public boolean estaCompletado(LocalDate fecha) {
        return fechasCompletadas.contains(fecha);
    }

    public int contarUltimosSieteDias(LocalDate fechaReferencia) {
        if (fechaReferencia == null) {
            throw new IllegalArgumentException("La fecha de referencia es obligatoria.");
        }
        LocalDate inicio = fechaReferencia.minusDays(6);
        return fechasCompletadas.subSet(inicio, true, fechaReferencia, true).size();
    }

    /** Cuenta la racha que termina en fechaReferencia, contando solo días naturales. */
    public int rachaActual(LocalDate fechaReferencia) {
        if (fechaReferencia == null) {
            throw new IllegalArgumentException("La fecha de referencia es obligatoria.");
        }
        LocalDate dia = fechasCompletadas.contains(fechaReferencia)
                ? fechaReferencia : fechaReferencia.minusDays(1);
        int racha = 0;
        while (fechasCompletadas.contains(dia)) {
            racha++;
            dia = dia.minusDays(1);
        }
        return racha;
    }

    public LocalDate getUltimaFechaCompletada() {
        return fechasCompletadas.isEmpty() ? null : fechasCompletadas.last();
    }

    public NavigableSet<LocalDate> getFechasCompletadas() {
        return Collections.unmodifiableNavigableSet(fechasCompletadas);
    }

    public DayOfWeek getDiaSemana(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }
        return fecha.getDayOfWeek();
    }
}
