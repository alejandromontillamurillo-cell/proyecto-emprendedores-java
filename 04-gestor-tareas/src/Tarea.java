/** Representa una tarea pendiente o completada. */
public class Tarea {
    private final int id;
    private final String descripcion;
    private boolean completada;

    public Tarea(int id, String descripcion, boolean completada) {
        this.id = id;
        this.descripcion = descripcion;
        this.completada = completada;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void marcarCompletada() {
        completada = true;
    }

    @Override
    public String toString() {
        String estado = completada ? "COMPLETADA" : "PENDIENTE";
        return "ID " + id + " | " + estado + " | " + descripcion;
    }
}
