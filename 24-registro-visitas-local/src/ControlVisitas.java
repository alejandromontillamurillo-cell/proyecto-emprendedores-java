import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

/** Administra el historial de visitas de un local. */
public class ControlVisitas {
    private final Map<Integer, Visita> visitas = new LinkedHashMap<>();
    private int siguienteId = 1;

    public Visita registrarEntrada(String nombre, String motivo, LocalDateTime fechaHora) {
        Visita visita = new Visita(siguienteId, nombre, motivo, fechaHora);
        visitas.put(siguienteId, visita);
        siguienteId++;
        return visita;
    }

    public Visita registrarSalida(int id, LocalDateTime fechaHora) {
        Visita visita = visitas.get(id);
        if (visita == null) {
            throw new NoSuchElementException("No existe una visita con ese ID.");
        }
        visita.registrarSalida(fechaHora);
        return visita;
    }

    public List<Visita> listarDentro() {
        List<Visita> resultado = visitas.values().stream()
                .filter(Visita::estaDentro)
                .collect(Collectors.toList());
        return Collections.unmodifiableList(new ArrayList<>(resultado));
    }

    public long contarEntradasEn(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de consulta es obligatoria.");
        }
        return visitas.values().stream()
                .filter(visita -> visita.getFechaHoraEntrada().toLocalDate().equals(fecha))
                .count();
    }

    public int totalVisitas() {
        return visitas.size();
    }
}
