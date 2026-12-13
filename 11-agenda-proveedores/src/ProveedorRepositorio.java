import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Lee y guarda proveedores en un archivo de texto delimitado por punto y coma. */
public class ProveedorRepositorio {
    private final Path archivo;

    public ProveedorRepositorio(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("La ruta del archivo no puede ser nula.");
        }
        this.archivo = archivo;
    }

    public List<Proveedor> cargar() throws IOException {
        List<Proveedor> proveedores = new ArrayList<>();
        if (!Files.exists(archivo)) {
            return proveedores;
        }

        List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
        for (int i = 0; i < lineas.size(); i++) {
            String linea = lineas.get(i);
            if (linea.trim().isEmpty()) {
                continue;
            }
            String[] campos = linea.split(";", -1);
            if (campos.length != 3) {
                throw new IOException("Formato incorrecto en la línea " + (i + 1) + " del archivo.");
            }
            try {
                proveedores.add(new Proveedor(campos[0], campos[1], campos[2]));
            } catch (IllegalArgumentException e) {
                throw new IOException("Datos no válidos en la línea " + (i + 1) + ": " + e.getMessage(), e);
            }
        }
        return proveedores;
    }

    public void guardar(List<Proveedor> proveedores) throws IOException {
        if (proveedores == null) {
            throw new IllegalArgumentException("La lista de proveedores no puede ser nula.");
        }
        Path carpeta = archivo.getParent();
        if (carpeta != null) {
            Files.createDirectories(carpeta);
        }

        List<String> lineas = new ArrayList<>();
        for (Proveedor proveedor : proveedores) {
            lineas.add(proveedor.getNombre() + ";" + proveedor.getCategoria() + ";" + proveedor.getCorreo());
        }
        Files.write(archivo, lineas, StandardCharsets.UTF_8);
    }
}
