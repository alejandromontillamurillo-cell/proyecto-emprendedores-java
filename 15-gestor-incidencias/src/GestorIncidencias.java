import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

/** Administra incidencias en memoria y ofrece consultas básicas. */
public class GestorIncidencias {
    private final List<Incidencia> incidencias = new ArrayList<>();
    private int siguienteId = 1;

    public Incidencia registrar(String titulo, String descripcion, Prioridad prioridad) {
        Incidencia incidencia = new Incidencia(siguienteId, titulo, descripcion, prioridad);
        incidencias.add(incidencia);
        siguienteId++;
        return incidencia;
    }

    /** Devuelve una copia ordenada por prioridad (alta primero) e identificador. */
    public List<Incidencia> listarTodas() {
        return incidencias.stream()
                .sorted(Comparator.comparing(Incidencia::getPrioridad).reversed()
                        .thenComparingInt(Incidencia::getId))
                .collect(Collectors.toList());
    }

    public List<Incidencia> listarPendientes() {
        return listarTodas().stream()
                .filter(incidencia -> incidencia.getEstado() != EstadoIncidencia.RESUELTA)
                .collect(Collectors.toList());
    }

    public Optional<Incidencia> buscarPorId(int id) {
        return incidencias.stream()
                .filter(incidencia -> incidencia.getId() == id)
                .findFirst();
    }

    public void cambiarEstado(int id, EstadoIncidencia nuevoEstado) {
        Incidencia incidencia = buscarPorId(id)
                .orElseThrow(() -> new NoSuchElementException("No existe la incidencia " + id + "."));
        incidencia.cambiarEstado(nuevoEstado);
    }
}
