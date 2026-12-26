import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/** Pruebas ejecutables con Java estándar, sin dependencias externas. */
public class ControlVisitasTest {
    public static void main(String[] args) {
        registraYListaVisitantesDentro();
        calculaDuracionTrasLaSalida();
        validaElOrdenEntradaSalida();
        cuentaEntradasPorDia();
        System.out.println("Pruebas superadas: 4");
    }

    private static void registraYListaVisitantesDentro() {
        ControlVisitas control = new ControlVisitas();
        Visita primera = control.registrarEntrada("Ana", "Reunión", instante(9, 0));
        Visita segunda = control.registrarEntrada("Luis", "Entrega", instante(9, 15));
        List<Visita> presentes = control.listarDentro();
        comprobar(primera.getId() == 1 && segunda.getId() == 2,
                "Los IDs deben asignarse consecutivamente.");
        comprobar(presentes.size() == 2, "Ambas visitas abiertas deben aparecer.");
        esperarError(UnsupportedOperationException.class, presentes::clear);
        esperarError(IllegalArgumentException.class,
                () -> control.registrarEntrada(" ", "Reunión", instante(10, 0)));
        comprobar(control.totalVisitas() == 2, "Un visitante inválido no debe registrarse.");
    }

    private static void calculaDuracionTrasLaSalida() {
        ControlVisitas control = new ControlVisitas();
        Visita visita = control.registrarEntrada("Ana", "Reunión", instante(9, 0));
        esperarError(IllegalStateException.class, visita::getDuracion);
        control.registrarSalida(visita.getId(), instante(10, 30));
        comprobar(visita.getDuracion().equals(Duration.ofMinutes(90)),
                "La duración de la visita debe ser de 90 minutos.");
        comprobar(control.listarDentro().isEmpty(), "Una visita cerrada ya no debe aparecer dentro.");
        esperarError(IllegalStateException.class,
                () -> control.registrarSalida(visita.getId(), instante(10, 31)));
    }

    private static void validaElOrdenEntradaSalida() {
        ControlVisitas control = new ControlVisitas();
        Visita visita = control.registrarEntrada("Marta", "Consulta", instante(11, 0));
        esperarError(IllegalArgumentException.class,
                () -> control.registrarSalida(visita.getId(), instante(10, 59)));
        comprobar(visita.estaDentro(), "Una salida anterior no debe cerrar la visita.");
        esperarError(java.util.NoSuchElementException.class,
                () -> control.registrarSalida(999, instante(11, 30)));
    }

    private static void cuentaEntradasPorDia() {
        ControlVisitas control = new ControlVisitas();
        control.registrarEntrada("Ana", "Reunión", LocalDateTime.of(2026, 12, 26, 9, 0));
        control.registrarEntrada("Luis", "Entrega", LocalDateTime.of(2026, 12, 26, 15, 0));
        control.registrarEntrada("Eva", "Consulta", LocalDateTime.of(2026, 12, 25, 16, 0));
        comprobar(control.contarEntradasEn(LocalDate.of(2026, 12, 26)) == 2,
                "El conteo diario debe incluir solo las entradas de esa fecha.");
        comprobar(control.contarEntradasEn(LocalDate.of(2026, 12, 24)) == 0,
                "Una fecha sin visitas debe devolver cero.");
    }

    private static LocalDateTime instante(int hora, int minuto) {
        return LocalDateTime.of(2026, 12, 26, hora, minuto);
    }

    private static void esperarError(Class<? extends RuntimeException> tipo, Runnable accion) {
        try {
            accion.run();
            throw new AssertionError("Se esperaba " + tipo.getSimpleName() + ".");
        } catch (RuntimeException error) {
            if (!tipo.isInstance(error)) {
                throw new AssertionError("Se esperaba " + tipo.getSimpleName()
                        + " y se recibió " + error.getClass().getSimpleName(), error);
            }
        }
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }
}
