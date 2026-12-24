import java.time.LocalDate;

/** Datos de compra y cobertura de garantía de un producto. */
public class GarantiaProducto {
    private final String numeroSerie;
    private final String nombreProducto;
    private final LocalDate fechaCompra;
    private final int mesesGarantia;
    private final LocalDate fechaFinGarantia;

    public GarantiaProducto(String numeroSerie, String nombreProducto,
                            LocalDate fechaCompra, int mesesGarantia) {
        if (numeroSerie == null || numeroSerie.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de serie es obligatorio.");
        }
        if (nombreProducto == null || nombreProducto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio.");
        }
        if (fechaCompra == null) {
            throw new IllegalArgumentException("La fecha de compra es obligatoria.");
        }
        if (mesesGarantia <= 0) {
            throw new IllegalArgumentException("La garantía debe durar al menos un mes.");
        }
        this.numeroSerie = numeroSerie.trim();
        this.nombreProducto = nombreProducto.trim();
        this.fechaCompra = fechaCompra;
        this.mesesGarantia = mesesGarantia;
        this.fechaFinGarantia = fechaCompra.plusMonths(mesesGarantia);
    }

    public String getNumeroSerie() { return numeroSerie; }
    public String getNombreProducto() { return nombreProducto; }
    public LocalDate getFechaCompra() { return fechaCompra; }
    public int getMesesGarantia() { return mesesGarantia; }
    public LocalDate getFechaFinGarantia() { return fechaFinGarantia; }

    /** La cobertura se considera vigente durante todo el día de fin indicado. */
    public boolean estaVigenteEn(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de consulta es obligatoria.");
        }
        return !fecha.isAfter(fechaFinGarantia);
    }
}
