import java.time.LocalDate;

/** Registro inmutable de un día en que se completó un hábito. */
public class ValidacionHabito {
    private final LocalDate fecha;

    public ValidacionHabito(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de cumplimiento es obligatoria.");
        }
        this.fecha = fecha;
    }

    public LocalDate getFecha() {
        return fecha;
    }
}
