import java.math.BigDecimal;
import java.math.RoundingMode;

/** Tarifa rápida, con mayor coste base y recargos. */
public class TarifaExpress implements TarifaEnvio {
    private static final BigDecimal BASE = new BigDecimal("6.00");
    private static final BigDecimal POR_KILO = new BigDecimal("1.20");
    private static final BigDecimal POR_KILOMETRO = new BigDecimal("0.04");

    @Override
    public String getNombre() {
        return "Exprés";
    }

    @Override
    public BigDecimal calcular(BigDecimal pesoKg, int distanciaKm) {
        BigDecimal cargoPeso = pesoKg.multiply(POR_KILO);
        BigDecimal cargoDistancia = POR_KILOMETRO.multiply(BigDecimal.valueOf(distanciaKm));
        return BASE.add(cargoPeso).add(cargoDistancia).setScale(2, RoundingMode.HALF_UP);
    }
}
