import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/** Administra las garantías registradas por un pequeño negocio. */
public class GestorGarantias {
    private final Map<String, GarantiaProducto> garantias = new HashMap<>();

    public void agregar(GarantiaProducto garantia) {
        if (garantia == null) {
            throw new IllegalArgumentException("La garantía no puede ser nula.");
        }
        String clave = normalizarNumeroSerie(garantia.getNumeroSerie());
        if (garantias.containsKey(clave)) {
            throw new IllegalStateException("Ya existe un producto con ese número de serie.");
        }
        garantias.put(clave, garantia);
    }

    public Optional<GarantiaProducto> buscarPorNumeroSerie(String numeroSerie) {
        return Optional.ofNullable(garantias.get(normalizarNumeroSerie(numeroSerie)));
    }

    public List<GarantiaProducto> listarPorVencimiento() {
        return garantias.values().stream()
                .sorted(Comparator.comparing(GarantiaProducto::getFechaFinGarantia)
                        .thenComparing(g -> normalizarNumeroSerie(g.getNumeroSerie())))
                .collect(Collectors.toList());
    }

    public List<GarantiaProducto> proximasAVencer(LocalDate desde, int dias) {
        if (desde == null || dias < 0) {
            throw new IllegalArgumentException("Indica una fecha y un número de días válido.");
        }
        LocalDate limite = desde.plusDays(dias);
        return garantias.values().stream()
                .filter(g -> !g.getFechaFinGarantia().isBefore(desde)
                        && !g.getFechaFinGarantia().isAfter(limite))
                .sorted(Comparator.comparing(GarantiaProducto::getFechaFinGarantia))
                .collect(Collectors.toList());
    }

    public List<GarantiaProducto> vigentesEn(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de consulta es obligatoria.");
        }
        return garantias.values().stream()
                .filter(g -> g.estaVigenteEn(fecha))
                .sorted(Comparator.comparing(GarantiaProducto::getFechaFinGarantia))
                .collect(Collectors.toList());
    }

    public int cantidad() {
        return garantias.size();
    }

    private String normalizarNumeroSerie(String numeroSerie) {
        if (numeroSerie == null || numeroSerie.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de serie es obligatorio.");
        }
        return numeroSerie.trim().toUpperCase(Locale.ROOT);
    }
}
