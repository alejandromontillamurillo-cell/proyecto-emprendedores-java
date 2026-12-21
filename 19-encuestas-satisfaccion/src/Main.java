import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/** Interfaz de consola de la encuesta de satisfacción. */
public class Main {
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ISO_LOCAL_DATE;

    public static void main(String[] args) {
        EncuestaSatisfaccion encuesta = new EncuestaSatisfaccion();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            System.out.println("=== ENCUESTA DE SATISFACCIÓN ===");
            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();
                switch (opcion) {
                    case "1": registrar(scanner, encuesta); break;
                    case "2": mostrarRespuestas(encuesta.listar()); break;
                    case "3": mostrarResumen(encuesta); break;
                    case "4": mostrarValoracionesBajas(encuesta.valoracionesBajas()); break;
                    case "0":
                        continuar = false;
                        System.out.println("¡Hasta pronto!");
                        break;
                    default: System.out.println("Opción no válida.");
                }
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n1. Registrar una respuesta");
        System.out.println("2. Ver respuestas");
        System.out.println("3. Ver resumen de valoraciones");
        System.out.println("4. Ver opiniones de 1 o 2 estrellas");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void registrar(Scanner scanner, EncuestaSatisfaccion encuesta) {
        try {
            System.out.print("Valoración (1-5): ");
            int valoracion = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Comentario (opcional): ");
            String comentario = scanner.nextLine();
            RespuestaEncuesta respuesta = encuesta.registrar(valoracion, comentario);
            System.out.println("Respuesta #" + respuesta.getId() + " registrada.");
        } catch (NumberFormatException e) {
            System.out.println("La valoración debe ser un número entero del 1 al 5.");
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo registrar: " + e.getMessage());
        }
    }

    private static void mostrarRespuestas(List<RespuestaEncuesta> respuestas) {
        if (respuestas.isEmpty()) {
            System.out.println("Todavía no hay respuestas.");
            return;
        }
        System.out.println("\n--- Respuestas (más recientes primero) ---");
        for (RespuestaEncuesta respuesta : respuestas) {
            String comentario = respuesta.getComentario().isEmpty()
                    ? "(sin comentario)" : respuesta.getComentario();
            System.out.println("#" + respuesta.getId() + " | " + respuesta.getFecha().format(FORMATO_FECHA)
                    + " | " + respuesta.getValoracion() + "/5 | " + comentario);
        }
    }

    private static void mostrarResumen(EncuestaSatisfaccion encuesta) {
        if (encuesta.totalRespuestas() == 0) {
            System.out.println("No hay respuestas para calcular el resumen.");
            return;
        }
        System.out.println("\nTotal: " + encuesta.totalRespuestas()
                + " | Promedio: " + encuesta.promedio().toPlainString() + "/5");
        for (Map.Entry<Integer, Integer> entrada : encuesta.distribucion().entrySet()) {
            System.out.println(entrada.getKey() + " estrella(s): " + entrada.getValue());
        }
    }

    private static void mostrarValoracionesBajas(List<RespuestaEncuesta> respuestas) {
        if (respuestas.isEmpty()) {
            System.out.println("No hay valoraciones de 1 o 2 estrellas.");
            return;
        }
        System.out.println("\n--- Opiniones para revisar ---");
        for (RespuestaEncuesta respuesta : respuestas) {
            String comentario = respuesta.getComentario().isEmpty()
                    ? "(sin comentario)" : respuesta.getComentario();
            System.out.println(respuesta.getFecha().format(FORMATO_FECHA) + " | "
                    + respuesta.getValoracion() + "/5 | " + comentario);
        }
    }
}
