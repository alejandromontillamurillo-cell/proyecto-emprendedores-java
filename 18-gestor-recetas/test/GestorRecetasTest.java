import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Pruebas ejecutables con Java estándar, sin dependencias externas. */
public class GestorRecetasTest {
    public static void main(String[] args) {
        rechazaIngredientesInvalidos();
        escalaCantidadesSinPerderPrecisionUtil();
        validaRecetasSinRacionesOIngredientes();
        buscaPorNombreParcialDelIngrediente();
        rechazaNombresDuplicadosSinDistinguirMayusculas();
        System.out.println("Pruebas superadas: 5");
    }

    private static void rechazaIngredientesInvalidos() {
        esperarError(() -> new Ingrediente(" ", new BigDecimal("1"), "g"));
        esperarError(() -> new Ingrediente("Harina", BigDecimal.ZERO, "g"));
        esperarError(() -> new Ingrediente("Harina", new BigDecimal("2"), " "));
    }

    private static void escalaCantidadesSinPerderPrecisionUtil() {
        Receta receta = new Receta(1, "Bizcocho", 4, Arrays.asList(
                new Ingrediente("Harina", new BigDecimal("200"), "g"),
                new Ingrediente("Leche", new BigDecimal("1.5"), "ml")));

        List<Ingrediente> resultado = receta.ingredientesParaRaciones(6);
        comprobar(resultado.get(0).getCantidad().compareTo(new BigDecimal("300")) == 0,
                "200 g para 4 raciones deben ser 300 g para 6.");
        comprobar(resultado.get(1).getCantidad().compareTo(new BigDecimal("2.25")) == 0,
                "1.5 ml para 4 raciones deben ser 2.25 ml para 6.");
        esperarError(() -> receta.ingredientesParaRaciones(0));
    }

    private static void validaRecetasSinRacionesOIngredientes() {
        esperarError(() -> new Receta(1, "Tortilla", 0,
                Collections.singletonList(new Ingrediente("Huevo", BigDecimal.ONE, "unidad"))));
        esperarError(() -> new Receta(1, "Tortilla", 2, Collections.emptyList()));
    }

    private static void buscaPorNombreParcialDelIngrediente() {
        GestorRecetas gestor = new GestorRecetas();
        gestor.agregar("Bizcocho", 4, Collections.singletonList(
                new Ingrediente("Harina de trigo", new BigDecimal("200"), "g")));
        gestor.agregar("Ensalada", 2, Collections.singletonList(
                new Ingrediente("Tomate", new BigDecimal("2"), "unidad")));

        List<Receta> resultado = gestor.buscarPorIngrediente("HARINA");
        comprobar(resultado.size() == 1, "La búsqueda debe ignorar mayúsculas y permitir texto parcial.");
        comprobar("Bizcocho".equals(resultado.get(0).getNombre()), "Debe devolver la receta correcta.");
        esperarError(() -> gestor.buscarPorIngrediente(" "));
    }

    private static void rechazaNombresDuplicadosSinDistinguirMayusculas() {
        GestorRecetas gestor = new GestorRecetas();
        gestor.agregar("Sopa", 2, Collections.singletonList(
                new Ingrediente("Caldo", new BigDecimal("500"), "ml")));
        esperarError(() -> gestor.agregar(" sopa ", 3, Collections.singletonList(
                new Ingrediente("Agua", new BigDecimal("100"), "ml"))));
        comprobar(gestor.listar().size() == 1, "El intento duplicado no debe modificar la lista.");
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
