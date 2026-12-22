import java.math.BigDecimal;
import java.time.LocalDate;

/** Lectura acumulada de un contador de energía en una fecha determinada. */
public class LecturaContador {
    private final LocalDate fecha;
    private final BigDecimal kilovatiosHoraAcumulados;

    public LecturaContador(LocalDate fecha, BigDecimal kilovatiosHoraAcumulados) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de lectura es obligatoria.");
        }
        if (kilovatiosHoraAcumulados == null
                || kilovatiosHoraAcumulados.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("La lectura no puede ser negativa.");
        }
        this.fecha = fecha;
        this.kilovatiosHoraAcumulados = kilovatiosHoraAcumulados;
    }

    public LocalDate getFecha() { return fecha; }
    public BigDecimal getKilovatiosHoraAcumulados() { return kilovatiosHoraAcumulados; }
}
