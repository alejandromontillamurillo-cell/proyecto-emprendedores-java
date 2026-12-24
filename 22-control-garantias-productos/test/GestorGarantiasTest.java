import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/** Pruebas ejecutables con Java estándar, sin dependencias externas. */
public class GestorGarantiasTest {
    public static void main(String[] args) {
        validaCamposYDuracion();
        buscaSerieSinDistinguirMayusculas();
        calculaVencimientoYVigencia();
        filtraYOrdenaProximosVencimientos();
        System.out.println("Pruebas superadas: 4");
    }

    private static void validaCamposYDuracion() {
        esperarError(IllegalArgumentException.class,
                () -> new GarantiaProducto(" ", "Portátil", fecha(1), 12));
        esperarError(IllegalArgumentException.class,
                () -> new GarantiaProducto("SN-1", " ", fecha(1), 12));
        esperarError(IllegalArgumentException.class,
                () -> new GarantiaProducto("SN-1", "Portátil", fecha(1), 0));
        GestorGarantias gestor = new GestorGarantias();
        gestor.agregar(producto("SN-1", "Portátil", fecha(1), 12));
        esperarError(IllegalStateException.class,
                () -> gestor.agregar(producto(" sn-1 ", "Otro", fecha(2), 6)));
        comprobar(gestor.cantidad() == 1, "La serie duplicada no debe añadirse.");
    }

    private static void buscaSerieSinDistinguirMayusculas() {
        GestorGarantias gestor = new GestorGarantias();
        GarantiaProducto original = producto("Ab-42", "Impresora", fecha(1), 24);
        gestor.agregar(original);
        Optional<GarantiaProducto> resultado = gestor.buscarPorNumeroSerie("  ab-42 ");
        comprobar(resultado.isPresent() && resultado.get() == original,
                "La búsqueda debe ignorar espacios y mayúsculas.");
        comprobar(!gestor.buscarPorNumeroSerie("no-existe").isPresent(),
                "Una serie inexistente debe devolver Optional vacío.");
    }

    private static void calculaVencimientoYVigencia() {
        GarantiaProducto producto = producto("SN-3", "Monitor", LocalDate.of(2024, 1, 31), 1);
        comprobar(producto.getFechaFinGarantia().equals(LocalDate.of(2024, 2, 29)),
                "El cálculo mensual debe respetar el último día del mes bisiesto.");
        comprobar(producto.estaVigenteEn(LocalDate.of(2024, 2, 29)),
                "La garantía sigue vigente durante su fecha de fin.");
        comprobar(!producto.estaVigenteEn(LocalDate.of(2024, 3, 1)),
                "La garantía deja de estar vigente al día siguiente.");
    }

    private static void filtraYOrdenaProximosVencimientos() {
        GestorGarantias gestor = new GestorGarantias();
        LocalDate hoy = fecha(10);
        gestor.agregar(producto("SN-LEJOS", "Router", hoy.minusMonths(2), 3));
        gestor.agregar(producto("SN-PRONTO", "Tablet", hoy.minusMonths(1), 1));
        gestor.agregar(producto("SN-FUTURO", "Teclado", hoy, 12));
        List<GarantiaProducto> proximos = gestor.proximasAVencer(hoy, 30);
        comprobar(proximos.size() == 1, "Solo debe aparecer el vencimiento del próximo mes.");
        comprobar("SN-PRONTO".equals(proximos.get(0).getNumeroSerie()),
                "Debe aparecer el producto que vence dentro del intervalo.");
        comprobar(gestor.vigentesEn(hoy).size() == 3,
                "Los tres productos cuyo fin es hoy o posterior siguen vigentes.");
        esperarError(IllegalArgumentException.class, () -> gestor.proximasAVencer(hoy, -1));
    }

    private static GarantiaProducto producto(String serie, String nombre, LocalDate compra, int meses) {
        return new GarantiaProducto(serie, nombre, compra, meses);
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
