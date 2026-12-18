import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

/** Administra la colección de hábitos durante la ejecución del programa. */
public class GestorHabitos {
    private final List<Habito> habitos = new ArrayList<>();
    private int siguienteId = 1;

    public Habito crear(String nombre, String descripcion) {
        Habito habito = new Habito(siguienteId, nombre, descripcion);
        habitos.add(habito);
        siguienteId++;
        return habito;
    }

    public List<Habito> listar() {
        return habitos.stream()
                .sorted(Comparator.comparing(Habito::getNombre, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public Optional<Habito> buscarPorId(int id) {
        return habitos.stream().filter(habito -> habito.getId() == id).findFirst();
    }

    public void marcarCompletado(int id, LocalDate fecha) {
        Habito habito = buscarPorId(id)
                .orElseThrow(() -> new NoSuchElementException("No existe el hábito " + id + "."));
        habito.marcarCompletado(fecha);
    }
}
