/** Datos básicos de un proveedor del negocio. */
public class Proveedor {
    private final String nombre;
    private final String categoria;
    private final String correo;

    public Proveedor(String nombre, String categoria, String correo) {
        this.nombre = validarCampo("nombre", nombre);
        this.categoria = validarCampo("categoría", categoria);
        this.correo = validarCorreo(correo);
    }

    private static String validarCampo(String etiqueta, String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El " + etiqueta + " no puede estar vacío.");
        }
        String limpio = valor.trim();
        if (limpio.contains(";") || limpio.contains("\n") || limpio.contains("\r")) {
            throw new IllegalArgumentException("El " + etiqueta + " no puede contener punto y coma ni saltos de línea.");
        }
        return limpio;
    }

    private static String validarCorreo(String valor) {
        String correoLimpio = validarCampo("correo", valor);
        int arroba = correoLimpio.indexOf('@');
        if (arroba <= 0 || arroba != correoLimpio.lastIndexOf('@')
                || correoLimpio.indexOf('.', arroba) < arroba + 2
                || correoLimpio.endsWith(".")) {
            throw new IllegalArgumentException("Introduce un correo válido, por ejemplo contacto@empresa.es.");
        }
        return correoLimpio;
    }

    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public String getCorreo() { return correo; }

    @Override
    public String toString() {
        return nombre + " | " + categoria + " | " + correo;
    }
}
