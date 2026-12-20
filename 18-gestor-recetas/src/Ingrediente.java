import java.math.BigDecimal;
import java.math.RoundingMode;

/** Ingrediente medido para una receta. */
public class Ingrediente {
    private final String nombre;
    private final BigDecimal cantidad;
    private final String unidad;

    public Ingrediente(String nombre, BigDecimal cantidad, String unidad) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del ingrediente no puede estar vacío.");
        }
        if (cantidad == null || cantidad.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        if (unidad == null || unidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La unidad de medida es obligatoria.");
        }
        this.nombre = nombre.trim();
        this.cantidad = cantidad;
        this.unidad = unidad.trim();
    }

    public String getNombre() { return nombre; }
    public BigDecimal getCantidad() { return cantidad; }
    public String getUnidad() { return unidad; }

    public Ingrediente escalar(int racionesOrigen, int racionesDestino) {
        if (racionesOrigen <= 0 || racionesDestino <= 0) {
            throw new IllegalArgumentException("El número de raciones debe ser mayor que cero.");
        }
        BigDecimal resultado = cantidad.multiply(BigDecimal.valueOf(racionesDestino))
                .divide(BigDecimal.valueOf(racionesOrigen), 3, RoundingMode.HALF_UP)
                .stripTrailingZeros();
        return new Ingrediente(nombre, resultado, unidad);
    }
}
