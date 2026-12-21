import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/** Pruebas ejecutables con Java estándar, sin dependencias externas. */
public class EncuestaSatisfaccionTest {
    public static void main(String[] args) {
        validaLaEscalaDeValoracion();
        calculaPromedioYDistribucion();
        identificaValoracionesBajas();
        ordenaPorFechaYRegistroReciente();
        manejaEncuestaVacia();
        System.out.println("Pruebas superadas: 5");
    }

    private static void validaLaEscalaDeValoracion() {
        EncuestaSatisfaccion encuesta = new EncuestaSatisfaccion();
        esperarError(() -> encuesta.registrar(0, "Demasiado baja", fecha(1)));
        esperarError(() -> encuesta.registrar(6, "Demasiado alta", fecha(1)));
        esperarError(() -> encuesta.registrar(5, "Sin fecha", null));
    }

    private static void calculaPromedioYDistribucion() {
        EncuestaSatisfaccion encuesta = new EncuestaSatisfaccion();
        encuesta.registrar(5, "Excelente", fecha(1));
        encuesta.registrar(4, "Bien", fecha(2));
        encuesta.registrar(4, "Correcto", fecha(2));
        encuesta.registrar(1, "Mala atención", fecha(3));

        comprobar(encuesta.promedio().compareTo(new BigDecimal("3.50")) == 0,
                "El promedio debe ser 3.50.");
        Map<Integer, Integer> distribucion = encuesta.distribucion();
        comprobar(distribucion.get(1) == 1 && distribucion.get(4) == 2,
                "Debe contar correctamente cada valoración.");
        comprobar(distribucion.get(2) == 0 && distribucion.get(3) == 0,
                "La distribución debe incluir valoraciones sin respuestas.");
    }

    private static void identificaValoracionesBajas() {
        EncuestaSatisfaccion encuesta = new EncuestaSatisfaccion();
        encuesta.registrar(1, "Mala experiencia", fecha(1));
        encuesta.registrar(2, "Puede mejorar", fecha(2));
        encuesta.registrar(3, "Normal", fecha(3));
        encuesta.registrar(5, "Muy bien", fecha(4));

        List<RespuestaEncuesta> bajas = encuesta.valoracionesBajas();
        comprobar(bajas.size() == 2, "Solo deben incluirse las puntuaciones 1 y 2.");
        comprobar(bajas.get(0).getValoracion() == 2, "El resultado debe estar en orden descendente de fecha.");
    }

    private static void ordenaPorFechaYRegistroReciente() {
        EncuestaSatisfaccion encuesta = new EncuestaSatisfaccion();
        encuesta.registrar(3, "Primera", fecha(5));
        encuesta.registrar(4, "Segunda", fecha(5));
        encuesta.registrar(5, "Más nueva", fecha(6));

        List<RespuestaEncuesta> lista = encuesta.listar();
        comprobar(lista.get(0).getId() == 3, "La fecha más reciente debe aparecer primero.");
        comprobar(lista.get(1).getId() == 2, "A igualdad de fecha, el ID más reciente debe ir primero.");
    }

    private static void manejaEncuestaVacia() {
        EncuestaSatisfaccion encuesta = new EncuestaSatisfaccion();
        comprobar(encuesta.promedio().compareTo(BigDecimal.ZERO.setScale(2)) == 0,
                "La encuesta vacía debe tener promedio 0.00.");
        comprobar(encuesta.totalRespuestas() == 0, "El total inicial debe ser cero.");
        comprobar(encuesta.valoracionesBajas().isEmpty(), "No debe haber respuestas bajas.");
    }

    private static LocalDate fecha(int dia) {
        return LocalDate.of(2026, 12, dia);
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
