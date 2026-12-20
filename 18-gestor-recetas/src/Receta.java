import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Receta compuesta por ingredientes y cantidades para un número de raciones. */
public class Receta {
    private final int id;
    private final String nombre;
    private final int raciones;
    private final List<Ingrediente> ingredientes;

    public Receta(int id, String nombre, int raciones, List<Ingrediente> ingredientes) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador debe ser mayor que cero.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la receta no puede estar vacío.");
        }
        if (raciones <= 0) {
            throw new IllegalArgumentException("El número de raciones debe ser mayor que cero.");
        }
        if (ingredientes == null || ingredientes.isEmpty()) {
            throw new IllegalArgumentException("La receta debe tener al menos un ingrediente.");
        }
        if (ingredientes.contains(null)) {
            throw new IllegalArgumentException("La lista no puede contener ingredientes nulos.");
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.raciones = raciones;
        this.ingredientes = Collections.unmodifiableList(new ArrayList<>(ingredientes));
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getRaciones() { return raciones; }
    public List<Ingrediente> getIngredientes() { return ingredientes; }

    public List<Ingrediente> ingredientesParaRaciones(int nuevasRaciones) {
        if (nuevasRaciones <= 0) {
            throw new IllegalArgumentException("El número de raciones debe ser mayor que cero.");
        }
        List<Ingrediente> resultado = new ArrayList<>();
        for (Ingrediente ingrediente : ingredientes) {
            resultado.add(ingrediente.escalar(raciones, nuevasRaciones));
        }
        return Collections.unmodifiableList(resultado);
    }
}
