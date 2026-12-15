import java.math.BigDecimal;

/** Producto que se mostrará en el catálogo generado. */
public class ProductoCatalogo {
    private final String nombre;
    private final String categoria;
    private final String descripcion;
    private final BigDecimal precio;

    public ProductoCatalogo(String nombre, String categoria, String descripcion, BigDecimal precio) {
        this.nombre = validarTexto("nombre", nombre);
        this.categoria = validarTexto("categoría", categoria);
        this.descripcion = validarTexto("descripción", descripcion);
        if (precio == null || precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
        this.precio = precio;
    }

    private static String validarTexto(String campo, String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("La " + campo + " no puede estar vacía.");
        }
        return valor.trim();
    }

    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public String getDescripcion() { return descripcion; }
    public BigDecimal getPrecio() { return precio; }
}
