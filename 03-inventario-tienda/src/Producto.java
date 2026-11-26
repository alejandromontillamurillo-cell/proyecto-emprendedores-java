import java.math.BigDecimal;

/** Representa un producto con precio unitario y stock disponible. */
public class Producto {
    private final String nombre;
    private final BigDecimal precio;
    private int stock;

    public Producto(String nombre, BigDecimal precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Precio: " + precio.toPlainString()
                + " | Stock: " + stock;
    }
}
