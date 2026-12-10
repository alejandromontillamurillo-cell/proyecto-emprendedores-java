import java.math.BigDecimal;
import java.math.RoundingMode;

/** Tarifa económica: base + peso + distancia. */
public class TarifaEstandar implements TarifaEnvio {
    private static final BigDecimal BASE = new BigDecimal("3.50");
    private static final BigDecimal POR_KILO = new BigDecimal("0.80");
    private static final BigDecimal POR_KILOMETRO = new BigDecimal("0.02");

    @Override
    public String getNombre() {
        return "Estándar";
    }

    @Override
    public BigDecimal calcular(BigDecimal pesoKg, int distanciaKm) {
        BigDecimal cargoPeso = pesoKg.multiply(POR_KILO);
        BigDecimal cargoDistancia = POR_KILOMETRO.multiply(BigDecimal.valueOf(distanciaKm));
        return BASE.add(cargoPeso).add(cargoDistancia).setScale(2, RoundingMode.HALF_UP);
    }
}
