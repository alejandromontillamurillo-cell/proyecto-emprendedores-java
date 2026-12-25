import java.time.LocalDate;
import java.util.List;

/** Pruebas ejecutables con Java estándar, sin dependencias externas. */
public class GestorPrestamosTest {
    public static void main(String[] args) {
        validaInventarioYCodigosUnicos();
        evitaPrestarDosVecesElMismoEquipo();
        controlaLaDevolucion();
        filtraVencidosYExcluyeLosDevueltos();
        System.out.println("Pruebas superadas: 4");
    }

    private static void validaInventarioYCodigosUnicos() {
        GestorPrestamos gestor = new GestorPrestamos();
        gestor.registrarEquipo(new Equipo("EQ-1", "Proyector"));
        esperarError(IllegalStateException.class,
                () -> gestor.registrarEquipo(new Equipo(" eq-1 ", "Otro proyector")));
        esperarError(IllegalArgumentException.class, () -> new Equipo(" ", "Herramienta"));
        comprobar(gestor.cantidadEquipos() == 1, "El equipo duplicado no debe añadirse.");
    }

    private static void evitaPrestarDosVecesElMismoEquipo() {
        GestorPrestamos gestor = gestorConEquipo();
        Prestamo primero = gestor.prestar("eq-1", "Ana", fecha(10), fecha(12));
        esperarError(IllegalStateException.class,
                () -> gestor.prestar("EQ-1", "Luis", fecha(10), fecha(13)));
        comprobar(gestor.cantidadPrestamos() == 1, "El segundo préstamo no debe registrarse.");
        comprobar(gestor.prestar("EQ-2", "Luis", fecha(10), fecha(13)).getId() == 2,
                "Un intento rechazado no debe consumir el siguiente ID.");
        comprobar(primero.getId() == 1, "El primer préstamo debe tener ID 1.");
        esperarError(java.util.NoSuchElementException.class,
                () -> gestor.prestar("NO-EXISTE", "Ana", fecha(10), fecha(12)));
    }

    private static void controlaLaDevolucion() {
        GestorPrestamos gestor = gestorConEquipo();
        Prestamo prestamo = gestor.prestar("EQ-1", "Ana", fecha(10), fecha(12));
        esperarError(IllegalArgumentException.class,
                () -> gestor.devolver(prestamo.getId(), fecha(9)));
        gestor.devolver(prestamo.getId(), fecha(11));
        comprobar(!prestamo.estaActivo(), "Un préstamo devuelto deja de estar activo.");
        comprobar(gestor.listarActivos().isEmpty(), "No debe aparecer entre los activos.");
        esperarError(IllegalStateException.class,
                () -> gestor.devolver(prestamo.getId(), fecha(12)));
        comprobar(gestor.prestar("EQ-1", "Luis", fecha(12), fecha(14)).getId() == 2,
                "El equipo puede volver a prestarse tras la devolución.");
    }

    private static void filtraVencidosYExcluyeLosDevueltos() {
        GestorPrestamos gestor = gestorConEquipo();
        Prestamo vencido = gestor.prestar("EQ-1", "Ana", fecha(1), fecha(5));
        gestor.registrarEquipo(new Equipo("EQ-3", "Taladro"));
        Prestamo alDia = gestor.prestar("EQ-3", "Luis", fecha(2), fecha(10));
        gestor.devolver(vencido.getId(), fecha(6));
        List<Prestamo> vencidos = gestor.listarVencidos(fecha(11));
        comprobar(vencidos.size() == 1 && vencidos.get(0).getId() == alDia.getId(),
                "Solo debe aparecer el préstamo activo vencido, no el ya devuelto.");
        comprobar(!alDia.estaVencidoEn(fecha(10)), "El día límite todavía no cuenta como vencido.");
        comprobar(alDia.estaVencidoEn(fecha(11)), "El día posterior al límite sí está vencido.");
    }

    private static GestorPrestamos gestorConEquipo() {
        GestorPrestamos gestor = new GestorPrestamos();
        gestor.registrarEquipo(new Equipo("EQ-1", "Proyector"));
        gestor.registrarEquipo(new Equipo("EQ-2", "Cámara"));
        return gestor;
    }

    private static LocalDate fecha(int dia) {
        return LocalDate.of(2026, 12, dia);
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
