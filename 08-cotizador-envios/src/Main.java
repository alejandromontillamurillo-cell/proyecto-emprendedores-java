import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/** Compara distintos métodos de cálculo de tarifas de envío. */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final List<TarifaEnvio> TARIFAS = Arrays.asList(
            new TarifaEstandar(),
            new TarifaExpress()
    );

    public static void main(String[] args) {
        System.out.println("=== COTIZADOR DE ENVÍOS ===");
        BigDecimal peso = leerPeso();
        if (peso == null) {
            SCANNER.close();
            return;
        }

        Integer distancia = leerDistancia();
        if (distancia == null) {
            SCANNER.close();
            return;
        }

        Paquete paquete = new Paquete(peso, distancia);
        System.out.println("\nCotizaciones para " + peso.toPlainString() + " kg y " + distancia + " km:");
        for (TarifaEnvio tarifa : TARIFAS) {
            BigDecimal precio = paquete.calcularCon(tarifa);
            System.out.println(tarifa.getNombre() + ": " + precio.toPlainString());
        }
        SCANNER.close();
    }

    private static BigDecimal leerPeso() {
        System.out.print("Peso del paquete en kg: ");
        String texto = SCANNER.nextLine().trim().replace(',', '.');
        try {
            BigDecimal peso = new BigDecimal(texto);
            if (peso.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("El peso debe ser mayor que cero.");
                return null;
            }
            return peso;
        } catch (NumberFormatException e) {
            System.out.println("Peso no válido. Ejemplo: 2,5.");
            return null;
        }
    }

    private static Integer leerDistancia() {
        System.out.print("Distancia en kilómetros: ");
        String texto = SCANNER.nextLine().trim();
        try {
            int distancia = Integer.parseInt(texto);
            if (distancia <= 0) {
                System.out.println("La distancia debe ser mayor que cero.");
                return null;
            }
            return distancia;
        } catch (NumberFormatException e) {
            System.out.println("La distancia debe ser un número entero positivo.");
            return null;
        }
    }
}
