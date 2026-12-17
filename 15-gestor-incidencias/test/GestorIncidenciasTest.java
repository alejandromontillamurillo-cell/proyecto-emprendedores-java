import java.util.List;

/** Pruebas ejecutables con Java estándar, sin dependencias externas. */
public class GestorIncidenciasTest {
    public static void main(String[] args) {
        registraConEstadoInicialAbierto();
        permiteTransicionSecuencial();
        rechazaTransicionesNoPermitidas();
        validaLosCamposObligatorios();
        ordenaYFiltraIncidenciasPendientes();
        System.out.println("Pruebas superadas: 5");
    }

    private static void registraConEstadoInicialAbierto() {
        GestorIncidencias gestor = new GestorIncidencias();
        Incidencia incidencia = gestor.registrar("No carga el informe", "Error al abrir el informe.", Prioridad.ALTA);
        comprobar(1 == incidencia.getId(), "El primer identificador debe ser 1.");
        comprobar(incidencia.getEstado() == EstadoIncidencia.ABIERTA, "El estado inicial debe ser ABIERTA.");
        comprobar("No carga el informe".equals(incidencia.getTitulo()), "Debe conservar el título.");
    }

    private static void permiteTransicionSecuencial() {
        Incidencia incidencia = new Incidencia(1, "Impresora", "No imprime", Prioridad.MEDIA);
        incidencia.cambiarEstado(EstadoIncidencia.EN_PROGRESO);
        comprobar(incidencia.getEstado() == EstadoIncidencia.EN_PROGRESO, "Debe pasar a EN_PROGRESO.");
        incidencia.cambiarEstado(EstadoIncidencia.RESUELTA);
        comprobar(incidencia.getEstado() == EstadoIncidencia.RESUELTA, "Debe pasar a RESUELTA.");
    }

    private static void rechazaTransicionesNoPermitidas() {
        Incidencia incidencia = new Incidencia(1, "Impresora", "No imprime", Prioridad.MEDIA);
        esperarError(() -> incidencia.cambiarEstado(EstadoIncidencia.RESUELTA));
        incidencia.cambiarEstado(EstadoIncidencia.EN_PROGRESO);
        incidencia.cambiarEstado(EstadoIncidencia.RESUELTA);
        esperarError(() -> incidencia.cambiarEstado(EstadoIncidencia.ABIERTA));
    }

    private static void validaLosCamposObligatorios() {
        esperarError(() -> new Incidencia(1, " ", "Descripción", Prioridad.BAJA));
        esperarError(() -> new Incidencia(1, "Título", " ", Prioridad.BAJA));
        esperarError(() -> new Incidencia(1, "Título", "Descripción", null));
    }

    private static void ordenaYFiltraIncidenciasPendientes() {
        GestorIncidencias gestor = new GestorIncidencias();
        gestor.registrar("Consulta", "Pregunta de uso", Prioridad.BAJA);
        Incidencia urgente = gestor.registrar("Servicio detenido", "La aplicación no responde.", Prioridad.ALTA);
        gestor.cambiarEstado(urgente.getId(), EstadoIncidencia.EN_PROGRESO);
        gestor.cambiarEstado(urgente.getId(), EstadoIncidencia.RESUELTA);

        List<Incidencia> todas = gestor.listarTodas();
        comprobar(todas.get(0).getPrioridad() == Prioridad.ALTA, "La prioridad alta debe aparecer primero.");
        comprobar(gestor.listarPendientes().size() == 1, "Solo debe quedar una incidencia pendiente.");
        comprobar(gestor.buscarPorId(1).isPresent(), "Debe encontrar el identificador existente.");
        comprobar(!gestor.buscarPorId(99).isPresent(), "No debe encontrar un identificador inexistente.");
    }

    private static void esperarError(Runnable accion) {
        try {
            accion.run();
            throw new AssertionError("Se esperaba una excepción.");
        } catch (IllegalArgumentException | IllegalStateException esperado) {
            // Resultado esperado de la prueba.
        }
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }
}
