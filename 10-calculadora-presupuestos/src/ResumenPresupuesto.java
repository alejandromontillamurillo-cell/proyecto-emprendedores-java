import java.math.BigDecimal;

/** Resultado inmutable del cálculo de un presupuesto. */
public class ResumenPresupuesto {
    private final BigDecimal subtotal;
    private final BigDecimal descuento;
    private final BigDecimal baseImponible;
    private final BigDecimal iva;
    private final BigDecimal total;

    public ResumenPresupuesto(BigDecimal subtotal, BigDecimal descuento,
                              BigDecimal baseImponible, BigDecimal iva, BigDecimal total) {
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.baseImponible = baseImponible;
        this.iva = iva;
        this.total = total;
    }

    public BigDecimal getSubtotal() { return subtotal; }
    public BigDecimal getDescuento() { return descuento; }
    public BigDecimal getBaseImponible() { return baseImponible; }
    public BigDecimal getIva() { return iva; }
    public BigDecimal getTotal() { return total; }
}
