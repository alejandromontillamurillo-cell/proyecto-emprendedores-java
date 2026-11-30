import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Representa una cita reservada por un cliente. */
public class Cita {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm")
            .withResolverStyle(ResolverStyle.STRICT);

    private final int id;
    private final String cliente;
    private final String motivo;
    private final LocalDateTime fechaHora;

    public Cita(int id, String cliente, String motivo, LocalDateTime fechaHora) {
        this.id = id;
        this.cliente = cliente;
        this.motivo = motivo;
        this.fechaHora = fechaHora;
    }

    public int getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public String getMotivo() {
        return motivo;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    @Override
    public String toString() {
        return "ID " + id + " | " + fechaHora.format(FORMATO) + " | " + cliente + " | " + motivo;
    }
}
import java.time.format.ResolverStyle;
