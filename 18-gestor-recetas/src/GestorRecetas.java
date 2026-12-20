import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

/** Administra recetas y ofrece búsquedas por ingrediente. */
public class GestorRecetas {
    private final List<Receta> recetas = new ArrayList<>();
    private int siguienteId = 1;

    public Receta agregar(String nombre, int raciones, List<Ingrediente> ingredientes) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la receta no puede estar vacío.");
        }
        String nombreNormalizado = nombre.trim();
        boolean duplicada = recetas.stream().anyMatch(receta ->
                receta.getNombre().equalsIgnoreCase(nombreNormalizado));
        if (duplicada) {
            throw new IllegalArgumentException("Ya existe una receta con ese nombre.");
        }
        Receta receta = new Receta(siguienteId, nombreNormalizado, raciones, ingredientes);
        recetas.add(receta);
        siguienteId++;
        return receta;
    }

    public List<Receta> listar() {
        return recetas.stream()
                .sorted(Comparator.comparing(Receta::getNombre, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public Optional<Receta> buscarPorId(int id) {
        return recetas.stream().filter(receta -> receta.getId() == id).findFirst();
    }

    public List<Receta> buscarPorIngrediente(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Escribe un ingrediente para buscar.");
        }
        String consulta = texto.trim().toLowerCase(Locale.ROOT);
        return listar().stream()
                .filter(receta -> receta.getIngredientes().stream().anyMatch(ingrediente ->
                        ingrediente.getNombre().toLowerCase(Locale.ROOT).contains(consulta)))
                .collect(Collectors.toList());
    }
}
