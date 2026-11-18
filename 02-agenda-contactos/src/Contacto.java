/** Representa una persona guardada en la agenda. */
public class Contacto {
    private final String nombre;
    private final String telefono;
    private final String correo;

    public Contacto(String nombre, String telefono, String correo) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Teléfono: " + telefono + " | Correo: " + correo;
    }
}
