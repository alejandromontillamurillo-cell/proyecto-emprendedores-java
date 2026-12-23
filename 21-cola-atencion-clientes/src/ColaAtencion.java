import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Queue;

/** Gestiona los turnos pendientes de un pequeño negocio en orden de llegada. */
public class ColaAtencion {
    private final Queue<Turno> pendientes = new ArrayDeque<>();
    private int siguienteId = 1;

    public Turno registrar(String nombreCliente, String motivo) {
        Turno turno = new Turno(siguienteId, nombreCliente, motivo, LocalDateTime.now());
        pendientes.add(turno);
        siguienteId++;
        return turno;
    }

    public Optional<Turno> llamarSiguiente() {
        return Optional.ofNullable(pendientes.poll());
    }

    /** Devuelve una instantánea inmodificable en orden FIFO. */
    public List<Turno> listarPendientes() {
        return Collections.unmodifiableList(new ArrayList<>(pendientes));
    }

    public int cantidadPendiente() {
        return pendientes.size();
    }
}
