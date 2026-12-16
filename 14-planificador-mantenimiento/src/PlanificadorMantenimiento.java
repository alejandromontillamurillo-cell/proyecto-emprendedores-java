import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/** Administra equipos y produce agendas ordenadas de mantenimiento. */
public class PlanificadorMantenimiento {
    private final List<Equipo> equipos = new ArrayList<>();

    public void agregar(Equipo equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no puede ser nulo.");
        }
        equipos.add(equipo);
    }

    public List<Equipo> obtenerAgendaOrdenada() {
        return equipos.stream()
                .sorted(Comparator.comparing(Equipo::getProximaRevision)
                        .thenComparing(Equipo::getNombre, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<Equipo> obtenerRevisionesPendientes(LocalDate fechaReferencia) {
        return obtenerAgendaOrdenada().stream()
                .filter(equipo -> equipo.getEstado(fechaReferencia) != EstadoRevision.AL_DIA)
                .collect(Collectors.toList());
    }

    public boolean estaVacio() {
        return equipos.isEmpty();
    }
}
