import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;

/** Pruebas ejecutables con Java estándar, sin dependencias externas. */
public class GestorJornadasTest {
    public static void main(String[] args) throws Exception {
        calculaDuracionEnMinutos();
        rechazaSalidaAnteriorOIgualALaEntrada();
        evitaDosJornadasEnLaMismaFecha();
        persisteYRecuperaLosRegistros();
        sumaSoloJornadasCompletasDelIntervalo();
        System.out.println("Pruebas superadas: 5");
    }

    private static void calculaDuracionEnMinutos() {
        JornadaLaboral jornada = new JornadaLaboral(fecha(18), hora(8, 15), hora(16, 45));
        comprobar(jornada.getMinutosTrabajados() == 510, "La duración debe ser de 510 minutos.");
    }

    private static void rechazaSalidaAnteriorOIgualALaEntrada() {
        esperarError(IllegalArgumentException.class,
                () -> new JornadaLaboral(fecha(18), hora(9, 0), hora(9, 0)));
        esperarError(IllegalArgumentException.class,
                () -> new JornadaLaboral(fecha(18), hora(9, 0), hora(8, 59)));
    }

    private static void evitaDosJornadasEnLaMismaFecha() throws Exception {
        Path archivo = archivoTemporal();
        try {
            GestorJornadas gestor = new GestorJornadas(archivo);
            gestor.registrarEntrada(fecha(18), hora(8, 0));
            esperarError(IllegalStateException.class,
                    () -> gestor.registrarEntrada(fecha(18), hora(9, 0)));
            esperarError(IllegalStateException.class,
                    () -> gestor.registrarSalida(fecha(19), hora(17, 0)));
        } finally {
            eliminarTemporal(archivo);
        }
    }

    private static void persisteYRecuperaLosRegistros() throws Exception {
        Path archivo = archivoTemporal();
        try {
            GestorJornadas gestor = new GestorJornadas(archivo);
            gestor.registrarEntrada(fecha(18), hora(8, 30));
            gestor.registrarSalida(fecha(18), hora(16, 0));

            GestorJornadas recuperado = new GestorJornadas(archivo);
            comprobar(recuperado.listar().size() == 1, "Debe recuperarse una jornada.");
            comprobar(recuperado.listar().get(0).getMinutosTrabajados() == 450,
                    "Debe recuperar entrada y salida.");
        } finally {
            eliminarTemporal(archivo);
        }
    }

    private static void sumaSoloJornadasCompletasDelIntervalo() throws Exception {
        Path archivo = archivoTemporal();
        try {
            GestorJornadas gestor = new GestorJornadas(archivo);
            gestor.registrarEntrada(fecha(16), hora(8, 0));
            gestor.registrarSalida(fecha(16), hora(12, 0));
            gestor.registrarEntrada(fecha(17), hora(9, 0));
            gestor.registrarSalida(fecha(17), hora(15, 30));
            gestor.registrarEntrada(fecha(18), hora(8, 0)); // Todavía abierta.

            comprobar(gestor.totalMinutos(fecha(16), fecha(18)) == 630,
                    "El total debe excluir la jornada incompleta.");
            comprobar(gestor.totalMinutos(fecha(16), fecha(16)) == 240,
                    "Los límites del intervalo son inclusivos.");
            esperarError(IllegalArgumentException.class,
                    () -> gestor.totalMinutos(fecha(18), fecha(16)));
        } finally {
            eliminarTemporal(archivo);
        }
    }

    private static Path archivoTemporal() throws Exception {
        Path directorio = Files.createTempDirectory("control-jornada-test");
        return directorio.resolve("jornadas.csv");
    }

    private static void eliminarTemporal(Path archivo) throws Exception {
        Files.deleteIfExists(archivo);
        Files.deleteIfExists(archivo.getParent());
    }

    private static LocalDate fecha(int dia) {
        return LocalDate.of(2026, 12, dia);
    }

    private static LocalTime hora(int hora, int minuto) {
        return LocalTime.of(hora, minuto);
    }

    private static void esperarError(Class<? extends Exception> tipo, Accion accion) {
        try {
            accion.ejecutar();
            throw new AssertionError("Se esperaba " + tipo.getSimpleName() + ".");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            if (!tipo.isInstance(e)) {
                throw new AssertionError("Se esperaba " + tipo.getSimpleName()
                        + " pero se recibió " + e.getClass().getSimpleName(), e);
            }
        }
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }

    private interface Accion {
        void ejecutar() throws Exception;
    }
}
