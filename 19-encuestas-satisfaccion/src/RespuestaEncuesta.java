import java.time.LocalDate;

/** Respuesta individual a una encuesta de satisfacción. */
public class RespuestaEncuesta {
    private final int id;
    private final int valoracion;
    private final String comentario;
    private final LocalDate fecha;

    public RespuestaEncuesta(int id, int valoracion, String comentario, LocalDate fecha) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador debe ser mayor que cero.");
        }
        if (valoracion < 1 || valoracion > 5) {
            throw new IllegalArgumentException("La valoración debe estar entre 1 y 5.");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }
        this.id = id;
        this.valoracion = valoracion;
        this.comentario = comentario == null ? "" : comentario.trim();
        this.fecha = fecha;
    }

    public int getId() { return id; }
    public int getValoracion() { return valoracion; }
    public String getComentario() { return comentario; }
    public LocalDate getFecha() { return fecha; }
}
