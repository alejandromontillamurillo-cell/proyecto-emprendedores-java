import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Se ocupa de guardar y recuperar las tareas en un archivo de texto. */
public class AlmacenTareas {
    private static final Path ARCHIVO = Path.of("data", "tareas.txt");

    public List<Tarea> cargar() throws IOException {
        List<Tarea> tareas = new ArrayList<>();
        if (!Files.exists(ARCHIVO)) {
            return tareas;
        }

        List<String> lineas = Files.readAllLines(ARCHIVO, StandardCharsets.UTF_8);
        for (int i = 0; i < lineas.size(); i++) {
            String[] partes = lineas.get(i).split("\\|", 3);
            if (partes.length != 3) {
                System.out.println("Se ignoró la línea " + (i + 1) + ": formato incorrecto.");
                continue;
            }

            try {
                int id = Integer.parseInt(partes[0]);
                if (id <= 0 || (!partes[1].equals("true") && !partes[1].equals("false"))
                        || partes[2].trim().isEmpty()) {
                    throw new IllegalArgumentException("Datos no válidos");
                }
                tareas.add(new Tarea(id, partes[2], Boolean.parseBoolean(partes[1])));
            } catch (IllegalArgumentException e) {
                System.out.println("Se ignoró la línea " + (i + 1) + ": datos no válidos.");
            }
        }
        return tareas;
    }

    public void guardar(List<Tarea> tareas) throws IOException {
        Files.createDirectories(ARCHIVO.getParent());
        List<String> lineas = new ArrayList<>();
        for (Tarea tarea : tareas) {
            lineas.add(tarea.getId() + "|" + tarea.isCompletada() + "|" + tarea.getDescripcion());
        }
        Files.write(ARCHIVO, lineas, StandardCharsets.UTF_8);
    }
}
