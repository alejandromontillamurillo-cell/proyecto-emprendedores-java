import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.TreeMap;
import java.util.stream.Collectors;

/** Administra lecturas acumuladas y calcula el consumo entre dos fechas. */
public class ControlConsumo {
    private final NavigableMap<LocalDate, LecturaContador> lecturas = new TreeMap<>();

    public void registrar(LecturaContador lectura) {
        if (lectura == null) {
            throw new IllegalArgumentException("La lectura no puede ser nula.");
        }
        LocalDate fecha = lectura.getFecha();
        if (lecturas.containsKey(fecha)) {
            throw new IllegalStateException("Ya existe una lectura para " + fecha + ".");
        }

        LecturaContador anterior = lecturas.lowerEntry(fecha) == null
                ? null : lecturas.lowerEntry(fecha).getValue();
        LecturaContador posterior = lecturas.higherEntry(fecha) == null
                ? null : lecturas.higherEntry(fecha).getValue();
        BigDecimal valor = lectura.getKilovatiosHoraAcumulados();

        if (anterior != null && valor.compareTo(anterior.getKilovatiosHoraAcumulados()) < 0) {
            throw new IllegalArgumentException("La lectura no puede ser menor que la fecha anterior.");
        }
        if (posterior != null && valor.compareTo(posterior.getKilovatiosHoraAcumulados()) > 0) {
            throw new IllegalArgumentException("La lectura no puede ser mayor que la fecha posterior.");
        }
        lecturas.put(fecha, lectura);
    }

    public List<LecturaContador> listar() {
        return lecturas.descendingMap().values().stream().collect(Collectors.toList());
    }

    public BigDecimal consumoEntre(LocalDate desde, LocalDate hasta) {
        if (desde == null || hasta == null || desde.isAfter(hasta)) {
            throw new IllegalArgumentException("Indica un intervalo de fechas válido.");
        }
        LecturaContador inicial = lecturas.get(desde);
        LecturaContador finalLectura = lecturas.get(hasta);
        if (inicial == null || finalLectura == null) {
            throw new NoSuchElementException("Debe existir una lectura en ambas fechas.");
        }
        return finalLectura.getKilovatiosHoraAcumulados()
                .subtract(inicial.getKilovatiosHoraAcumulados());
    }

    public int totalLecturas() {
        return lecturas.size();
    }
}
