import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Importa ventas de un archivo separado por punto y coma. */
public class LectorVentasCsv {
    private static final String CABECERA = "producto;cantidad;precio_unitario";

    public ResultadoImportacion leer(Path archivo) throws IOException {
        List<Venta> ventas = new ArrayList<>();
        List<String> errores = new ArrayList<>();
        List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);

        for (int i = 0; i < lineas.size(); i++) {
            String linea = lineas.get(i).trim();
            if (linea.isEmpty()) {
                continue;
            }
            if (i == 0 && linea.equalsIgnoreCase(CABECERA)) {
                continue;
            }
            importarLinea(linea, i + 1, ventas, errores);
        }
        return new ResultadoImportacion(ventas, errores);
    }

    private void importarLinea(String linea, int numeroLinea,
                               List<Venta> ventas, List<String> errores) {
        String[] campos = linea.split(";", -1);
        if (campos.length != 3) {
            errores.add("Línea " + numeroLinea + ": se esperaban 3 campos separados por punto y coma.");
            return;
        }

        try {
            String producto = campos[0].trim();
            int cantidad = Integer.parseInt(campos[1].trim());
            BigDecimal precio = new BigDecimal(campos[2].trim().replace(',', '.'));
            ventas.add(new Venta(producto, cantidad, precio));
        } catch (NumberFormatException e) {
            errores.add("Línea " + numeroLinea + ": cantidad o precio con formato no válido.");
        } catch (IllegalArgumentException e) {
            errores.add("Línea " + numeroLinea + ": " + e.getMessage());
        }
    }
}
