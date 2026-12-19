import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.stream.Collectors;

/** Gestiona jornadas y conserva cada cambio en un archivo CSV sencillo. */
public class GestorJornadas {
    private static final String CABECERA = "fecha;entrada;salida";

    private final Path archivo;
    private final NavigableMap<LocalDate, JornadaLaboral> jornadas = new TreeMap<>();

    public GestorJornadas(Path archivo) throws IOException {
        if (archivo == null) {
            throw new IllegalArgumentException("La ruta del archivo es obligatoria.");
        }
        this.archivo = archivo;
        cargar();
    }

    public void registrarEntrada(LocalDate fecha, LocalTime entrada) throws IOException {
        JornadaLaboral jornada = new JornadaLaboral(fecha, entrada, null);
        if (jornadas.containsKey(fecha)) {
            throw new IllegalStateException("Ya existe una jornada para " + fecha + ".");
        }
        jornadas.put(fecha, jornada);
        try {
            guardar();
        } catch (IOException e) {
            jornadas.remove(fecha);
            throw e;
        }
    }

    public void registrarSalida(LocalDate fecha, LocalTime salida) throws IOException {
        JornadaLaboral jornada = jornadas.get(fecha);
        if (jornada == null) {
            throw new IllegalStateException("No hay una entrada registrada para " + fecha + ".");
        }
        JornadaLaboral jornadaCompleta = jornada.conSalida(salida);
        jornadas.put(fecha, jornadaCompleta);
        try {
            guardar();
        } catch (IOException e) {
            jornadas.put(fecha, jornada);
            throw e;
        }
    }

    public List<JornadaLaboral> listar() {
        return jornadas.descendingMap().values().stream().collect(Collectors.toList());
    }

    /** Suma las jornadas completas dentro de un intervalo inclusivo. */
    public long totalMinutos(LocalDate desde, LocalDate hasta) {
        if (desde == null || hasta == null || desde.isAfter(hasta)) {
            throw new IllegalArgumentException("Indica un intervalo de fechas válido.");
        }
        return jornadas.subMap(desde, true, hasta, true).values().stream()
                .filter(JornadaLaboral::estaCompleta)
                .mapToLong(JornadaLaboral::getMinutosTrabajados)
                .sum();
    }

    private void cargar() throws IOException {
        if (!Files.exists(archivo)) {
            return;
        }
        List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
        for (int i = 0; i < lineas.size(); i++) {
            String linea = lineas.get(i);
            if (linea.trim().isEmpty() || i == 0 && CABECERA.equals(linea)) {
                continue;
            }
            try {
                String[] campos = linea.split(";", -1);
                if (campos.length != 3) {
                    throw new IllegalArgumentException("Se esperaban tres columnas.");
                }
                LocalDate fecha = LocalDate.parse(campos[0]);
                LocalTime entrada = LocalTime.parse(campos[1]);
                LocalTime salida = campos[2].isEmpty() ? null : LocalTime.parse(campos[2]);
                JornadaLaboral jornada = new JornadaLaboral(fecha, entrada, salida);
                if (jornadas.putIfAbsent(fecha, jornada) != null) {
                    throw new IllegalArgumentException("La fecha está duplicada.");
                }
            } catch (DateTimeParseException | IllegalArgumentException e) {
                throw new IOException("CSV no válido en la línea " + (i + 1) + ": " + e.getMessage(), e);
            }
        }
    }

    private void guardar() throws IOException {
        Path directorio = archivo.getParent();
        if (directorio != null) {
            Files.createDirectories(directorio);
        }
        List<String> lineas = new ArrayList<>();
        lineas.add(CABECERA);
        for (Map.Entry<LocalDate, JornadaLaboral> entrada : jornadas.entrySet()) {
            JornadaLaboral jornada = entrada.getValue();
            String horaSalida = jornada.getSalida() == null ? "" : jornada.getSalida().toString();
            lineas.add(jornada.getFecha() + ";" + jornada.getEntrada() + ";" + horaSalida);
        }
        Files.write(archivo, lineas, StandardCharsets.UTF_8);
    }
}
