import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Resultado parcial: mantiene registros correctos y errores encontrados. */
public class ResultadoImportacion {
    private final List<Venta> ventas;
    private final List<String> errores;

    public ResultadoImportacion(List<Venta> ventas, List<String> errores) {
        this.ventas = Collections.unmodifiableList(new ArrayList<>(ventas));
        this.errores = Collections.unmodifiableList(new ArrayList<>(errores));
    }

    public List<Venta> getVentas() { return ventas; }
    public List<String> getErrores() { return errores; }
}
