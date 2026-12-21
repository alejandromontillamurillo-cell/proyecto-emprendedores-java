import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/** Registra opiniones y calcula indicadores sencillos de satisfacción. */
public class EncuestaSatisfaccion {
    private final List<RespuestaEncuesta> respuestas = new ArrayList<>();
    private int siguienteId = 1;

    public RespuestaEncuesta registrar(int valoracion, String comentario) {
        return registrar(valoracion, comentario, LocalDate.now());
    }

    public RespuestaEncuesta registrar(int valoracion, String comentario, LocalDate fecha) {
        RespuestaEncuesta respuesta = new RespuestaEncuesta(siguienteId, valoracion, comentario, fecha);
        respuestas.add(respuesta);
        siguienteId++;
        return respuesta;
    }

    public List<RespuestaEncuesta> listar() {
        return respuestas.stream()
                .sorted(Comparator.comparing(RespuestaEncuesta::getFecha).reversed()
                        .thenComparing(Comparator.comparingInt(RespuestaEncuesta::getId).reversed()))
                .collect(Collectors.toList());
    }

    public BigDecimal promedio() {
        if (respuestas.isEmpty()) {
            return BigDecimal.ZERO.setScale(2);
        }
        int suma = respuestas.stream().mapToInt(RespuestaEncuesta::getValoracion).sum();
        return BigDecimal.valueOf(suma)
                .divide(BigDecimal.valueOf(respuestas.size()), 2, RoundingMode.HALF_UP);
    }

    public Map<Integer, Integer> distribucion() {
        Map<Integer, Integer> conteo = new TreeMap<>();
        for (int valoracion = 1; valoracion <= 5; valoracion++) {
            conteo.put(valoracion, 0);
        }
        for (RespuestaEncuesta respuesta : respuestas) {
            conteo.merge(respuesta.getValoracion(), 1, Integer::sum);
        }
        return Collections.unmodifiableMap(conteo);
    }

    public List<RespuestaEncuesta> valoracionesBajas() {
        return listar().stream()
                .filter(respuesta -> respuesta.getValoracion() <= 2)
                .collect(Collectors.toList());
    }

    public int totalRespuestas() {
        return respuestas.size();
    }
}
