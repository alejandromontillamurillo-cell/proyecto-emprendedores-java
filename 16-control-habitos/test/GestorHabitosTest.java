import java.time.LocalDate;

/** Pruebas ejecutables con Java estándar, sin dependencias externas. */
public class GestorHabitosTest {
    public static void main(String[] args) {
        noDuplicaElRegistroDeUnMismoDia();
        cuentaCumplimientosEnVentanaDeSieteDias();
        calculaRachaQueTerminaHoyOAyer();
        validaDatosDelHabito();
        asignaIdsConsecutivosYBusca();
        System.out.println("Pruebas superadas: 5");
    }

    private static void noDuplicaElRegistroDeUnMismoDia() {
        Habito habito = new Habito(1, "Leer", "Leer un capítulo");
        LocalDate fecha = LocalDate.of(2026, 12, 18);
        comprobar(habito.marcarCompletado(fecha), "La primera marca debe añadirse.");
        comprobar(!habito.marcarCompletado(fecha), "La fecha repetida no debe añadirse.");
        comprobar(habito.getFechasCompletadas().size() == 1, "Solo debe existir una fecha.");
    }

    private static void cuentaCumplimientosEnVentanaDeSieteDias() {
        Habito habito = new Habito(1, "Caminar", "Paseo diario");
        LocalDate hoy = LocalDate.of(2026, 12, 18);
        habito.marcarCompletado(hoy.minusDays(7)); // Fuera del intervalo inclusivo.
        habito.marcarCompletado(hoy.minusDays(6));
        habito.marcarCompletado(hoy.minusDays(2));
        habito.marcarCompletado(hoy);
        comprobar(habito.contarUltimosSieteDias(hoy) == 3, "Debe contar desde hoy hasta seis días atrás.");
    }

    private static void calculaRachaQueTerminaHoyOAyer() {
        Habito habito = new Habito(1, "Estirar", "Rutina breve");
        LocalDate hoy = LocalDate.of(2026, 12, 18);
        habito.marcarCompletado(hoy.minusDays(2));
        habito.marcarCompletado(hoy.minusDays(1));
        comprobar(habito.rachaActual(hoy) == 2, "Sin marca de hoy, la racha debe terminar ayer.");
        habito.marcarCompletado(hoy);
        comprobar(habito.rachaActual(hoy) == 3, "Con marca de hoy, la racha debe incluir hoy.");
        comprobar(habito.rachaActual(hoy.plusDays(1)) == 3, "Mañana, la racha sigue hasta hoy.");
    }

    private static void validaDatosDelHabito() {
        esperarError(() -> new Habito(0, "Leer", "Descripción"));
        esperarError(() -> new Habito(1, " ", "Descripción"));
        esperarError(() -> new Habito(1, "Leer", " "));
        esperarError(() -> new ValidacionHabito(null));
    }

    private static void asignaIdsConsecutivosYBusca() {
        GestorHabitos gestor = new GestorHabitos();
        Habito primero = gestor.crear("Leer", "Leer a diario");
        Habito segundo = gestor.crear("Caminar", "Salir a pasear");
        comprobar(primero.getId() == 1 && segundo.getId() == 2, "Los IDs deben ser consecutivos.");
        comprobar(gestor.buscarPorId(2).isPresent(), "Debe encontrar un ID existente.");
        comprobar(!gestor.buscarPorId(3).isPresent(), "No debe encontrar un ID inexistente.");
    }

    private static void esperarError(Runnable accion) {
        try {
            accion.run();
            throw new AssertionError("Se esperaba IllegalArgumentException.");
        } catch (IllegalArgumentException esperado) {
            // Resultado esperado de la prueba.
        }
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }
}
