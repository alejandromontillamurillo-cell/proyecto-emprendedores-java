import java.util.List;
import java.util.Optional;

/** Pruebas ejecutables con Java estándar, sin dependencias externas. */
public class ColaAtencionTest {
    public static void main(String[] args) {
        atiendeEnOrdenDeLlegada();
        asignaIdsConsecutivosYConservaElContadorTrasUnError();
        validaDatosObligatorios();
        devuelveUnaListaInmodificable();
        System.out.println("Pruebas superadas: 4");
    }

    private static void atiendeEnOrdenDeLlegada() {
        ColaAtencion cola = new ColaAtencion();
        Turno primero = cola.registrar("Ana", "Consulta");
        Turno segundo = cola.registrar("Luis", "Entrega");
        comprobar(cola.cantidadPendiente() == 2, "Deben quedar dos clientes en espera.");
        comprobar(cola.llamarSiguiente().get().getId() == primero.getId(),
                "Debe llamarse primero al cliente que llegó antes.");
        comprobar(cola.llamarSiguiente().get().getId() == segundo.getId(),
                "El segundo cliente debe conservar su posición.");
        comprobar(cola.cantidadPendiente() == 0, "La cola debe quedar vacía.");
    }

    private static void asignaIdsConsecutivosYConservaElContadorTrasUnError() {
        ColaAtencion cola = new ColaAtencion();
        comprobar(cola.registrar("Ana", "Consulta").getId() == 1, "El primer turno debe ser 1.");
        esperarError(IllegalArgumentException.class, () -> cola.registrar(" ", "Consulta"));
        comprobar(cola.registrar("Luis", "Entrega").getId() == 2,
                "Un registro inválido no debe consumir un número de turno.");
    }

    private static void validaDatosObligatorios() {
        ColaAtencion cola = new ColaAtencion();
        esperarError(IllegalArgumentException.class, () -> cola.registrar(null, "Consulta"));
        esperarError(IllegalArgumentException.class, () -> cola.registrar("Ana", " "));
        comprobar(cola.llamarSiguiente().equals(Optional.empty()),
                "Llamar con la cola vacía debe devolver Optional.empty().");
    }

    private static void devuelveUnaListaInmodificable() {
        ColaAtencion cola = new ColaAtencion();
        cola.registrar("Ana", "Consulta");
        List<Turno> instantanea = cola.listarPendientes();
        esperarError(UnsupportedOperationException.class, () -> instantanea.clear());
        comprobar(cola.cantidadPendiente() == 1, "La vista no debe permitir alterar la cola.");
    }

    private static void esperarError(Class<? extends RuntimeException> tipo, Runnable accion) {
        try {
            accion.run();
            throw new AssertionError("Se esperaba " + tipo.getSimpleName() + ".");
        } catch (RuntimeException esperado) {
            if (!tipo.isInstance(esperado)) {
                throw new AssertionError("Se esperaba " + tipo.getSimpleName()
                        + " y se recibió " + esperado.getClass().getSimpleName(), esperado);
            }
            // Resultado esperado.
        }
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }
}
