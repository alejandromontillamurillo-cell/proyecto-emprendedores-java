import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

/** Administra el inventario de equipos y sus préstamos. */
public class GestorPrestamos {
    private final Map<String, Equipo> equipos = new HashMap<>();
    private final Map<Integer, Prestamo> prestamos = new HashMap<>();
    private int siguienteId = 1;

    public void registrarEquipo(Equipo equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no puede ser nulo.");
        }
        String clave = normalizarCodigo(equipo.getCodigo());
        if (equipos.containsKey(clave)) {
            throw new IllegalStateException("Ya existe un equipo con ese código.");
        }
        equipos.put(clave, equipo);
    }

    public Prestamo prestar(String codigoEquipo, String responsable,
                            LocalDate fechaInicio, LocalDate fechaLimite) {
        String clave = normalizarCodigo(codigoEquipo);
        Equipo equipo = equipos.get(clave);
        if (equipo == null) {
            throw new NoSuchElementException("No existe un equipo con ese código.");
        }
        boolean yaPrestado = prestamos.values().stream()
                .anyMatch(p -> p.estaActivo()
                        && normalizarCodigo(p.getEquipo().getCodigo()).equals(clave));
        if (yaPrestado) {
            throw new IllegalStateException("El equipo ya tiene un préstamo activo.");
        }
        Prestamo prestamo = new Prestamo(siguienteId, equipo, responsable, fechaInicio, fechaLimite);
        prestamos.put(siguienteId, prestamo);
        siguienteId++;
        return prestamo;
    }

    public Prestamo devolver(int idPrestamo, LocalDate fechaDevolucion) {
        Prestamo prestamo = prestamos.get(idPrestamo);
        if (prestamo == null) {
            throw new NoSuchElementException("No existe ese préstamo.");
        }
        prestamo.registrarDevolucion(fechaDevolucion);
        return prestamo;
    }

    public List<Prestamo> listarActivos() {
        return prestamos.values().stream()
                .filter(Prestamo::estaActivo)
                .sorted(Comparator.comparing(Prestamo::getFechaLimite)
                        .thenComparingInt(Prestamo::getId))
                .collect(Collectors.toList());
    }

    public List<Prestamo> listarVencidos(LocalDate fechaConsulta) {
        if (fechaConsulta == null) {
            throw new IllegalArgumentException("La fecha de consulta es obligatoria.");
        }
        return prestamos.values().stream()
                .filter(p -> p.estaVencidoEn(fechaConsulta))
                .sorted(Comparator.comparing(Prestamo::getFechaLimite))
                .collect(Collectors.toList());
    }

    public int cantidadEquipos() { return equipos.size(); }
    public int cantidadPrestamos() { return prestamos.size(); }

    private String normalizarCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código del equipo es obligatorio.");
        }
        return codigo.trim().toUpperCase(Locale.ROOT);
    }
}
