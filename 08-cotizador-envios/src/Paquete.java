import java.math.BigDecimal;

/** Datos de un paquete; el precio depende de la estrategia elegida. */
public class Paquete {
    private final BigDecimal pesoKg;
    private final int distanciaKm;

    public Paquete(BigDecimal pesoKg, int distanciaKm) {
        if (pesoKg == null || pesoKg.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
        if (distanciaKm <= 0) {
            throw new IllegalArgumentException("La distancia debe ser mayor que cero.");
        }
        this.pesoKg = pesoKg;
        this.distanciaKm = distanciaKm;
    }

    public BigDecimal calcularCon(TarifaEnvio tarifa) {
        if (tarifa == null) {
            throw new IllegalArgumentException("La tarifa no puede ser nula.");
        }
        return tarifa.calcular(pesoKg, distanciaKm);
    }
}
