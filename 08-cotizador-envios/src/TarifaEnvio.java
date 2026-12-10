import java.math.BigDecimal;

/** Contrato común para estrategias de cálculo de precio de envío. */
public interface TarifaEnvio {
    String getNombre();

    BigDecimal calcular(BigDecimal pesoKg, int distanciaKm);
}
