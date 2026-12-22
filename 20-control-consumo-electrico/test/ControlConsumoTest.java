import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

/** Pruebas ejecutables con Java estándar, sin dependencias externas. */
public class ControlConsumoTest {
    public static void main(String[] args) {
        calculaDiferenciaDeContador();
        validaLecturasNegativasYDuplicadas();
        mantieneElOrdenAlInsertarFechasAntiguas();
        impideRetrocesosDelContador();
        exigeLecturasEnAmbosLimites();
        System.out.println("Pruebas superadas: 5");
    }

    private static void calculaDiferenciaDeContador() {
        ControlConsumo control = new ControlConsumo();
        control.registrar(lectura(20, "1520.25"));
        control.registrar(lectura(21, "1534.80"));
        BigDecimal consumo = control.consumoEntre(fecha(20), fecha(21));
        comprobar(consumo.compareTo(new BigDecimal("14.55")) == 0,
                "El consumo debe ser la diferencia exacta entre lecturas.");
    }

    private static void validaLecturasNegativasYDuplicadas() {
        esperarError(IllegalArgumentException.class,
                () -> new LecturaContador(fecha(20), new BigDecimal("-1")));
        ControlConsumo control = new ControlConsumo();
        control.registrar(lectura(20, "100"));
        esperarError(IllegalStateException.class, () -> control.registrar(lectura(20, "101")));
    }

    private static void mantieneElOrdenAlInsertarFechasAntiguas() {
        ControlConsumo control = new ControlConsumo();
        control.registrar(lectura(22, "120"));
        control.registrar(lectura(20, "100"));
        control.registrar(lectura(21, "110"));
        List<LecturaContador> orden = control.listar();
        comprobar(orden.get(0).getFecha().equals(fecha(22)), "La más reciente debe aparecer primero.");
        comprobar(orden.get(2).getFecha().equals(fecha(20)), "La más antigua debe aparecer al final.");
    }

    private static void impideRetrocesosDelContador() {
        ControlConsumo control = new ControlConsumo();
        control.registrar(lectura(20, "100"));
        control.registrar(lectura(22, "120"));
        esperarError(IllegalArgumentException.class, () -> control.registrar(lectura(21, "125")));
        esperarError(IllegalArgumentException.class, () -> control.registrar(lectura(23, "119")));
        comprobar(control.totalLecturas() == 2, "Las lecturas rechazadas no deben añadirse.");
    }

    private static void exigeLecturasEnAmbosLimites() {
        ControlConsumo control = new ControlConsumo();
        control.registrar(lectura(20, "100"));
        esperarError(NoSuchElementException.class,
                () -> control.consumoEntre(fecha(20), fecha(21)));
        esperarError(IllegalArgumentException.class,
                () -> control.consumoEntre(fecha(21), fecha(20)));
    }

    private static LecturaContador lectura(int dia, String valor) {
        return new LecturaContador(fecha(dia), new BigDecimal(valor));
    }

    private static LocalDate fecha(int dia) {
        return LocalDate.of(2026, 12, dia);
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
