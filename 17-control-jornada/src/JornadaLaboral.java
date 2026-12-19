import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

/** Jornada de una persona en un día; la salida puede quedar pendiente. */
public class JornadaLaboral {
    private final LocalDate fecha;
    private final LocalTime entrada;
    private final LocalTime salida;

    public JornadaLaboral(LocalDate fecha, LocalTime entrada, LocalTime salida) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }
        if (entrada == null) {
            throw new IllegalArgumentException("La hora de entrada es obligatoria.");
        }
        if (salida != null && !salida.isAfter(entrada)) {
            throw new IllegalArgumentException("La salida debe ser posterior a la entrada.");
        }
        this.fecha = fecha;
        this.entrada = entrada;
        this.salida = salida;
    }

    public LocalDate getFecha() { return fecha; }
    public LocalTime getEntrada() { return entrada; }
    public LocalTime getSalida() { return salida; }
    public boolean estaCompleta() { return salida != null; }

    public long getMinutosTrabajados() {
        if (!estaCompleta()) {
            throw new IllegalStateException("La jornada todavía no tiene hora de salida.");
        }
        return Duration.between(entrada, salida).toMinutes();
    }

    public JornadaLaboral conSalida(LocalTime horaSalida) {
        if (estaCompleta()) {
            throw new IllegalStateException("La jornada ya tiene una hora de salida.");
        }
        return new JornadaLaboral(fecha, entrada, horaSalida);
    }
}
